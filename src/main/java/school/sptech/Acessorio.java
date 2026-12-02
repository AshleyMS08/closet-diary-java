package school.sptech;

public class Acessorio extends Peca {

    private String categoria;
    private String fechamento;

    public Acessorio() {
    }

    public Acessorio(Integer id, String nome, String marca, String cor, String tamanho, String material, String ocasiao,
                     String categoria, String fechamento) {
        super(id, nome, marca, cor, tamanho, material, ocasiao);
        this.categoria = categoria;
        this.fechamento = fechamento;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getFechamento() {
        return fechamento;
    }

    public void setFechamento(String fechamento) {
        this.fechamento = fechamento;
    }

    @Override
    public String getTipo() {
        return "ACESSORIO";
    }

    @Override
    public Boolean buscar(String query) {
        if (query == null || query.isBlank()) {
            return false;
        }
        return buscarAtributosComuns(query)
                || contemTexto(categoria, query)
                || contemTexto(fechamento, query);
    }

    @Override
    public String getDetalhesEspecificos() {
        return "Categoria: " + categoria + " | Fechamento: " + fechamento;
    }
}
