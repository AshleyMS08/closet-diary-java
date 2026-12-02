package school.sptech;

public class Roupa extends Peca {

    private String tipoManga;
    private String estampa;
    private String comprimento;

    public Roupa() {
    }

    public Roupa(Integer id, String nome, String marca, String cor, String tamanho, String material, String ocasiao,
                 String tipoManga, String estampa, String comprimento) {
        super(id, nome, marca, cor, tamanho, material, ocasiao);
        this.tipoManga = tipoManga;
        this.estampa = estampa;
        this.comprimento = comprimento;
    }

    public String getTipoManga() {
        return tipoManga;
    }

    public void setTipoManga(String tipoManga) {
        this.tipoManga = tipoManga;
    }

    public String getEstampa() {
        return estampa;
    }

    public void setEstampa(String estampa) {
        this.estampa = estampa;
    }

    public String getComprimento() {
        return comprimento;
    }

    public void setComprimento(String comprimento) {
        this.comprimento = comprimento;
    }

    @Override
    public String getTipo() {
        return "ROUPA";
    }

    @Override
    public Boolean buscar(String query) {
        if (query == null || query.isBlank()) {
            return false;
        }
        return buscarAtributosComuns(query)
                || contemTexto(tipoManga, query)
                || contemTexto(estampa, query)
                || contemTexto(comprimento, query);
    }

    @Override
    public String getDetalhesEspecificos() {
        return "Manga: " + tipoManga + " | Estampa: " + estampa + " | Comprimento: " + comprimento;
    }
}
