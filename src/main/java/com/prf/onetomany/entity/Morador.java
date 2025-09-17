package com.prf.onetomany.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data // Responsável por gerar os getters e setters
@AllArgsConstructor // Responsável por gerar o construtor com todos os argumentos
@NoArgsConstructor // Responsável por gerar o construtor sem argumentos
@Entity // Responsável por indicar que a classe é uma entidade
@Table(name = "moradores") // Responsável por indicar o nome da tabela
public class Morador {
    @Id // Responsável por indicar que o atributo é uma chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Responsável por indicar que o valor do atributo é gerado automaticamente
    private Long id;

    private String nome;

    @OneToMany(mappedBy = "morador", cascade = CascadeType.ALL, fetch = FetchType.EAGER) // RELACIONAMENTO 1:N
    @JsonManagedReference // lida com relacionamentos bidirecionais e evita loops infinitos
    private List<VagaGaragem> vagasGaragem;
}