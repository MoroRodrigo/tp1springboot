package com.rodrigomoro.tp1springboot.controller;

import com.rodrigomoro.tp1springboot.service.CalculadoraService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/calculadora")
public class CalculadoraController {

    @Autowired
    private CalculadoraService calculadoraService;

    @RequestMapping(value = "/somar", method = {RequestMethod.GET, RequestMethod.POST})
    public double somar(@RequestParam double numero1,
                        @RequestParam double numero2) {

        return calculadoraService.somar(numero1, numero2);
    }

    @RequestMapping(value = "/subtrair", method = {RequestMethod.GET, RequestMethod.POST})
    public double subtrair(@RequestParam double numero1,
                           @RequestParam double numero2) {

        return calculadoraService.subtrair(numero1, numero2);
    }

    @RequestMapping(value = "/multiplicar", method = {RequestMethod.GET, RequestMethod.POST})
    public double multiplicar(@RequestParam double numero1,
                              @RequestParam double numero2) {

        return calculadoraService.multiplicar(numero1, numero2);
    }

    @RequestMapping(value = "/dividir", method = {RequestMethod.GET, RequestMethod.POST})
    public double dividir(@RequestParam double numero1,
                          @RequestParam double numero2) {

        return calculadoraService.dividir(numero1, numero2);
    }

    @RequestMapping(value = "/exponenciar", method = {RequestMethod.GET, RequestMethod.POST})
    public double exponenciar(@RequestParam double numero1,
                              @RequestParam double numero2) {

        return calculadoraService.exponenciar(numero1, numero2);
    }

}
