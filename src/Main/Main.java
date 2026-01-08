package Main;

import logica.RegistrarUsuarios;
import logica.ListarUsuarios;
import service.CargarArchivo;
import service.Menu;
import java.util.Scanner;
import java.io.IOException;
public class Main {
	public static void main(String[] args) throws IOException{
		boolean estado = true;
		Scanner ent = new Scanner(System.in);
		int opc;
		while (estado) {
			Menu.menu();
			System.out.print("Opcion: ");
			opc = ent.nextInt();
			switch (opc) {
			case 1 -> {
				RegistrarUsuarios registrar =new RegistrarUsuarios();
				registrar.opcRegistrarUsuarios();
			}
			case 2 -> {
				CargarArchivo.cargarArchivo();
				ListarUsuarios listar = new ListarUsuarios();
				listar.listarUsuarios();
			}
			case 3 -> {
				System.exit(0);
			}
			case 4 -> {
				System.exit(0);
			}
			default -> System.out.println("Opcion no valida");

			}
		}

	}
}
