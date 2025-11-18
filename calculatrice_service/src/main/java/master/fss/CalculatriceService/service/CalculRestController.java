package master.fss.CalculatriceService.service;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import master.fss.CalculatriceService.metier.Calculatrice;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/calcul")
public class CalculRestController {
    private final Calculatrice calculService;

    public CalculRestController(Calculatrice calculService) {
        this.calculService = calculService;
    }

    @GetMapping("/somme")
    public double somme(@RequestParam double a, @RequestParam double b) {
        return calculService.somme(a, b);
    }
    
    @GetMapping("/test")
    public String test() {
        return "Service de statistiques actif !";
    }
    

}
