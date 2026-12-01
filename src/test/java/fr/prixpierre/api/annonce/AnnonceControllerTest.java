package fr.prixpierre.api.annonce;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class AnnonceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listeToutesLesAnnonces() throws Exception {
        mockMvc.perform(get("/annonces"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(40));
    }

    @Test
    void filtreParVille() throws Exception {
        mockMvc.perform(get("/annonces").param("ville", "Lyon"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].ville").value(org.hamcrest.Matchers.everyItem(org.hamcrest.Matchers.is("Lyon"))));
    }

    @Test
    void renvoieLeDetailDUneAnnonce() throws Exception {
        mockMvc.perform(get("/annonces/PP-001669"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ville").value("Lyon"))
                .andExpect(jsonPath("$.prix").value(241000));
    }

    @Test
    void renvoie404PourUneAnnonceInconnue() throws Exception {
        mockMvc.perform(get("/annonces/PP-999999"))
                .andExpect(status().isNotFound());
    }
}
