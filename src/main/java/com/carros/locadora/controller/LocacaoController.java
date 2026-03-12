package com.carros.locadora.controller;

import com.carros.locadora.model.Locacao;
import com.carros.locadora.request.LocacaoRequest;
import com.carros.locadora.service.LocacaoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/locacao")
public class LocacaoController {
    private final LocacaoService service;

    public LocacaoController(LocacaoService service) {
        this.service = service;
    }

    @PostMapping
    public Locacao adicionarUmaLocacao(@RequestBody LocacaoRequest request){
        return service.adicionarLocacao(request);
    }

    @GetMapping
    public List<Locacao> listarTodasAsLocacoes(){ return service.listarAsLocacoes(); }

    @GetMapping("/{id}")
    public Locacao buscaLocacaoPorId(@PathVariable Long id){
        return service.buscarLocacaoPorId(id);
    }

    @PutMapping("/{id}/devolver")
    public Locacao devolver(@PathVariable Long id){
        return service.devolverCarro(id);
    }
}
