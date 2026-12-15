package pl.put.poznan.transformer.rest;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class TextTransformerControllerTest {

    private final MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new TextTransformerController()).build();

    @Test
    void getAppliesSingleTransformation() throws Exception {
        mockMvc.perform(get("/hello").param("transforms", "upper"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.result").value("HELLO"));
    }

    @Test
    void getWithoutTransformationsReturnsOriginalText() throws Exception {
        mockMvc.perform(get("/Hello"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value("Hello"));
    }

    @Test
    void getSkipsUnknownTransformation() throws Exception {
        mockMvc.perform(get("/Hello").param("transforms", "unknown,lower"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value("hello"));
    }

    @Test
    void postAppliesTransformationsInOrder() throws Exception {
        mockMvc.perform(post("/api/transform")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"text\":\"ALA MA KOTA\",\"transformations\":[\"lower\",\"capitalize\"]}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value("Ala Ma Kota"));
    }

    @Test
    void postAcceptsTextInPathAndTransformationsInArray() throws Exception {
        mockMvc.perform(post("/hello")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("[\"upper\"]"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value("HELLO"));
    }

    @Test
    void postWithoutTextReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/transform")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"transformations\":[\"upper\"]}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void postWithoutTransformationsReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/transform")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"text\":\"hello\"}"))
                .andExpect(status().isBadRequest());
    }
}
