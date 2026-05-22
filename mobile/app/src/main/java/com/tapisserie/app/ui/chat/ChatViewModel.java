package com.tapisserie.app.ui.chat;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.tapisserie.app.data.model.MessageModel;
import com.tapisserie.app.data.model.User;
import com.tapisserie.app.data.repository.ChatRepository;
import com.tapisserie.app.util.Resource;

import java.util.List;

public class ChatViewModel extends AndroidViewModel {

    private final ChatRepository repository;

    public ChatViewModel(@NonNull Application application) {
        super(application);
        repository = new ChatRepository(application);
    }

    public LiveData<Resource<User>> getSupport() {
        return repository.getSupport();
    }

    public LiveData<Resource<List<MessageModel>>> getConversation(long withUserId) {
        return repository.getConversation(withUserId);
    }

    public LiveData<Resource<MessageModel>> sendMessage(long receiverId, String content, String image) {
        return repository.sendMessage(receiverId, content, image);
    }
}
