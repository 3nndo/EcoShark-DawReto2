package model;

public class AccesoBD {
	//Datos de conexión a la base de datos
	public String usuario = "root";
	public String password = "";
	
	//La conexión que usarán los controladores para hacer consultas
		public Connection conexion;
		
		//Al hacer new AccesoBD() ya queda conectado
		public AccesoBD() {
			conectar();
		}
		
		
}
