package service;

import java.nio.file.*;
import util.RegistroListas;
import java.io.File;
import java.io.BufferedReader;
import java.nio.charset.*;
import java.io.IOException;
import model.User;

public class CargarArchivo{
	private static BufferedReader read;
	public static  void cargarArchivo()throws IOException{
		File file = new File("/home/angelo/Documentos/proyecto-java/data/registro.txt");
		if(!file.exists()){
			System.out.println("Archivo no encontrado o no existente");
			return;	
		}
		Charset charset = Charset.forName("UTF-8");
		Path path = FileSystems.getDefault().getPath("/home/angelo/Documentos/proyecto-java/data","registro.txt");
		String linea=null;
		
		try{
			read= Files.newBufferedReader(path,charset);
			while((linea=read.readLine())!=null ){
				String[] userArchivo=linea.split("\\|");
				String id=null,nombre=null,email=null,edad=null;
				id = userArchivo[0];
				nombre = userArchivo[1];
				email= userArchivo[2];
				edad = userArchivo[3];
				User user =new User(id,nombre,email,edad);
				RegistroListas.usuarios.add(user);
			}
		}catch(IOException e){
			System.out.println("Error en clase Cargar Archivo"+e.getMessage());
		
		}finally{
			if(read!=null) {
				read.close();	
			}			
		}


	}

}

