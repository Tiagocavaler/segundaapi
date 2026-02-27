package br.com.senac.segunda.api.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

public class Divisao {
    @GetMapping("/Divisao")
    public ResponseEntity<String> num(){
        return  ResponseEntity.ok("ola resultado!");
        }
        @GetMapping("/Divisao")
        public <numero> ResponseEntity<Integer> Divisao(@RequestParam int numero){
            int resultado = numero / numero;;

            return ResponseEntity.ok(resultado);



        }
    }


