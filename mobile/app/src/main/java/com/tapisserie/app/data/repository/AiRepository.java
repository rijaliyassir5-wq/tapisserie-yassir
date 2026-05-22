package com.tapisserie.app.data.repository;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.tapisserie.app.data.model.AiSuggestRequest;
import com.tapisserie.app.data.model.AiSuggestResponse;
import com.tapisserie.app.data.remote.ApiClient;
import com.tapisserie.app.data.remote.ApiService;
import com.tapisserie.app.util.ApiUtil;
import com.tapisserie.app.util.Resource;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AiRepository {

    private final ApiService api;

    public AiRepository(Context context) {
        this.api = ApiClient.getApiService(context);
    }

    public LiveData<Resource<AiSuggestResponse>> suggest(AiSuggestRequest req) {
        MutableLiveData<Resource<AiSuggestResponse>> result = new MutableLiveData<>();
        result.setValue(Resource.loading());
        api.aiSuggest(req).enqueue(new Callback<AiSuggestResponse>() {
            @Override public void onResponse(Call<AiSuggestResponse> call, Response<AiSuggestResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    result.setValue(Resource.success(response.body()));
                } else {
                    result.setValue(Resource.error(ApiUtil.parseError(response)));
                }
            }
            @Override public void onFailure(Call<AiSuggestResponse> call, Throwable t) {
                result.setValue(Resource.error(t.getMessage()));
            }
        });
        return result;
    }
}
