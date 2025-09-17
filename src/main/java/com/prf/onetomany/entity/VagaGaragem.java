package com.prf.onetomany.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Responsável por gerar os getters e setters
@AllArgsConstructor // Responsável por gerar o construtor com todos os argumentos
@NoArgsConstructor // Responsável por gerar o construtor sem argumentos
@Entity // Responsável por indicar que a classe é uma entidade
@Table(name = "vagas")
public class VagaGaragem {
    @Id // Responsável por indicar que o atributo é uma chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Responsável por indicar que o valor do atributo é gerado automaticamente
    private Long id;

    private String numero;

    @ManyToOne // RELACIONAMENTO N:1
    @JoinColumn(name = "morador_id") // Responsável por indicar o nome da coluna que será criada na tabela vagas
    @JsonBackReference // lida com relacionamentos bidirecionais e evita loops infinitos
    private Morador morador;
}