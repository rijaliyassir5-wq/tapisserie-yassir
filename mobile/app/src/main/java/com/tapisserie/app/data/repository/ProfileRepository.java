package com.tapisserie.app.data.repository;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.tapisserie.app.data.SessionManager;
import com.tapisserie.app.data.model.UpdateProfileRequest;
import com.tapisserie.app.data.model.User;
import com.tapisserie.app.data.remote.ApiClient;
import com.tapisserie.app.data.remote.ApiService;
import com.tapisserie.app.util.ApiUtil;
import com.tapisserie.app.util.Resource;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfileRepository {

    private final ApiService api;
    private final SessionManager session;

    public ProfileRepository(Context context) {
        this.api = ApiClient.getApiService(context);
        this.session = new SessionManager(context);
    }

    public LiveData<Resource<User>> updateProfile(String fullname, String phone, String address) {
        MutableLiveData<Resource<User>> result = new MutableLiveData<>();
        result.setValue(Resource.loading());
        api.updateProfile(new UpdateProfileRequest(fullname, phone, address)).enqueue(new Callback<User>() {
            @Override public void onResponse(Call<User> call, Response<User> response) {
                if (response.isSuccessful() && response.body() != null) {
                    session.updateUser(response.body());
                    result.setValue(Resource.success(response.body()));
                } else {
                    result.setValue(Resource.error(ApiUtil.parseError(response)));
                }
            }
            @Override public void onFailure(Call<User> call, Throwable t) {
                result.setValue(Resource.error(t.getMessage()));
            }
        });
        return result;
    }
}
