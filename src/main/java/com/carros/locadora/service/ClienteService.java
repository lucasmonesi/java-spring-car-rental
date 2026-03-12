package com.carros.locadora.service;

import com.carros.locadora.model.Carro;
import com.carros.locadora.model.Cliente;
import com.carros.locadora.repository.ClienteRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public Cliente adicionarCliente(Cliente cliente){
        return repository.save(cliente);
    }

    public List<Cliente> listarTodosOsClientes(){
        return repository.findAll();
    }

    public Cliente buscarClientePorId(Long id){
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException(
                "Entidade com id " + id + " não encontrada"));
    }

    public Cliente atualizarOCliente(Long id, Cliente clienteAtualizado){
        Cliente cliente = buscarClientePorId(id);
        cliente.setNome(clienteAtualizado.getNome());
        cliente.setCpf(clienteAtualizado.getCpf());
        cliente.setEmail(clienteAtualizado.getEmail());

        return repository.save(cliente);
    }

    public List<Cliente> deletarCliente(Long id){
        Cliente cliente = buscarClientePorId(id);
        repository.delete(cliente);
        return null;
    }
}
