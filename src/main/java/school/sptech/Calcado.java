package school.sptech;

public class Calcado extends Peca {

    private Integer numeracao;
    private String tipoSalto;
    private String estilo;

    public Calcado() {
    }

    public Calcado(Integer id, String nome, String marca, String cor, String tamanho, String material, String ocasiao,
                   Integer numeracao, String tipoSalto, String estilo) {
        super(id, nome, marca, cor, tamanho, material, ocasiao);
        this.numeracao = numeracao;
        this.tipoSalto = tipoSalto;
        this.estilo = estilo;
    }

    public Integer getNumeracao() {
        return numeracao;
    }

    public void setNumeracao(Integer numeracao) {
        this.numeracao = numeracao;
    }

    public String getTipoSalto() {
        return tipoSalto;
    }

    public void setTipoSalto(String tipoSalto) {
        this.tipoSalto = tipoSalto;
    }

    public String getEstilo() {
        return estilo;
    }

    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }

    @Override
    public String getTipo() {
        return "CALCADO";
    }

    @Override
    public Boolean buscar(String query) {
        if (query == null || query.isBlank()) {
            return false;
        }
        String numeracaoTexto = numeracao != null ? numeracao.toString() : null;
        return buscarAtributosComuns(query)
                || contemTexto(numeracaoTexto, query)
                || contemTexto(tipoSalto, query)
                || contemTexto(estilo, query);
    }

    @Override
    public String getDetalhesEspecificos() {
        return "Numeração: " + numeracao + " | Salto: " + tipoSalto + " | Estilo: " + estilo;
    }
}
