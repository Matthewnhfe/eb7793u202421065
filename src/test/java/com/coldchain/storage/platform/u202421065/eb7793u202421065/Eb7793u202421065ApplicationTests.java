package com.coldchain.storage.platform.u202421065.eb7793u202421065;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class Eb7793u202421065ApplicationTests {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Test
    void contextLoadsAndExposesColdRoomsEndpointAndOpenApi() throws Exception {
        var mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("ColdChain Storage Platform")))
                .andExpect(content().string(containsString("/api/v1/cold-rooms")));

        mockMvc.perform(get("/swagger-ui/index.html"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Swagger UI")));

        mockMvc.perform(get("/scalar"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Scalar")));

        mockMvc.perform(get("/api/v1/cold-rooms"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(4))
                .andExpect(content().string(containsString("CC-420001")))
                .andExpect(content().string(containsString("CC-420002")))
                .andExpect(content().string(containsString("CC-420003")))
                .andExpect(content().string(containsString("CC-420004")))
                .andExpect(content().string(containsString("\"activeBookingId\":null")))
                .andExpect(content().string(containsString("AVAILABLE")))
                .andExpect(content().string(containsString("UNAVAILABLE")))
                .andExpect(content().string(not(containsString("createdAt"))))
                .andExpect(content().string(not(containsString("updatedAt"))))
                .andExpect(content().string(not(containsString("version"))));

        mockMvc.perform(post("/api/v1/cold-rooms"))
                .andExpect(status().isMethodNotAllowed());
    }
}
