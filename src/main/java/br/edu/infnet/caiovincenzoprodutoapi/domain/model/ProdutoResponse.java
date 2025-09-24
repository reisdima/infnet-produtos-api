package br.edu.infnet.caiovincenzoprodutoapi.domain.model;

import br.edu.infnet.caiovincenzoprodutoapi.domain.model.deserializer.ProdutoResponseDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

@JsonDeserialize(using = ProdutoResponseDeserializer.class)
public class ProdutoResponse {

    private String nome;
    private String quantidade;
    private String unidade;
    private String marca;
    private String codigoDeBarras;
    private String code;

    @Override
    public String toString() {
        return "ProdutoResponse{" +
                "nome='" + nome + '\'' +
                ", quantidade='" + quantidade + '\'' +
                ", unidade='" + unidade + '\'' +
                ", marca='" + marca + '\'' +
                ", codigoDeBarras='" + codigoDeBarras + '\'' +
                ", code='" + code + '\'' +
                '}';
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(String quantidade) {
        this.quantidade = quantidade;
    }

    public String getUnidade() {
        return unidade;
    }

    public void setUnidade(String unidade) {
        this.unidade = unidade;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getCodigoDeBarras() {
        return codigoDeBarras;
    }

    public void setCodigoDeBarras(String codigoDeBarras) {
        this.codigoDeBarras = codigoDeBarras;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

}
