package com.tapisserie.app.data.repository;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.tapisserie.app.data.model.CreateRequestRequest;
import com.tapisserie.app.data.model.RequestModel;
import com.tapisserie.app.data.model.UploadResponse;
import com.tapisserie.app.data.remote.ApiClient;
import com.tapisserie.app.data.remote.ApiService;
import com.tapisserie.app.util.ApiUtil;
import com.tapisserie.app.util.Resource;

import java.io.File;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RequestRepository {

    private final ApiService api;

    public RequestRepository(Context context) {
        this.api = ApiClient.getApiService(context);
    }

    public LiveData<Resource<List<RequestModel>>> getRequests() {
        MutableLiveData<Resource<List<RequestModel>>> result = new MutableLiveData<>();
        result.setValue(Resource.loading());
        api.getRequests().enqueue(new Callback<List<RequestModel>>() {
            @Override public void onResponse(Call<List<RequestModel>> call, Response<List<RequestModel>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    result.setValue(Resource.success(response.body()));
                } else {
                    result.setValue(Resource.error(ApiUtil.parseError(response)));
                }
            }
            @Override public void onFailure(Call<List<RequestModel>> call, Throwable t) {
                result.setValue(Resource.error(t.getMessage()));
            }
        });
        return result;
    }

    public LiveData<Resource<RequestModel>> getRequest(long id) {
        MutableLiveData<Resource<RequestModel>> result = new MutableLiveData<>();
        result.setValue(Resource.loading());
        api.getRequest(id).enqueue(new Callback<RequestModel>() {
            @Override public void onResponse(Call<RequestModel> call, Response<RequestModel> response) {
                if (response.isSuccessful() && response.body() != null) {
                    result.setValue(Resource.success(response.body()));
                } else {
                    result.setValue(Resource.error(ApiUtil.parseError(response)));
                }
            }
            @Override public void onFailure(Call<RequestModel> call, Throwable t) {
                result.setValue(Resource.error(t.getMessage()));
            }
        });
        return result;
    }

    public LiveData<Resource<RequestModel>> createRequest(CreateRequestRequest body) {
        MutableLiveData<Resource<RequestModel>> result = new MutableLiveData<>();
        result.setValue(Resource.loading());
        api.createRequest(body).enqueue(new Callback<RequestModel>() {
            @Override public void onResponse(Call<RequestModel> call, Response<RequestModel> response) {
                if (response.isSuccessful() && response.body() != null) {
                    result.setValue(Resource.success(response.body()));
                } else {
                    result.setValue(Resource.error(ApiUtil.parseError(response)));
                }
            }
            @Override public void onFailure(Call<RequestModel> call, Throwable t) {
                result.setValue(Resource.error(t.getMessage()));
            }
        });
        return result;
    }

    /** Uploads an image file and returns its public URL. */
    public LiveData<Resource<String>> uploadImage(File file) {
        MutableLiveData<Resource<String>> result = new MutableLiveData<>();
        result.setValue(Resource.loading());
        RequestBody requestFile = RequestBody.create(file, MediaType.parse("image/*"));
        MultipartBody.Part part = MultipartBody.Part.createFormData("file", file.getName(), requestFile);
        api.uploadFile(part).enqueue(new Callback<UploadResponse>() {
            @Override public void onResponse(Call<UploadResponse> call, Response<UploadResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    result.setValue(Resource.success(response.body().url));
                } else {
                    result.setValue(Resource.error(ApiUtil.parseError(response)));
                }
            }
            @Override public void onFailure(Call<UploadResponse> call, Throwable t) {
                result.setValue(Resource.error("Échec de l'upload: " + t.getMessage()));
            }
        });
        return result;
    }
}
