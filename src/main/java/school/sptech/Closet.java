package school.sptech;

import school.sptech.exceptions.DadosInvalidosException;
import school.sptech.exceptions.PecaNaoEncontradaException;

import java.util.ArrayList;
import java.util.List;

public class Closet {

    private String nome;
    private List<Peca> pecas;

    public Closet(String nome) {
        this.nome = nome;
        this.pecas = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public List<Peca> getPecas() {
        return pecas;
    }

    public void atualizarPecas(List<Peca> novasPecas) {
        this.pecas = novasPecas != null ? new ArrayList<>(novasPecas) : new ArrayList<>();
    }

    public void adicionarPeca(Peca peca) {
        if (peca == null) {
            throw new DadosInvalidosException("A peça não pode ser nula.");
        }
        if (peca.getNome() == null || peca.getNome().isBlank()) {
            throw new DadosInvalidosException("O nome da peça é obrigatório.");
        }
        if (peca instanceof Calcado calcado) {
            if (calcado.getNumeracao() == null || calcado.getNumeracao() <= 0) {
                throw new DadosInvalidosException("A numeração do calçado deve ser maior que zero.");
            }
        }
        pecas.add(peca);
    }

    public List<Peca> listarPecas() {
        return new ArrayList<>(pecas);
    }

    public List<Peca> buscarPeca(String query) {
        List<Peca> encontradas = new ArrayList<>();
        if (query == null || query.isBlank()) {
            return encontradas;
        }
        for (Peca peca : pecas) {
            if (Boolean.TRUE.equals(peca.buscar(query))) {
                encontradas.add(peca);
            }
        }
        return encontradas;
    }

    public Peca buscarPorId(Integer id) {
        if (id == null) {
            throw new DadosInvalidosException("O ID informado é inválido.");
        }
        for (Peca peca : pecas) {
            if (id.equals(peca.getId())) {
                return peca;
            }
        }
        throw new PecaNaoEncontradaException("Nenhuma peça encontrada com o ID " + id + ".");
    }

    private Integer contarPorTipo(Class<? extends Peca> tipo) {
        Integer total = 0;
        for (Peca peca : pecas) {
            if (tipo.isInstance(peca)) {
                total++;
            }
        }
        return total;
    }

    public Integer getQuantidadeRoupas() {
        return contarPorTipo(Roupa.class);
    }

    public Integer getQuantidadeCalcados() {
        return contarPorTipo(Calcado.class);
    }

    public Integer getQuantidadeAcessorios() {
        return contarPorTipo(Acessorio.class);
    }
}
