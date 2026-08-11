package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.lang.String; 

public class Paciente {
    //atributos
    private int id;
    private String nome;
    private LocalDate dt_nascimento;
    private String cpf;
    private String telefone;
    private String Status;

public String getNome() {
        return nome;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }


    public LocalDate getDt_nascimento() {
        return dt_nascimento;
    }


    public void setDt_nascimento(LocalDate dt_nascimento) {
        this.dt_nascimento = dt_nascimento;
    }


    public String getCpf() {
        return cpf;
    }


    public void setCpf(String cpf) {
        this.cpf = cpf;
    }


    public String getTelefone() {
        return telefone;
    }


    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }


    public String getStatus() {
        return Status;
    }


    public void setStatus(String status) {
        Status = status;
    }


//constructor
public Paciente(int id, String nome, LocalDate dt_nascimento, String cpf, String telefone){
    this.id = id;
    this.nome = nome;
    this.dt_nascimento = dt_nascimento;
    this.cpf = cpf;
    this.telefone = telefone;

    this.Status = "A";
}


public int getId() {
    return this.id;
}

public void setNome(String nome, LocalDateTime dt_nascimento, String cpf, String telefone) {
    this.nome = nome;
    
}

}