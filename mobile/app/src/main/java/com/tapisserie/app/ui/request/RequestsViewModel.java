package com.tapisserie.app.ui.request;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.tapisserie.app.data.model.RequestModel;
import com.tapisserie.app.data.repository.RequestRepository;
import com.tapisserie.app.util.Resource;

import java.util.List;

public class RequestsViewModel extends AndroidViewModel {

    private final RequestRepository repository;

    public RequestsViewModel(@NonNull Application application) {
        super(application);
        repository = new RequestRepository(application);
    }

    public LiveData<Resource<List<RequestModel>>> getRequests() {
        return repository.getRequests();
    }
}
