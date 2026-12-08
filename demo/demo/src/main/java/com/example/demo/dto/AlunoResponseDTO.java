
package com.example.demo.dto;

public class AlunoResponseDTO {

    private Long id;
    private String nome;
    private Integer idade;
    private String classe;

    public AlunoResponseDTO(Long id, String nome, Integer idade, String classe) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.classe = classe;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Integer getIdade() {
        return idade;
    }

    public String getClasse() {
        return classe;
    }
}
