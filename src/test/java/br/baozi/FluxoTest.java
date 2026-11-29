package br.baozi;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties="spring.datasource.url=jdbc:h2:mem:teste")
@AutoConfigureMockMvc
class FluxoTest {
    @Autowired MockMvc mvc;
    @Autowired ObjectMapper json;
    long criar(String recurso, String corpo) throws Exception {
        var retorno = mvc.perform(post("/api/" + recurso).contentType("application/json").content(corpo))
            .andExpect(status().isCreated()).andReturn().getResponse();
        return json.readTree(retorno.getContentAsByteArray()).get("id").asLong();
    }
    @Test void cicloCompleto() throws Exception {
        long cliente = criar("clientes", "{\"nome\":\"[NOME+RU]\",\"clienteDesde\":\"2026-11-28\"}");
        long produto = criar("produtos", "{\"nome\":\"Baozi de legumes\",\"preco\":8.50,\"estoque\":true}");
        long pedido = criar("pedidos", "{\"clienteId\":"+cliente+",\"produtoId\":"+produto+",\"quantidade\":3}");
        mvc.perform(delete("/api/clientes/" + cliente)).andExpect(status().isConflict());
        String[] recursos = {"pedidos", "produtos", "clientes"};
        long[] ids = {pedido, produto, cliente};
        for (int i=0; i<recursos.length; i++) {
            String lista = "/api/" + recursos[i];
            String item = lista + "/" + ids[i];
            mvc.perform(get(lista)).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
            mvc.perform(get(item)).andExpect(status().isOk()).andExpect(jsonPath("$.id").value((int) ids[i]));
            mvc.perform(delete(item)).andExpect(status().isNoContent());
            mvc.perform(get(item)).andExpect(status().isNotFound());
        }
    }
    @Test void rejeitaPedidoIncompleto() throws Exception {
        mvc.perform(post("/api/pedidos").contentType("application/json").content("{\"quantidade\":0}"))
            .andExpect(status().isBadRequest());
    }
}
