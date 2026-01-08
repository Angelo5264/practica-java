package logica;

import java.io.IOException;
import java.util.Scanner;
import java.util.regex.*;
import model.User;
import service.UserService;

public class RegistrarUsuarios {
	public void opcRegistrarUsuarios() throws IOException {
		Scanner ent = new Scanner(System.in);
		System.out.println("------ REGISTRAR USUARIOS ------");
		boolean estado = true;
		while (estado) {
			System.out.println("--------------------------------");
			boolean b = true;
			String id = null;
			while (b) {
				System.out.print("ID(maximo 8 digitos): ");
				id = ent.next();
				Pattern p = Pattern.compile("[0/9]{8}");
				Matcher m = p.matcher(id);
				b = m.matches();
				if (b = true) {
					b = false;
				} else {
					b = true;
				}
			}
			System.out.print("Nombre: ");
			String nombre = ent.next();
			System.out.print("Email: ");
			String email = ent.next();
			System.out.print("Edad: ");
			String edad = ent.next();
			System.out.println("--------------------------------");
			User user = new User(id, nombre, email, edad);
			UserService.registrarUsuarios(user);
			System.out.print("Desea agregar mas usuarios?(Si/No)");
			String opc = ent.next();
			if (opc.equalsIgnoreCase("no")) {
				estado = false;
			}

		}

	}
}
