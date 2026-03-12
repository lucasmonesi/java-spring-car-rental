package com.carros.locadora.controller;

import com.carros.locadora.model.Carro;
import com.carros.locadora.service.CarroService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/carros")
public class CarroController {
    private final CarroService service;

    public CarroController(CarroService service) {
        this.service = service;
    }

    @GetMapping
    public List<Carro> listar(){
        return service.listarTodosOsCarros();
    }

    @GetMapping("/{id}")
    public Carro buscarPorId(@PathVariable Long id){
        return service.buscarPorId(id);
    }

    @PostMapping
    public Carro adicionar(@RequestBody Carro carro){
        return service.adicionarCarro(carro);
    }

    @PutMapping("/{id}/alugar")
    public Carro alugar(@PathVariable Long id){
        return service.alugarCarro(id);
    }

    @PutMapping("/{id}/devolver")
    public Carro devolver(@PathVariable Long id){
        return service.devolverCarro(id);
    }

    @PutMapping("/{id}")
    public Carro atualizar(@PathVariable Long id, @RequestBody Carro carro){
        return service.atualizarCarro(id, carro);
    }

    @DeleteMapping("/{id}")
    public List<Carro> deletar(@PathVariable Long id){
        return service.deletar(id);
    }
}
