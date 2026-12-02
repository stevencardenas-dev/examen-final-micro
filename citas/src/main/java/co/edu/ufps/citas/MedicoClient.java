package co.edu.ufps.citas;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class MedicoClient {

    private final RestClient restClient;

    public MedicoClient(@Value("${medicos.url}") String medicosUrl) {
        this.restClient = RestClient.create(medicosUrl);
    }

    public MedicoInfo obtenerMedico(Long medicoId) {
        return restClient.get()
                .uri("/medicos/{id}", medicoId)
                .retrieve()
                .body(MedicoInfo.class);
    }
}
