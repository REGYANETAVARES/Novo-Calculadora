package com.regya.calculadora;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MathController {

    @RequestMapping(value = "/soma/{n1}/{n2}", method = RequestMethod.GET)
    public Double soma(
            @PathVariable(value = "n1") String n1,
            @PathVariable(value = "n2") String n2) throws Exception {
        if (!isNumeric(n1) || !isNumeric(n2))
            throw new Exception("Parâmetros inválidos!");
        return convertToDouble(n1) + convertToDouble(n2);
    }

    @RequestMapping(value = "/subtracao/{n1}/{n2}", method = RequestMethod.GET)
    public Double subtracao(
            @PathVariable(value = "n1") String n1,
            @PathVariable(value = "n2") String n2) throws Exception {
        if (!isNumeric(n1) || !isNumeric(n2))
            throw new Exception("Parâmetros inválidos!");
        return convertToDouble(n1) - convertToDouble(n2);
    }

    @RequestMapping(value = "/multiplicacao/{n1}/{n2}", method = RequestMethod.GET)
    public Double multiplicacao(
            @PathVariable(value = "n1") String n1,
            @PathVariable(value = "n2") String n2) throws Exception {
        if (!isNumeric(n1) || !isNumeric(n2))
            throw new Exception("Parâmetros inválidos!");
        return convertToDouble(n1) * convertToDouble(n2);
    }

    @RequestMapping(value = "/divisao/{n1}/{n2}", method = RequestMethod.GET)
    public Double divisao(
            @PathVariable(value = "n1") String n1,
            @PathVariable(value = "n2") String n2) throws Exception {
        if (!isNumeric(n1) || !isNumeric(n2))
            throw new Exception("Parâmetros inválidos!");
        double divisor = convertToDouble(n2);
        if (divisor == 0)
            throw new Exception("Divisão por zero não permitida!");
        return convertToDouble(n1) / divisor;
    }

    @RequestMapping(value = "/raizquadrada/{n1}", method = RequestMethod.GET)
    public Double raizQuadrada(
            @PathVariable(value = "n1") String n1) throws Exception {
        if (!isNumeric(n1))
            throw new Exception("Parâmetro inválido!");
        double numero = convertToDouble(n1);
        if (numero < 0)
            throw new Exception("Número negativo não permitido!");
        return Math.sqrt(numero);
    }

    @RequestMapping(value = "/raizcubica/{n1}", method = RequestMethod.GET)
    public Double raizCubica(
            @PathVariable(value = "n1") String n1) throws Exception {
        if (!isNumeric(n1))
            throw new Exception("Parâmetro inválido!");
        return Math.cbrt(convertToDouble(n1));
    }

    @RequestMapping(value = "/potencia/{base}/{expoente}", method = RequestMethod.GET)
    public Double potencia(
            @PathVariable(value = "base") String base,
            @PathVariable(value = "expoente") String expoente) throws Exception {
        if (!isNumeric(base) || !isNumeric(expoente))
            throw new Exception("Parâmetros inválidos!");
        return Math.pow(convertToDouble(base), convertToDouble(expoente));
    }

    @RequestMapping(value = "/binario/{n1}", method = RequestMethod.GET)
    public String binario(
            @PathVariable(value = "n1") String n1) throws Exception {
        if (!isNumeric(n1))
            throw new Exception("Parâmetro inválido!");
        double numero = convertToDouble(n1);
        if (numero != Math.floor(numero) || numero < 0)
            throw new Exception("Use apenas inteiros não negativos!");
        return "Decimal " + (int) numero + " → Binário " + Integer.toBinaryString((int) numero);
    }

    @RequestMapping(value = "/dez/{expoente}", method = RequestMethod.GET)
    public Double dezElevadoA(
            @PathVariable(value = "expoente") String expoente) throws Exception {
        if (!isNumeric(expoente))
            throw new Exception("Parâmetro inválido!");
        return Math.pow(10, convertToDouble(expoente));
    }

    @RequestMapping(value = "/fatorial/{n1}", method = RequestMethod.GET)
    public String fatorial(
            @PathVariable(value = "n1") String n1) throws Exception {
        if (!isNumeric(n1))
            throw new Exception("Parâmetro inválido!");
        double numero = convertToDouble(n1);
        if (numero != Math.floor(numero) || numero < 0)
            throw new Exception("Use apenas inteiros não negativos!");
        int n = (int) numero;
        if (n > 20)
            throw new Exception("Use valores até 20!");
        return "Fatorial de " + n + " = " + calcularFatorial(n);
    }

    @RequestMapping(value = "/pi", method = RequestMethod.GET)
    public String pi() {
        return "PI = " + Math.PI;
    }

    private double convertToDouble(String strNumber) throws Exception {
        if (strNumber == null) throw new Exception("Parâmetro nulo!");
        String number = strNumber.replaceAll(",", ".");
        if (isNumeric(number)) return Double.parseDouble(number);
        else throw new Exception("Não foi possível converter: " + strNumber);
    }

    private boolean isNumeric(String strNumber) {
        if (strNumber == null) return false;
        String number = strNumber.replaceAll(",", ".");
        return number.matches("[-+]?[0-9]*\\.?[0-9]+");
    }

    private long calcularFatorial(int n) {
        if (n == 0 || n == 1) return 1;
        return n * calcularFatorial(n - 1);
    }
}