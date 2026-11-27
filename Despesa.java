package model;

import java.math.BigDecimal;
import java.util.List;

public abstract class Despesa {

    private String descricao;
    private BigDecimal valor;
    private List<Participante> participantes;
public Despesa(String descricao, BigDecimal valor, List<Participante> participantes) {
    this.descricao = descricao;
    this.valor = valor;
    this.participantes = participantes;
}
public String getDescricao() {
    return descricao;
}

public BigDecimal getValor() {
    return valor;
}

public List<Participante> getParticipantes() {
    return participantes;
}
public abstract BigDecimal calcularValorPara(Participante participante);
}
    
