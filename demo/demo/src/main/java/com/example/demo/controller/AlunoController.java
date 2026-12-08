
package com.example.demo.controller;

import com.example.demo.dto.AlunoRequestDTO;
import com.example.demo.dto.AlunoResponseDTO;
import com.example.demo.service.AlunoService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService service;

    public AlunoController(AlunoService service) {
        this.service = service;
    }

    // Cadastrar aluno
    @PostMapping
    public AlunoResponseDTO salvar(@RequestBody AlunoRequestDTO dto) {
        return service.salvar(dto);
    }

    // Listar alunos
    @GetMapping
    public List<AlunoResponseDTO> listar() {
        return service.listar();
    }

    // Buscar aluno por ID
    @GetMapping("/{id}")
    public AlunoResponseDTO buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }
}
