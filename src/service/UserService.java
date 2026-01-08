package service;

//Import de clases
import model.User;

//Imports para manejar .txt
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileWriter;
public class UserService{
	private static FileWriter fileAppend=null;
	private static BufferedWriter writer=null;

	//Registrar usuarios
	public static void registrarUsuarios(User user)throws IOException{
		File file =new File("/home/angelo/Documentos/proyecto-java/data/registro.txt");
		if(!file.exists()){
			file.createNewFile();
		}
		try{
			fileAppend= new FileWriter(file, true);
			writer=new BufferedWriter(fileAppend);
			String userFormat=user.getId()+"|"+user.getNombre()+"|"+user.getEmail()+"|"+user.getEdad();
			writer.write(userFormat);
			writer.newLine();
		}catch(IOException e){
			System.out.println("Error en clase UserService.java"+e.getMessage());
		}finally{
			writer.close();
		}
	}
}
