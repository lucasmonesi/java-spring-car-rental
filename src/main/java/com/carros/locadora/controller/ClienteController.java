package com.carros.locadora.controller;

import com.carros.locadora.model.Carro;
import com.carros.locadora.model.Cliente;
import com.carros.locadora.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }
    
    @PostMapping
    public Cliente adicionarCliente(@RequestBody Cliente cliente){
        return service.adicionarCliente(cliente);
    }
    
    @GetMapping
    public List<Cliente> listarCliente(){
        return service.listarTodosOsClientes();
    }
    
    @GetMapping("/{id}")
    public Cliente buscarClientePorId(@PathVariable Long id){
        return service.buscarClientePorId(id);
    }
    
    @PutMapping("/{id}")
    public Cliente atualizarCliente(@PathVariable Long id, @RequestBody Cliente cliente){
        return service.atualizarOCliente(id, cliente);
    }
    
    @DeleteMapping("/{id}")
    public List<Cliente> deletarCliente(@PathVariable Long id){
        return service.deletarCliente(id);
    }
}
