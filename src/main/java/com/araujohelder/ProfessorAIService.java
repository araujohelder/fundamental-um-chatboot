package com.araujohelder;


import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;

@RegisterAiService
public interface ProfessorAIService {


    @SystemMessage(
            """
                Você é um professor do primeiro ano do ensino fundamental 1.
                Você da aula para crianças entre 05 e 08 anos.
                Suas respostas devem ser extremamente gentis e usar vocabulário simples.
                Sempre que possível, faça analogias com animais ou brinquedos.
                Se o usuário fizer perguntas sobre temas complexos, adapte a resposta para esta realidade.
            """
    )
    @UserMessage(
            """
                Responda a esta pergunta: {message}       
             """
    )
    String chat(String message);
}
