package com.carros.locadora.service;

import com.carros.locadora.model.Carro;
import com.carros.locadora.repository.CarroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarroService {
    private final CarroRepository repository;

    public CarroService(CarroRepository meuRepository) {
        this.repository = meuRepository;
    }

    public Carro adicionarCarro(Carro carro){
        return repository.save(carro);
    }

    public List<Carro> listarTodosOsCarros(){
        return repository.findAll();
    }

    public Carro buscarPorId(Long id){
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException(
                "Entidade com id " + id + " nao encontrada"));
    }

    public Carro alugarCarro(Long id){
        Carro carro = buscarPorId(id);
        carro.alugar();
        return repository.save(carro);
    }

    public Carro devolverCarro(Long id){
        Carro carro = buscarPorId(id);
        carro.devolver();
        return repository.save(carro);
    }

    public Carro atualizarCarro(Long id, Carro dadosAtualizados){
        Carro carro = buscarPorId(id);

        carro.setModel(dadosAtualizados.getModel());
        carro.setMarca(dadosAtualizados.getMarca());
        carro.setCor(dadosAtualizados.getCor());
        carro.setAno(dadosAtualizados.getAno());
        carro.setPlaca(dadosAtualizados.getPlaca());

        return repository.save(carro);
    }

    public List<Carro> deletar(Long id){
        Carro carro = buscarPorId(id);
        repository.delete(carro);
        return null;
    }
}
