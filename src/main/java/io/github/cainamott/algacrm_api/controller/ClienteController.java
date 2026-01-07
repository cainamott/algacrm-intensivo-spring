package io.github.cainamott.algacrm_api.controller;

import io.github.cainamott.algacrm_api.model.Cliente;
import io.github.cainamott.algacrm_api.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private ClienteRepository clienteRepository;


    @GetMapping
    public List<Cliente> listaClientes(){
        return clienteRepository.findAll();
    }

    @PostMapping
    public Cliente cadastrar(@RequestBody Cliente cliente){

        return clienteRepository.save(cliente);
    }

    @GetMapping("id")
    public Cliente buscaPorId(@RequestParam("id") String id){

        var clienteEncontrado =  clienteRepository.findById(id).orElseThrow();

        return clienteEncontrado;
    }
}
