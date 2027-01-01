package com.tapisserie;

import com.tapisserie.model.Offer;
import com.tapisserie.model.OfferStatus;
import com.tapisserie.model.Request;
import com.tapisserie.model.Role;
import com.tapisserie.model.User;
import com.tapisserie.repository.OfferRepository;
import com.tapisserie.repository.RequestRepository;
import com.tapisserie.repository.UserRepository;
import com.tapisserie.security.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** A client may only reach their own data; the admin may reach everything. */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class AccessControlTests {

    @Autowired MockMvc mvc;
    @Autowired UserRepository users;
    @Autowired RequestRepository requests;
    @Autowired OfferRepository offers;
    @Autowired JwtService jwt;

    private User owner;
    private User stranger;
    private User admin;
    private Request request;
    private Offer offer;

    @BeforeEach
    void setUp() {
        owner = user("owner@test.com", Role.CLIENT);
        stranger = user("stranger@test.com", Role.CLIENT);
        admin = user("boss@test.com", Role.ADMIN);
        request = requests.save(Request.builder().user(owner).roomType("salon").build());
        offer = offers.save(Offer.builder().request(request).price(1500.0).build());
    }

    @Test
    void ownerAndAdminCanReadARequest() throws Exception {
        mvc.perform(as(owner, get("/api/requests/" + request.getId()))).andExpect(status().isOk());
        mvc.perform(as(admin, get("/api/requests/" + request.getId()))).andExpect(status().isOk());
    }

    @Test
    void strangerCannotReadARequest() throws Exception {
        mvc.perform(as(stranger, get("/api/requests/" + request.getId()))).andExpect(status().isNotFound());
    }

    @Test
    void ownerAndAdminCanListOffersOfARequest() throws Exception {
        for (User allowed : new User[]{owner, admin}) {
            mvc.perform(as(allowed, get("/api/offers?requestId=" + request.getId())))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$[0].id").value(offer.getId()));
        }
    }

    @Test
    void strangerCannotListOffersOfARequest() throws Exception {
        mvc.perform(as(stranger, get("/api/offers?requestId=" + request.getId())))
                .andExpect(status().isNotFound());
    }

    @Test
    void ownerCanAcceptTheirOffer() throws Exception {
        mvc.perform(as(owner, accept())).andExpect(status().isOk());
        assertThat(offers.findById(offer.getId()).orElseThrow().getStatus()).isEqualTo(OfferStatus.ACCEPTED);
    }

    @Test
    void adminCanUpdateAnOffer() throws Exception {
        mvc.perform(as(admin, accept())).andExpect(status().isOk());
    }

    @Test
    void strangerCannotAcceptAnOffer() throws Exception {
        mvc.perform(as(stranger, accept())).andExpect(status().isNotFound());
        assertThat(offers.findById(offer.getId()).orElseThrow().getStatus()).isEqualTo(OfferStatus.SENT);
    }

    @Test
    void userDetailsAreLimitedToSelfAndAdmin() throws Exception {
        String url = "/api/users/" + owner.getId();
        mvc.perform(as(owner, get(url))).andExpect(status().isOk());
        mvc.perform(as(admin, get(url))).andExpect(status().isOk());
        mvc.perform(as(stranger, get(url))).andExpect(status().isNotFound());
    }

    private MockHttpServletRequestBuilder accept() {
        return put("/api/offers/" + offer.getId() + "/status")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"status\":\"ACCEPTED\"}");
    }

    private MockHttpServletRequestBuilder as(User user, MockHttpServletRequestBuilder req) {
        return req.header("Authorization", "Bearer " + jwt.generateToken(user));
    }

    private User user(String email, Role role) {
        return users.save(User.builder().fullname(email).email(email).password("unused").role(role).build());
    }
}
