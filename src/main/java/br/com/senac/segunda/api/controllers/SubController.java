package br.com.senac.segunda.api.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

public class SubController {
    @GetMapping("/subtração")
    public ResponseEntity<String> num(){
        return  ResponseEntity.ok("ola mundo!");
    }
    @GetMapping("/soma")
    public <numero> ResponseEntity<Integer> Subtracao(@RequestParam int numero){
        int resultado = numero - numero;;

        return ResponseEntity.ok(resultado);



    }
}
