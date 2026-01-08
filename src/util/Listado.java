package util;
import util.RegistroListas;
import model.User;
import service.CargarArchivo;
import java.io.IOException;
public class Listado {
	//Listar ususarios
	public void listar()throws IOException{
		for(User user : RegistroListas.usuarios){
			System.out.println("---------------------------------");
			System.out.println("Usuario: "+user.getNombre());
			System.out.println("ID: "+user.getId());
			System.out.println("Email: "+user.getEmail());
			System.out.println("Edad: "+user.getEdad());
			System.out.println("---------------------------------");
		}
	} 
}
