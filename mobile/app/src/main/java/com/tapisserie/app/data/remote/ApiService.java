package com.tapisserie.app.data.remote;

import com.tapisserie.app.data.model.AiSuggestRequest;
import com.tapisserie.app.data.model.AiSuggestResponse;
import com.tapisserie.app.data.model.AuthResponse;
import com.tapisserie.app.data.model.CreateRequestRequest;
import com.tapisserie.app.data.model.LoginRequest;
import com.tapisserie.app.data.model.MessageModel;
import com.tapisserie.app.data.model.OfferModel;
import com.tapisserie.app.data.model.RegisterRequest;
import com.tapisserie.app.data.model.RequestModel;
import com.tapisserie.app.data.model.SendMessageRequest;
import com.tapisserie.app.data.model.UpdateOfferStatusRequest;
import com.tapisserie.app.data.model.UpdateProfileRequest;
import com.tapisserie.app.data.model.UploadResponse;
import com.tapisserie.app.data.model.User;

import java.util.List;

import okhttp3.MultipartBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.Query;

/** Retrofit declaration of every backend endpoint consumed by the mobile app. */
public interface ApiService {

    // ---- Auth ----
    @POST("api/auth/register")
    Call<AuthResponse> register(@Body RegisterRequest body);

    @POST("api/auth/login")
    Call<AuthResponse> login(@Body LoginRequest body);

    // ---- Profile ----
    @GET("api/users/me")
    Call<User> me();

    @PUT("api/users/me")
    Call<User> updateProfile(@Body UpdateProfileRequest body);

    @GET("api/users/support")
    Call<User> support();

    // ---- Files ----
    @Multipart
    @POST("api/files/upload")
    Call<UploadResponse> uploadFile(@Part MultipartBody.Part file);

    // ---- Requests ----
    @POST("api/requests")
    Call<RequestModel> createRequest(@Body CreateRequestRequest body);

    @GET("api/requests")
    Call<List<RequestModel>> getRequests();

    @GET("api/requests/{id}")
    Call<RequestModel> getRequest(@Path("id") long id);

    // ---- Offers ----
    @GET("api/offers")
    Call<List<OfferModel>> getOffers(@Query("requestId") Long requestId);

    @PUT("api/offers/{id}/status")
    Call<OfferModel> updateOfferStatus(@Path("id") long id, @Body UpdateOfferStatusRequest body);

    // ---- Messages ----
    @POST("api/messages")
    Call<MessageModel> sendMessage(@Body SendMessageRequest body);

    @GET("api/messages")
    Call<List<MessageModel>> getConversation(@Query("withUserId") long withUserId);

    // ---- AI ----
    @POST("api/ai/suggest")
    Call<AiSuggestResponse> aiSuggest(@Body AiSuggestRequest body);
}
