package master.fss.CalculStatistiqueService.interfaces;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "calculatrice-service", url = "${calculatrice.service.url}")
public interface CalculatriceClient {
    @GetMapping("/api/calcul/somme")
    double somme(@RequestParam("a") double a, @RequestParam double b);
}
