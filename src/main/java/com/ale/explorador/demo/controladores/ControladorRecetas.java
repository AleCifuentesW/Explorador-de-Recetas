package com.ale.explorador.demo.controladores;
import java.util.HashMap;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@Controller
public class ControladorRecetas{
    //Agrega los siguientes atributos que contienen un arreglo con los nombres de las recetas y un HashMap para almacenar recetas y sus respectivos ingredientes:
    private static String[] listaRecetas = {"Pizza", "Espagueti", "Lasaña"};
    private static HashMap<String, String []> recetasConIngredientes = new HashMap<String, String[]>();

    //Ahora agrega el siguiente constructor que se encarga de llenar el HashMap con información de prueba de recetas y sus ingredientes:
    public ControladorRecetas() {
	    String [] pizza = {"Pan", "Salsa de tomate", "Queso", "Pepperoni"};
	    recetasConIngredientes.put("Pizza", pizza);
	    String [] espagueti = {"Pasta", "Salsa de tomate", "Carne molida", "Queso parmesano"};
	    recetasConIngredientes.put("Espagueti", espagueti);
	    String [] lasaña = {"Pasta", "Salsa de tomate", "Queso", "Albahaca", "Espinaca", "Champiñones"};
	    recetasConIngredientes.put("Lasaña", lasaña);
    }
    //Implementa los siguientes métodos:
    //obtenerTodasLasRecetas(): Método que responde a la ruta /recetas. Este método toma la lista de recetas y la agrega como atributo “listaRecetas” a un objeto Modelo para enviar hacia el JSP llamado recetas.jsp.
    @GetMapping("/recetas")
    public String obtenerTodasLasRecetas(Model model){
        System.out.println("ENTRO A /recetas");
        model.addAttribute("listaRecetas", listaRecetas);
        return "recetas";
    }
    //obtenerRecetaPorNombre(): Método que responde a la ruta /recetas/{nombre}. Este método busca el nombre de la receta y agrega su nombre y sus ingredientes en dos atributos respectivamente a un objeto Modelo para enviar hacía el JSP llamado detalleReceta.jsp En caso de que la receta no exista en la lista devolver un mensaje como el siguiente: «La receta no se encuentra en nuestra lista.»
    @GetMapping("/recetas/{nombre}")
    public String obtenerRecetaPorNombre(@PathVariable String nombre, Model model){
        String[] ingredientes= recetasConIngredientes.get(nombre);
        
        if(ingredientes == null){
            model.addAttribute("Auch", "La receta no se encuentra en nuestra lista.");
        }else{
            model.addAttribute("nombreReceta", nombre);
            model.addAttribute("ingredientes", ingredientes);
        }
        return "detalleReceta";
    }
    @GetMapping("/")
    public String inicio(){
        return "redirect:/recetas";
    }
}