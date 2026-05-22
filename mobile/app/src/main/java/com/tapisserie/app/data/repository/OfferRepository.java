package com.tapisserie.app.data.repository;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.tapisserie.app.data.model.OfferModel;
import com.tapisserie.app.data.model.UpdateOfferStatusRequest;
import com.tapisserie.app.data.remote.ApiClient;
import com.tapisserie.app.data.remote.ApiService;
import com.tapisserie.app.util.ApiUtil;
import com.tapisserie.app.util.Resource;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class OfferRepository {

    private final ApiService api;

    public OfferRepository(Context context) {
        this.api = ApiClient.getApiService(context);
    }

    public LiveData<Resource<List<OfferModel>>> getOffers(long requestId) {
        MutableLiveData<Resource<List<OfferModel>>> result = new MutableLiveData<>();
        result.setValue(Resource.loading());
        api.getOffers(requestId).enqueue(new Callback<List<OfferModel>>() {
            @Override public void onResponse(Call<List<OfferModel>> call, Response<List<OfferModel>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    result.setValue(Resource.success(response.body()));
                } else {
                    result.setValue(Resource.error(ApiUtil.parseError(response)));
                }
            }
            @Override public void onFailure(Call<List<OfferModel>> call, Throwable t) {
                result.setValue(Resource.error(t.getMessage()));
            }
        });
        return result;
    }

    public LiveData<Resource<OfferModel>> updateStatus(long offerId, String status) {
        MutableLiveData<Resource<OfferModel>> result = new MutableLiveData<>();
        result.setValue(Resource.loading());
        api.updateOfferStatus(offerId, new UpdateOfferStatusRequest(status)).enqueue(new Callback<OfferModel>() {
            @Override public void onResponse(Call<OfferModel> call, Response<OfferModel> response) {
                if (response.isSuccessful() && response.body() != null) {
                    result.setValue(Resource.success(response.body()));
                } else {
                    result.setValue(Resource.error(ApiUtil.parseError(response)));
                }
            }
            @Override public void onFailure(Call<OfferModel> call, Throwable t) {
                result.setValue(Resource.error(t.getMessage()));
            }
        });
        return result;
    }
}
