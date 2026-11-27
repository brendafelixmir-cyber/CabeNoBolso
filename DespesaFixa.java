package model;

import java.math.BigDecimal;
import java.util.List;

public class DespesaFixa extends Despesa {

    public DespesaFixa(String descricao, BigDecimal valor, List<Participante> participantes) {
        super(descricao, valor, participantes);
    }
@Override
public BigDecimal calcularValorPara(Participante participante) {
    if (getParticipantes().contains(participante)) {
        return getValor().divide(
            BigDecimal.valueOf(getParticipantes().size()),
            2,
            java.math.RoundingMode.DOWN
        );
    }

    return BigDecimal.ZERO;
}
}