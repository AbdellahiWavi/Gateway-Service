package master.fss.CalculatriceService.metier;

import org.springframework.stereotype.Service;

@Service
public class Calculatrice implements ICalculatrice {

    @Override
    public double somme(double a, double b) {
        return a + b;
    }

    @Override
    public double soustraction(double a, double b) {
        return a - b;
    }

    @Override
    public double multiplication(double a, double b) {
        return a * b;
    }

    @Override
    public double division(double a, double b) {
        if (b == 0) throw new ArithmeticException("Division par zéro n'est pas autoriser.");
        return a / b;
    }

}
