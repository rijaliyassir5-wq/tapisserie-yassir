package com.tapisserie.app.ui.request;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.tapisserie.app.data.model.OfferModel;
import com.tapisserie.app.data.model.RequestModel;
import com.tapisserie.app.data.repository.OfferRepository;
import com.tapisserie.app.data.repository.RequestRepository;
import com.tapisserie.app.util.Resource;

import java.util.List;

public class RequestDetailViewModel extends AndroidViewModel {

    private final RequestRepository requestRepository;
    private final OfferRepository offerRepository;

    public RequestDetailViewModel(@NonNull Application application) {
        super(application);
        requestRepository = new RequestRepository(application);
        offerRepository = new OfferRepository(application);
    }

    public LiveData<Resource<RequestModel>> getRequest(long id) {
        return requestRepository.getRequest(id);
    }

    public LiveData<Resource<List<OfferModel>>> getOffers(long requestId) {
        return offerRepository.getOffers(requestId);
    }

    public LiveData<Resource<OfferModel>> updateOfferStatus(long offerId, String status) {
        return offerRepository.updateStatus(offerId, status);
    }
}
