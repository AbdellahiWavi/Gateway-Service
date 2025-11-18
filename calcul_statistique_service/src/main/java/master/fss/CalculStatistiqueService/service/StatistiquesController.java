package master.fss.CalculStatistiqueService.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/stats")
public class StatistiquesController {
    private final RestTemplate restTemplate;
    private final String calculatriceServiceUrl;

    public StatistiquesController(
            RestTemplate restTemplate,
            @Value("${calculatrice.service.url}") String CalculatriceServiceUrl
        ) {
        this.restTemplate = restTemplate;
        this.calculatriceServiceUrl = CalculatriceServiceUrl;
    }

    @GetMapping("/moyenne")
    public double moyenne(@RequestParam double a, @RequestParam double b) {
        Double somme = restTemplate.getForObject(
            calculatriceServiceUrl + "/api/calcul/somme?a={a}&b={b}",
            Double.class,
            a,
            b
        );
        return somme / 2;
    }
    
}
