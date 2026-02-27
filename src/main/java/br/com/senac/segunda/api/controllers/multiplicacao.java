package br.com.senac.segunda.api.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

public class multiplicacao {
    @GetMapping("/multiplicacao")
    public ResponseEntity<String> num(){
        return  ResponseEntity.ok("resultado!");
    }
    @GetMapping("/soma")
    public <numero> ResponseEntity<Integer> multiplicacao(@RequestParam int numero){
        int resultado = numero * numero;;

        return ResponseEntity.ok(resultado);



    }
}
