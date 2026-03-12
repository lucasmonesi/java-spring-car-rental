package com.carros.locadora.service;

import com.carros.locadora.model.Carro;
import com.carros.locadora.model.Cliente;
import com.carros.locadora.model.Locacao;
import com.carros.locadora.repository.CarroRepository;
import com.carros.locadora.repository.ClienteRepository;
import com.carros.locadora.repository.LocacaoRepository;
import com.carros.locadora.request.LocacaoRequest;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDate;
import java.util.List;

@Service
public class LocacaoService {
    private final LocacaoRepository repository;
    private final ClienteRepository clienteRepository;
    private final CarroRepository carroRepository;

    public LocacaoService(LocacaoRepository repository, ClienteRepository clienteRepository, CarroRepository carroRepository) {
        this.repository = repository;
        this.clienteRepository = clienteRepository;
        this.carroRepository = carroRepository;
    }

    public Locacao adicionarLocacao(LocacaoRequest request){
        Cliente cliente = clienteRepository.findById(request.getClienteId()).orElseThrow(() -> new EntityNotFoundException(
                "Cliente não encontrado"));
        Carro carro = carroRepository.findById(request.getCarroId()).orElseThrow(() -> new EntityNotFoundException(
                "Carro não encontrado"));

        if (carro.isAlugado()) {
            throw new IllegalArgumentException("O carro já está alugado.");
        }

        carro.alugar();
        Locacao locacao = new Locacao(cliente, carro, LocalDate.now(), null);
        return repository.save(locacao);
    }

    public List<Locacao> listarAsLocacoes(){ return repository.findAll(); }

    public Locacao buscarLocacaoPorId(Long id){
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException(
                "Entidade com id " + id + " não foi encontrada."));
    }

    public Locacao devolverCarro(Long id){
        Locacao locacao = buscarLocacaoPorId(id);

        if (locacao.getDataFim() != null) {
            throw new IllegalStateException("Essa locação já foi finalizada.");
        }

        locacao.setDataFim(LocalDate.now());
        locacao.getCarro().devolver();

        return repository.save(locacao);
    }
}
