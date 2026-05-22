package com.tapisserie.app.data.repository;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.tapisserie.app.data.SessionManager;
import com.tapisserie.app.data.model.AuthResponse;
import com.tapisserie.app.data.model.LoginRequest;
import com.tapisserie.app.data.model.RegisterRequest;
import com.tapisserie.app.data.remote.ApiClient;
import com.tapisserie.app.data.remote.ApiService;
import com.tapisserie.app.util.ApiUtil;
import com.tapisserie.app.util.Resource;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AuthRepository {

    private final ApiService api;
    private final SessionManager session;

    public AuthRepository(Context context) {
        this.api = ApiClient.getApiService(context);
        this.session = new SessionManager(context);
    }

    public LiveData<Resource<AuthResponse>> login(String email, String password) {
        MutableLiveData<Resource<AuthResponse>> result = new MutableLiveData<>();
        result.setValue(Resource.loading());
        api.login(new LoginRequest(email, password)).enqueue(new Callback<AuthResponse>() {
            @Override public void onResponse(Call<AuthResponse> call, Response<AuthResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    session.save(response.body().token, response.body().user);
                    result.setValue(Resource.success(response.body()));
                } else {
                    result.setValue(Resource.error(ApiUtil.parseError(response)));
                }
            }
            @Override public void onFailure(Call<AuthResponse> call, Throwable t) {
                result.setValue(Resource.error("Connexion impossible: " + t.getMessage()));
            }
        });
        return result;
    }

    public LiveData<Resource<AuthResponse>> register(RegisterRequest req) {
        MutableLiveData<Resource<AuthResponse>> result = new MutableLiveData<>();
        result.setValue(Resource.loading());
        api.register(req).enqueue(new Callback<AuthResponse>() {
            @Override public void onResponse(Call<AuthResponse> call, Response<AuthResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    session.save(response.body().token, response.body().user);
                    result.setValue(Resource.success(response.body()));
                } else {
                    result.setValue(Resource.error(ApiUtil.parseError(response)));
                }
            }
            @Override public void onFailure(Call<AuthResponse> call, Throwable t) {
                result.setValue(Resource.error("Inscription impossible: " + t.getMessage()));
            }
        });
        return result;
    }
}
