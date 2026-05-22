package com.tapisserie.app.ui.auth;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.tapisserie.app.data.model.AuthResponse;
import com.tapisserie.app.data.model.RegisterRequest;
import com.tapisserie.app.data.repository.AuthRepository;
import com.tapisserie.app.util.Resource;

public class AuthViewModel extends AndroidViewModel {

    private final AuthRepository repository;

    public AuthViewModel(@NonNull Application application) {
        super(application);
        repository = new AuthRepository(application);
    }

    public LiveData<Resource<AuthResponse>> login(String email, String password) {
        return repository.login(email, password);
    }

    public LiveData<Resource<AuthResponse>> register(RegisterRequest req) {
        return repository.register(req);
    }
}
