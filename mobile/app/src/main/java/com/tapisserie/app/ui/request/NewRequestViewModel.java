package com.tapisserie.app.ui.request;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.tapisserie.app.data.model.AiSuggestRequest;
import com.tapisserie.app.data.model.AiSuggestResponse;
import com.tapisserie.app.data.model.CreateRequestRequest;
import com.tapisserie.app.data.model.RequestModel;
import com.tapisserie.app.data.repository.AiRepository;
import com.tapisserie.app.data.repository.RequestRepository;
import com.tapisserie.app.util.Resource;

import java.io.File;

public class NewRequestViewModel extends AndroidViewModel {

    private final RequestRepository requestRepository;
    private final AiRepository aiRepository;

    public NewRequestViewModel(@NonNull Application application) {
        super(application);
        requestRepository = new RequestRepository(application);
        aiRepository = new AiRepository(application);
    }

    public LiveData<Resource<String>> uploadImage(File file) {
        return requestRepository.uploadImage(file);
    }

    public LiveData<Resource<RequestModel>> createRequest(CreateRequestRequest body) {
        return requestRepository.createRequest(body);
    }

    public LiveData<Resource<AiSuggestResponse>> aiSuggest(AiSuggestRequest req) {
        return aiRepository.suggest(req);
    }
}
