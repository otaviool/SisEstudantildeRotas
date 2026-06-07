package model;

import java.sql.Time;

public class Rota {
    private int id;
    private String nome;
    private Time horarioPartida;
    private int capacidadeMaxima;
    private boolean ativa;
    private Integer idVeiculo; // FK to Veiculo

    // apenas para exibição
    private String nomeVeiculo;

    public Rota() {}

    public Rota(int id, String nome, Time horarioPartida, int capacidadeMaxima, boolean ativa, Integer idVeiculo) {
        this.id = id;
        this.nome = nome;
        this.horarioPartida = horarioPartida;
        this.capacidadeMaxima = capacidadeMaxima;
        this.ativa = ativa;
        this.idVeiculo = idVeiculo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Time getHorarioPartida() {
        return horarioPartida;
    }

    public void setHorarioPartida(Time horarioPartida) {
        this.horarioPartida = horarioPartida;
    }

    public int getCapacidadeMaxima() {
        return capacidadeMaxima;
    }

    public void setCapacidadeMaxima(int capacidadeMaxima) {
        this.capacidadeMaxima = capacidadeMaxima;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

    public Integer getIdVeiculo() {
        return idVeiculo;
    }

    public void setIdVeiculo(Integer idVeiculo) {
        this.idVeiculo = idVeiculo;
    }

    public String getNomeVeiculo() {
        return nomeVeiculo;
    }

    public void setNomeVeiculo(String nomeVeiculo) {
        this.nomeVeiculo = nomeVeiculo;
    }

    @Override
    public String toString() {
        return "Rota{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", horarioPartida=" + horarioPartida +
                ", capacidadeMaxima=" + capacidadeMaxima +
                ", ativa=" + ativa +
                ", idVeiculo=" + idVeiculo +
                ", nomeVeiculo='" + nomeVeiculo + '\'' +
                '}';
    }
}
