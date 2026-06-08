package com.generation.projeto_final_bloco_02.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_categorias")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O atributo descrição é obrigatório!")
    @Size(min = 5, max = 255, message = "A descrição deve conter entre 5 e 255 caracteres")
    private String descricao;

    
    public Long getId() {
    	return id; }
    
    public void setId(Long id) {
    	this.id = id; }
    
    public String getDescricao() {
    	return descricao; }
    
    public void setDescricao(String descricao) {
    	this.descricao = descricao; }
    
}