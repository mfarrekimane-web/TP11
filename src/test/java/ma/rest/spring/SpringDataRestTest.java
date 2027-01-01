package ma.rest.spring;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.containsString;

@SpringBootTest
@AutoConfigureMockMvc
class SpringDataRestTest {
    @Autowired MockMvc mvc;
    @Test void ressourcesHalEtRelations() throws Exception {
        mvc.perform(get("/api/comptes?page=0&size=2&sort=solde,desc"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.page.size").value(2))
                .andExpect(jsonPath("$._embedded.comptes[0].id").exists());
        mvc.perform(get("/api/comptes/1?projection=compteDetails"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.solde").exists());
        mvc.perform(get("/api/clients/1/comptes")).andExpect(status().isOk());
        mvc.perform(get("/api/comptes/1/client")).andExpect(status().isOk());
        mvc.perform(get("/api/comptes/search/byType?type=EPARGNE"))
                .andExpect(status().isOk()).andExpect(content().string(containsString("EPARGNE")));
    }
}
