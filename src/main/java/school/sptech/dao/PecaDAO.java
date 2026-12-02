package school.sptech.dao;

import school.sptech.Acessorio;
import school.sptech.Calcado;
import school.sptech.Peca;
import school.sptech.Roupa;
import school.sptech.exceptions.DadosInvalidosException;
import school.sptech.exceptions.PecaNaoEncontradaException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class PecaDAO {

    public void cadastrar(Peca peca) throws SQLException {
        if (peca == null) {
            throw new DadosInvalidosException("A peça não pode ser nula.");
        }

        String sql = """
                INSERT INTO peca (
                    nome, marca, cor, tamanho, material, ocasiao, tipo,
                    tipo_manga, estampa, comprimento,
                    numeracao, tipo_salto, estilo,
                    categoria, fechamento
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, peca.getNome());
            stmt.setString(2, peca.getMarca());
            stmt.setString(3, peca.getCor());
            stmt.setString(4, peca.getTamanho());
            stmt.setString(5, peca.getMaterial());
            stmt.setString(6, peca.getOcasiao());
            stmt.setString(7, peca.getTipo());

            limparCamposEspecificos(stmt);

            if (peca instanceof Roupa roupa) {
                stmt.setString(8, roupa.getTipoManga());
                stmt.setString(9, roupa.getEstampa());
                stmt.setString(10, roupa.getComprimento());
            } else if (peca instanceof Calcado calcado) {
                if (calcado.getNumeracao() != null) {
                    stmt.setInt(11, calcado.getNumeracao());
                }
                stmt.setString(12, calcado.getTipoSalto());
                stmt.setString(13, calcado.getEstilo());
            } else if (peca instanceof Acessorio acessorio) {
                stmt.setString(14, acessorio.getCategoria());
                stmt.setString(15, acessorio.getFechamento());
            }

            stmt.executeUpdate();

            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    peca.setId(keys.getInt(1));
                }
            }
        }
    }

    public List<Peca> listarTodas() throws SQLException {
        List<Peca> pecas = new ArrayList<>();
        String sql = "SELECT * FROM peca ORDER BY id";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                pecas.add(mapearPeca(rs));
            }
        }
        return pecas;
    }

    public List<Peca> buscarPorNome(String termo) throws SQLException {
        List<Peca> pecas = new ArrayList<>();
        if (termo == null || termo.isBlank()) {
            return pecas;
        }

        String sql = "SELECT * FROM peca WHERE LOWER(nome) LIKE LOWER(?) ORDER BY id";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + termo.trim() + "%");

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    pecas.add(mapearPeca(rs));
                }
            }
        }
        return pecas;
    }

    public Peca buscarPorId(Integer id) throws SQLException {
        if (id == null) {
            throw new DadosInvalidosException("O ID informado é inválido.");
        }

        String sql = "SELECT * FROM peca WHERE id = ?";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearPeca(rs);
                }
            }
        }
        throw new PecaNaoEncontradaException("Peça com ID " + id + " não encontrada no banco de dados.");
    }

    private void limparCamposEspecificos(PreparedStatement stmt) throws SQLException {
        stmt.setNull(8, Types.VARCHAR);
        stmt.setNull(9, Types.VARCHAR);
        stmt.setNull(10, Types.VARCHAR);
        stmt.setNull(11, Types.INTEGER);
        stmt.setNull(12, Types.VARCHAR);
        stmt.setNull(13, Types.VARCHAR);
        stmt.setNull(14, Types.VARCHAR);
        stmt.setNull(15, Types.VARCHAR);
    }

    private Peca mapearPeca(ResultSet rs) throws SQLException {
        Integer id = rs.getInt("id");
        String nome = rs.getString("nome");
        String marca = rs.getString("marca");
        String cor = rs.getString("cor");
        String tamanho = rs.getString("tamanho");
        String material = rs.getString("material");
        String ocasiao = rs.getString("ocasiao");
        String tipo = rs.getString("tipo");

        if ("ROUPA".equalsIgnoreCase(tipo)) {
            return new Roupa(
                    id, nome, marca, cor, tamanho, material, ocasiao,
                    rs.getString("tipo_manga"),
                    rs.getString("estampa"),
                    rs.getString("comprimento")
            );
        }
        if ("CALCADO".equalsIgnoreCase(tipo)) {
            return new Calcado(
                    id, nome, marca, cor, tamanho, material, ocasiao,
                    rs.getObject("numeracao", Integer.class),
                    rs.getString("tipo_salto"),
                    rs.getString("estilo")
            );
        }
        if ("ACESSORIO".equalsIgnoreCase(tipo)) {
            return new Acessorio(
                    id, nome, marca, cor, tamanho, material, ocasiao,
                    rs.getString("categoria"),
                    rs.getString("fechamento")
            );
        }

        throw new SQLException("Tipo de peça desconhecido no banco: " + tipo);
    }
}
