package dao;

import model.Produto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO extends DAO {	
	public ProdutoDAO() {
		super();
		conectar();
	}
	
	@Override
	protected void finalize() throws Throwable {
		close();
		super.finalize();
	}
	
	public boolean insert(Produto produto) {
		boolean status = false;
		String sql = "INSERT INTO produto (descricao, preco, quantidade, data_fabricacao, data_validade) VALUES (?, ?, ?, ?, ?)";
		
		// CORREÇÃO: Adicionado Statement.RETURN_GENERATED_KEYS
		try (PreparedStatement st = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			st.setString(1, produto.getDescricao());
			st.setFloat(2, produto.getPreco());
			st.setInt(3, produto.getQuantidade());
			st.setTimestamp(4, Timestamp.valueOf(produto.getDataFabricacao()));
			st.setDate(5, Date.valueOf(produto.getDataValidade()));
			
			st.executeUpdate();
			
			// CORREÇÃO: Recupera a chave gerada e a atribui ao objeto
			try (ResultSet generatedKeys = st.getGeneratedKeys()) {
				if (generatedKeys.next()) {
					produto.setId(generatedKeys.getInt(1));
				}
			}
			
			status = true;
		} catch (SQLException u) {  
			throw new RuntimeException(u);
		}
		return status;
	}

	public Produto get(int id) {
		Produto produto = null;
		String sql = "SELECT * FROM produto WHERE id = ?";
		try (PreparedStatement st = conexao.prepareStatement(sql)) {
			st.setInt(1, id);
			try (ResultSet rs = st.executeQuery()) {
				if(rs.next()){            
					produto = new Produto(rs.getInt("id"), rs.getString("descricao"), rs.getFloat("preco"), 
									  rs.getInt("quantidade"), 
									  rs.getTimestamp("data_fabricacao").toLocalDateTime(),
									  rs.getDate("data_validade").toLocalDate());
				}
			}
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
		return produto;
	}
	
	public List<Produto> get() {
		return get("");
	}
	
	public List<Produto> getOrderByID() {
		return get("id");		
	}
	
	public List<Produto> getOrderByDescricao() {
		return get("descricao");		
	}
	
	public List<Produto> getOrderByPreco() {
		return get("preco");		
	}
	
	private List<Produto> get(String orderBy) {
		List<Produto> produtos = new ArrayList<>();
		String sql = "SELECT * FROM produto" + ((orderBy.trim().isEmpty()) ? "" : (" ORDER BY " + orderBy));
		
		try (Statement st = conexao.createStatement();
			 ResultSet rs = st.executeQuery(sql)) {
	        while(rs.next()) {	            	
	        	Produto p = new Produto(rs.getInt("id"), rs.getString("descricao"), rs.getFloat("preco"), 
	        			                rs.getInt("quantidade"),
	        			                rs.getTimestamp("data_fabricacao").toLocalDateTime(),
	        			                rs.getDate("data_validade").toLocalDate());
	            produtos.add(p);
	        }
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
		return produtos;
	}
	
	public boolean update(Produto produto) {
		boolean status = false;
		String sql = "UPDATE produto SET descricao = ?, preco = ?, quantidade = ?, data_fabricacao = ?, data_validade = ? WHERE id = ?";
		try (PreparedStatement st = conexao.prepareStatement(sql)) {
			st.setString(1, produto.getDescricao());
			st.setFloat(2, produto.getPreco());
			st.setInt(3, produto.getQuantidade());
			st.setTimestamp(4, Timestamp.valueOf(produto.getDataFabricacao()));
			st.setDate(5, Date.valueOf(produto.getDataValidade()));
			st.setInt(6, produto.getID());
			st.executeUpdate();
			status = true;
		} catch (SQLException u) {  
			throw new RuntimeException(u);
		}
		return status;
	}
	
	public boolean delete(int id) {
		boolean status = false;
		String sql = "DELETE FROM produto WHERE id = ?";
		try (PreparedStatement st = conexao.prepareStatement(sql)) {
			st.setInt(1, id);
			st.executeUpdate();
			status = true;
		} catch (SQLException u) {  
			throw new RuntimeException(u);
		}
		return status;
	}
}

