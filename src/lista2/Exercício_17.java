package lista2;

import java.util.Scanner;

public class Exercício_17 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		 Exercício 17 - Login com tentativas
		 
		 Scanner ex17 = new Scanner(System.in);
			
		 String login = "admin";
		 String senha = "1234";
		 
		 int tent;
		 
		 for (tent = 1; tent <= 3; tent++) {
		 
		 System.out.print("Login: ");
		 String loginTyped = ex17.nextLine();
		 
		 System.out.print("Senha: ");
		 String senhaTyped = ex17.nextLine();
		 
			 if (loginTyped.equals(login) && senhaTyped.equals(senha)) {
				 System.out.println("Acesso permitido");
				 break;
				 } else {
				 System.out.println("Dados incorretos");
				 }
		 }
		 if (tent > 3) {
		 System.out.println("Conta bloqueada");
		 }
		 
		 
		 ex17.close();
	}
}
