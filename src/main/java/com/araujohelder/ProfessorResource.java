package com.araujohelder;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;

@Path("/professors")
public class ProfessorResource {

    @Inject
    ProfessorAIService professorAiService;

    @GET
    public String chat(@QueryParam("pergunta") String pergunta) {
        return professorAiService.chat(pergunta);
    }
}
