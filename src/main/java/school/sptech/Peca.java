package school.sptech;

public abstract class Peca {

    private Integer id;
    private String nome;
    private String marca;
    private String cor;
    private String tamanho;
    private String material;
    private String ocasiao;

    protected Peca() {
    }

    protected Peca(Integer id, String nome, String marca, String cor, String tamanho, String material, String ocasiao) {
        this.id = id;
        this.nome = nome;
        this.marca = marca;
        this.cor = cor;
        this.tamanho = tamanho;
        this.material = material;
        this.ocasiao = ocasiao;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getOcasiao() {
        return ocasiao;
    }

    public void setOcasiao(String ocasiao) {
        this.ocasiao = ocasiao;
    }

    protected Boolean contemTexto(String campo, String query) {
        if (campo == null || query == null || query.isBlank()) {
            return false;
        }
        return campo.toLowerCase().contains(query.trim().toLowerCase());
    }

    protected Boolean buscarAtributosComuns(String query) {
        return contemTexto(nome, query)
                || contemTexto(marca, query)
                || contemTexto(cor, query)
                || contemTexto(tamanho, query)
                || contemTexto(material, query)
                || contemTexto(ocasiao, query);
    }

    public abstract String getTipo();

    public abstract Boolean buscar(String query);

    public abstract String getDetalhesEspecificos();

    public void exibirDetalhes() {
        System.out.println("  ✿ [" + getTipo() + "] #" + (id != null ? id : "-") + " — " + nome);
        System.out.println("    Marca: " + marca + " | Cor: " + cor + " | Tamanho: " + tamanho);
        System.out.println("    Material: " + material + " | Ocasião: " + ocasiao);
        System.out.println("    Detalhes: " + getDetalhesEspecificos());
    }
}
