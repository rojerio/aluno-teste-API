
package com.example.demo.service;

import com.example.demo.entity.Aluno;
import com.example.demo.repository.AlunoRepository;
import com.example.demo.dto.AlunoRequestDTO;
import com.example.demo.dto.AlunoResponseDTO;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {

    private final AlunoRepository repository;

    public AlunoService(AlunoRepository repository) {
        this.repository = repository;
    }

    // Cadastrar aluno
    public AlunoResponseDTO salvar(AlunoRequestDTO dto) {

        Aluno aluno = new Aluno();

        aluno.setNome(dto.getNome());
        aluno.setIdade(dto.getIdade());
        aluno.setClasse(dto.getClasse());

        Aluno salvo = repository.save(aluno);

        return converterParaDTO(salvo);
    }

    // Listar alunos
    public List<AlunoResponseDTO> listar() {

        return repository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    // Buscar aluno por ID
    public AlunoResponseDTO buscarPorId(Long id) {

        Aluno aluno = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Aluno não encontrado"));

        return converterParaDTO(aluno);
    }

    // Converter entidade para DTO
    private AlunoResponseDTO converterParaDTO(Aluno aluno) {

        return new AlunoResponseDTO(
                aluno.getId(),
                aluno.getNome(),
                aluno.getIdade(),
                aluno.getClasse()
        );
    }
}
