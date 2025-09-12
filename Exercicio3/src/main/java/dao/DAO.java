package dao;

import java.sql.*;

public class DAO {
	protected Connection conexao;
	
	public DAO() {
		conexao = null;
	}
	
	public boolean conectar() {
		// As credenciais abaixo são baseadas no seu arquivo dump.sql.
		// Verifique se correspondem à sua configuração local do PostgreSQL.
		String driverName = "org.postgresql.Driver";                    
		String serverName = "localhost";
		String mydatabase = "Estoque"; // Verifique se o nome do banco é este
		int porta = 5432;
		String url = "jdbc:postgresql://" + serverName + ":" + porta +"/" + mydatabase;
		String username = "igorfreitaz12"; // Usuário do seu dump.sql
		String password = "telfworld"; // Senha padrão, ajuste se for diferente
		boolean status = false;

		try {
			Class.forName(driverName);
			conexao = DriverManager.getConnection(url, username, password);
			status = (conexao != null); // status é true se a conexão NÃO for nula
			if(status) {
				System.out.println("Conexão efetuada com o postgres!");
			}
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
			if (conexao != null) {
				conexao.close();
				status = true;
			}
		} catch (SQLException e) {
			System.err.println(e.getMessage());
		}
		return status;
	}
}
