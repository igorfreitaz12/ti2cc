package exercicio2;
import java.util.*;

public class Principal {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		DAO dao = new DAO();
		
		dao.conectar();

		int opt = 0;
		
		while(opt != 5) {
			System.out.printf("Selecione uma opcao:\n1) Listar\n2) Inserir\n3) Excluir\n4) Atualizar\n5) Sair\n");
			
			opt = Integer.parseInt(sc.nextLine());
			
			switch (opt) {
			
			case 1:
				System.out.println("==== Mostrar atletas === ");
				Atleta[] atletas = dao.getAtleta();
				for(int i = 0; i < atletas.length; i++) {
					System.out.println(atletas[i].toString());
				}
				break;
			case 2:
				System.out.println("Insira o nome:");
				String nome = sc.nextLine();
				System.out.println("Insira a posicao:");
				String posicao = sc.nextLine();
				System.out.println("Insira a idade:");
				int idade = Integer.parseInt(sc.nextLine());
				System.out.println("Insira a perna('E' Esquerda 'D' Direita):");
				char perna = sc.nextLine().charAt(0);
				
				Atleta atleta = new Atleta(nome,posicao,idade,perna);
				
				if(dao.inserirAtleta(atleta) == true) {
					System.out.println("Inserção com sucesso -> " + atleta.toString());
				}
				break;
			case 3:
				System.out.println("Insira o nome do atleta a ser excluido:");
				nome = sc.nextLine();
				dao.excluirAtleta(nome);
				break;
			case 4:
				System.out.println("Insira o nome do atleta a ser editado:");
				nome = sc.nextLine();
				System.out.println("Insira a nova posicao:");
				posicao = sc.nextLine();
				System.out.println("Insira a nova idade:");
				idade = Integer.parseInt(sc.nextLine());
				System.out.println("Insira a nova perna('E' Esquerda 'D' Direita):");
				perna = sc.nextLine().charAt(0);
				
				atleta = new Atleta(nome,posicao,idade,perna);
				
				dao.atualizarAtleta(atleta);
				break;
			case 5:
				System.out.println("Até logo!");
				break;
			default:
				System.out.println("Opção invalida!");
			}
			
				
			
		}
		
		dao.close();
	}
}
