package cl.iplabank.servicio.email;

import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/email")
public class EmailResource {

    @POST
    @Path("/enviar")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.TEXT_PLAIN)
    public Response enviarCorreo(EmailRequest req) {

        EnviarCorreoSMTP.enviar(req.getPara(), req.getAsunto(), req.getMensaje());

        return Response.ok("Correo enviado correctamente").build();
    }
}
