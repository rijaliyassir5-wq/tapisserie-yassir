package com.tapisserie.app.ui.profile;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.tapisserie.app.data.model.User;
import com.tapisserie.app.data.repository.ProfileRepository;
import com.tapisserie.app.util.Resource;

public class ProfileViewModel extends AndroidViewModel {

    private final ProfileRepository repository;

    public ProfileViewModel(@NonNull Application application) {
        super(application);
        repository = new ProfileRepository(application);
    }

    public LiveData<Resource<User>> updateProfile(String fullname, String phone, String address) {
        return repository.updateProfile(fullname, phone, address);
    }
}
