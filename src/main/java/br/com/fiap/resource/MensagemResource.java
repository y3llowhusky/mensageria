package br.com.fiap.resource;

import br.com.fiap.model.Mensagem;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import javax.print.attribute.standard.Media;
import java.util.List;

@Path("/mensagem")
public class MensagemResource {

    private List<Mensagem> lista = List.of(
            new Mensagem("CHP3", "API", "INFO", "1TDSPK"),
            new Mensagem("Sprint 4", "Uso de APIs", "WARNING", "Luis Silva"),
            new Mensagem("CHP2", "Atraso na correção", "FATAL", "Edu Gongo")
    );

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getMensagens() {
        return Response.ok(lista).build();
    }
}
