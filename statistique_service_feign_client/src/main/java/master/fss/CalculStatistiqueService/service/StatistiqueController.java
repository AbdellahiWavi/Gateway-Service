package master.fss.CalculStatistiqueService.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import master.fss.CalculStatistiqueService.interfaces.CalculatriceClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/stats")
public class StatistiqueController {
    @Autowired
    private CalculatriceClient calculatriceClient;

    @GetMapping("/moyenne")
    public double moyenne(@RequestParam double a, @RequestParam double b) {
        double somme = calculatriceClient.somme(a, b);
        return somme / 2;
    }
    
}
