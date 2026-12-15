package gr.hua.dit.petcare.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import gr.hua.dit.petcare.domain.Species;
import gr.hua.dit.petcare.dto.PetResponse;
import gr.hua.dit.petcare.exception.ResourceNotFoundException;
import gr.hua.dit.petcare.service.PetService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(PetController.class)
class PetControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PetService petService;

    @Test
    void createReturns201WithLocation() throws Exception {
        when(petService.create(any())).thenReturn(new PetResponse(1L, "Rex", Species.DOG, null));

        mockMvc.perform(post("/api/pets").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Rex\",\"species\":\"DOG\"}"))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/pets/1"))
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void createWithInvalidInputReturns400() throws Exception {
        mockMvc.perform(post("/api/pets").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.name").exists())
                .andExpect(jsonPath("$.errors.species").exists());

        verifyNoInteractions(petService);
    }

    @Test
    void unknownPetReturns404() throws Exception {
        when(petService.findById(99L)).thenThrow(new ResourceNotFoundException("Pet 99 not found"));

        mockMvc.perform(get("/api/pets/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.detail").value("Pet 99 not found"));
    }
}
