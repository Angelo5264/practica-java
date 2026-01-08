package service;


public class Menu{
	private static String menu="""
					Menu
				-------------------
				1.- Registrar Usuarios
				2.- Listar Usuarios
				3.- Buscar Usuario por email
				4.- Salir
			    """;
	public static void menu(){
		System.out.println(menu);
	}

}
