package tn.esprit.autoloc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.Import;
import tn.esprit.autoloc.config.ExceptionHandlingAspect;
import tn.esprit.autoloc.config.LoggingAspect;
import tn.esprit.autoloc.config.PerformanceAspect;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.repositories.ClientRepository;
import tn.esprit.autoloc.services.IClientService;
import tn.esprit.autoloc.services.IClientServiceImp;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@SpringBootTest(classes = AopConsoleDemoTest.DemoConfig.class)
class AopConsoleDemoTest {

    @Autowired
    private IClientService clientService;

    @Test
    void demonstrationAspects() {
        Client client = new Client() {
            @Override
            public String toString() {
                return "Client{nom='Ben Ali', prenom='Sami', email='sami.benali@esprit.tn'}";
            }
        };
        client.setNom("Ben Ali");
        client.setPrenom("Sami");
        client.setEmail("sami.benali@esprit.tn");

        clientService.ajouterClient(client);
        clientService.consulterClients();

        try {
            clientService.consulterClientById(99L);
        } catch (RuntimeException ex) {
            // L'aspect @AfterThrowing journalise l'exception avant qu'elle ne remonte.
        }
    }

    @SpringBootConfiguration
    @EnableAspectJAutoProxy
    @Import({
            LoggingAspect.class,
            PerformanceAspect.class,
            ExceptionHandlingAspect.class,
            IClientServiceImp.class
    })
    static class DemoConfig {

        @Bean
        ClientRepository clientRepository() {
            ClientRepository repository = mock(ClientRepository.class);
            when(repository.save(any(Client.class))).thenAnswer(invocation -> invocation.getArgument(0));
            when(repository.findAll()).thenAnswer(invocation -> {
                Thread.sleep(1200);
                return List.of();
            });
            when(repository.findById(99L)).thenThrow(
                    new RuntimeException("Client introuvable pour l'identifiant 99"));
            return repository;
        }
    }
}
