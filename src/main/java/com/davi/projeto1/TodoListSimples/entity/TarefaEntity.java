package com.davi.projeto1.TodoListSimples.entity;

import com.davi.projeto1.TodoListSimples.enums.TipoPrioridade;
import com.davi.projeto1.TodoListSimples.enums.TipoStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "T_TARF")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
public class TarefaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TARF_ID")
    private Long id;

    @Column(name = "TARF_TIT", nullable = false, length = 100)
    private String titulo;

    @Column(name = "TARF_DESC", length = 255)
    private String descricao;

    @Column(name = "TARF_DT_CRI")
    @CreationTimestamp
    private LocalDateTime dataCriacao;

    @CreationTimestamp
    @Column(name = "TARF_DT_ATU")
    private LocalDateTime dataAtualizacao;

    @CreationTimestamp
    @Column(name = "TARF_DT_CONC")
    private LocalDateTime dataConcluido;

    @Column(name = "TARF_PRAZ")
    private LocalDateTime prazo;

    @Column(name = "TARF_STS")
    @Enumerated(EnumType.STRING)
    private TipoStatus status;

    @Column(name = "TARF_PRIOR")
    @Enumerated(EnumType.STRING)
    private TipoPrioridade nivelPrioridade;

    @Column(name = "TARF_CONCL")
    private boolean isConcluido;
}
