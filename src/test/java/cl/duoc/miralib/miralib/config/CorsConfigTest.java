package cl.duoc.miralib.miralib.config;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import cl.duoc.miralib.miralib.controller.BookController;
import cl.duoc.miralib.miralib.service.BookService;

@WebMvcTest(controllers = BookController.class)
@Import(CorsConfig.class)
@TestPropertySource(properties = "miralib.cors.origenes=http://frontend.miralib.test")
public class CorsConfigTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BookService bookService;

    @Test
    public void permiteLasPeticionesDelFrontendConfigurado() throws Exception {
        mockMvc.perform(options("/api/v1/books")
                        .header("Origin", "http://frontend.miralib.test")
                        .header("Access-Control-Request-Method", "POST"))
                .andExpect(status().isOk())
                .andExpect(header().string("Access-Control-Allow-Origin", "http://frontend.miralib.test"));
    }

    @Test
    public void rechazaLasPeticionesDeOtroOrigen() throws Exception {
        mockMvc.perform(options("/api/v1/books")
                        .header("Origin", "http://otro-sitio.test")
                        .header("Access-Control-Request-Method", "POST"))
                .andExpect(status().isForbidden());
    }
}
