package model;


public class User{
	private String id;
	private String nombre;
	private String email;
	private String edad;
	
	// Constructor de objeto usuario completo 	
	public User(String id, String nombre,String email, String edad){
		this.id=id;
		this.nombre=nombre;
		this.email=email;
		this.edad=edad;
	}

	
	/*
	 *=========================	
	 *	   Setters
	 *=========================
	 *
	 * */
	public void setId(String id){
		this.id=id;
	}

	public void setNombre(String nombre){
		this.nombre=nombre;
	}

	public void setEmail(String email){
		this.email=email;
	}

	public void setEdad(String edad){
		this.edad=edad;
	}

	/*
	 *==========================
	 *	  Getters
	 *==========================
	 *
	 * */

	public String getId(){
		return this.id;
	}

	public String getNombre(){
		return this.nombre;
	}

	public String getEmail(){
		return this.email;
	}

	public String getEdad(){
		return this.edad;
	}


}
