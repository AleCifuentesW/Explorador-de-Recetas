Tarea Java/Spring

Explorador de Recetas (Core)
Objetivos

Comprender y aplicar el concepto de rutas con Modelos.
Comprender y aplicar el concepto de JSP y JSTL.
Comprender y aplicar contenido estático CSS a las vistas de JSP.
Practicar la creación de controladores en la aplicación de Spring Boot.

Desarrollar una aplicación Spring Boot que muestre una lista de recetas y permita visualizar detalles específicos de cada receta seleccionada. Todos los datos se presentarán en vistas simples, utilizando solo solicitudes GET para todas las operaciones.
Requerimientos

Crea un nuevo proyecto llamado explorador_de_recetas.
Asigna el paquete base com.tunombre para que ahí se cree el archivo principal de la aplicación.
Agrega un paquete para tus controladores: com.tunombre.controladores.
Dentro de ese nuevo paquete agrega una clase llamada ControladorRecetas.java
Agrega los siguientes atributos que contienen un arreglo con los nombres de las recetas y un HashMap para almacenar recetas y sus respectivos ingredientes:
private static String[] listaRecetas = {"Pizza", "Espagueti", "Lasaña"};
private static HashMap<String, String []> recetasConIngredientes = new HashMap<String, String[]>();
Ahora agrega el siguiente constructor que se encarga de llenar el HashMap con información de prueba de recetas y sus ingredientes:
public ControladorRecetas() {
	String [] pizza = {"Pan", "Salsa de tomate", "Queso", "Pepperoni"};
	recetasConIngredientes.put("Pizza", pizza);
	String [] espagueti = {"Pasta", "Salsa de tomate", "Carne molida", "Queso parmesano"};
	recetasConIngredientes.put("Espagueti", espagueti);
	String [] lasaña = {"Pasta", "Salsa de tomate", "Queso", "Albahaca", "Espinaca", "Champiñones"};
	recetasConIngredientes.put("Lasaña", lasaña);
}
Implementa los siguientes métodos:
obtenerTodasLasRecetas(): Método que responde a la ruta /recetas. Este método toma la lista de recetas y la agrega como atributo “listaRecetas” a un objeto Modelo para enviar hacia el JSP llamado recetas.jsp.
obtenerRecetaPorNombre(): Método que responde a la ruta /recetas/{nombre}. Este método busca el nombre de la receta y agrega su nombre y sus ingredientes en dos atributos respectivamente a un objeto Modelo para enviar hacía el JSP llamado detalleReceta.jsp En caso de que la receta no exista en la lista devolver un mensaje como el siguiente: «La receta no se encuentra en nuestra lista.»
Ahora crea dos JSP. 
Uno para listar todas las recetas recetas.jsp. 
El segundo para listar el detalle de la receta detalleReceta.jsp. Si la receta no se encontró utilizar una condición con <c:if> o <c:choose> para mostrar el mensaje de «La receta no se encuentra en nuestra lista.»
Agrega un diseño básico a tus JSP al enlazar un archivo de CSS como contenido estático.
Ejecuta la aplicación utilizando Spring Boot. Asegúrate de que la aplicación se ejecuta sin errores.
Utiliza un navegador web para acceder a las rutas y verificar que cada una retorne la información esperada.
