package exercicio2;

import java.sql.*;

public class DAO {
	private Connection conexao;
	
	public DAO() {
		conexao = null;
	}
	
	public boolean conectar() {
		String driverName = "org.postgresql.Driver";                    
		String serverName = "localhost";
		String mydatabase = "Elenco";
		int porta = 5432;
		String url = "jdbc:postgresql://" + serverName + ":" + porta +"/" + mydatabase;
		String username = "igorfreitaz12";
		String password = "telfworld";
		boolean status = false;

		try {
			Class.forName(driverName);
			conexao = DriverManager.getConnection(url, username, password);
			status = (conexao == null);
			System.out.println("Conexão efetuada com o postgres!");
		} catch (ClassNotFoundException e) { 
			System.err.println("Conexão NÃO efetuada com o postgres -- Driver não encontrado -- " + e.getMessage());
		} catch (SQLException e) {
			System.err.println("Conexão NÃO efetuada com o postgres -- " + e.getMessage());
		}

		return status;
	}
	
	public boolean close() {
		boolean status = false;
		
		try {
			conexao.close();
			status = true;
		} catch (SQLException e) {
			System.err.println(e.getMessage());
		}
		return status;
	}
	
	public boolean inserirAtleta(Atleta atleta) {
		boolean status = false;
		try {  
			Statement st = conexao.createStatement();
			st.executeUpdate("INSERT INTO atleta (nome, posicao, idade, perna) "
					       + "VALUES ('"+atleta.getNome()+ "', '" + atleta.getPosicao() + "', "  
					       + atleta.getIdade() + ", '" + atleta.getPerna() + "');");
			st.close();
			status = true;
		} catch (SQLException u) {  
			throw new RuntimeException(u);
		}
		return status;
	}
	
	public boolean atualizarAtleta(Atleta atleta) {
		boolean status = false;
		try {  
			Statement st = conexao.createStatement();
			String sql = "UPDATE atleta SET posicao = '" + atleta.getPosicao() + "', idade = "  
				       + atleta.getIdade() + ", perna = '" + atleta.getPerna() + "'"
					   + " WHERE nome = '" + atleta.getNome() + "'";
			st.executeUpdate(sql);
			st.close();                                                                            
			status = true;
		} catch (SQLException u) {  
			throw new RuntimeException(u);
		}
		return status;
	}
	
	public boolean excluirAtleta(String nome) {
		boolean status = false;
		try {  
			Statement st = conexao.createStatement();
			st.executeUpdate("DELETE FROM atleta WHERE nome = '" + nome + "'");
			st.close();
			status = true;
		} catch (SQLException u) {  
			throw new RuntimeException(u);
		}
		return status;
	}
	
	
	public Atleta[] getAtleta() {
		Atleta[] atletas = null;
		
		try {
			Statement st = conexao.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
			ResultSet rs = st.executeQuery("SELECT * FROM atleta");		
	         if(rs.next()){
	             rs.last();
	             atletas = new Atleta[rs.getRow()];
	             rs.beforeFirst();

	             for(int i = 0; rs.next(); i++) {
	                atletas[i] = new Atleta(rs.getString("nome"), rs.getString("posicao"), 
	                		                  rs.getInt("idade"), rs.getString("perna").charAt(0));
	             }
	          }
	          st.close();
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
		return atletas;
	}

	
	public Atleta[] getAtletasDestros() {
		Atleta[] atletas = null;
		
		try {
			Statement st = conexao.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
			ResultSet rs = st.executeQuery("SELECT * FROM atletas WHERE atleta.perna LIKE 'D'");		
	         if(rs.next()){
	             rs.last();
	             atletas = new Atleta[rs.getRow()];
	             rs.beforeFirst();

	             for(int i = 0; rs.next(); i++) {
		                atletas[i] = new Atleta(rs.getString("nome"), rs.getString("posicao"), 
                         		                  rs.getInt("idade"), rs.getString("perna").charAt(0));
	             }
	          }
	          st.close();
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
		return atletas;
	}
}
