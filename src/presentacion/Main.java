package presentacion;
import dominio.Ludoteca;
import dominio.Videojuego;
import dominio.VideojuegoDeportivo;
import dominio.VideojuegoEstrategia;
import dominio.VideojuegoOnline;
import dominio.VideojuegoRol;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
       /*  ArrayList <Videojuego> videojuegos = new ArrayList();

        videojuegos.add(new Videojuego("FIFA","PC",67,3));
        videojuegos.add(new Videojuego("Halo","PC",4,189));
        videojuegos.add(new Videojuego("Mario","Nintendo",95,200));
        videojuegos.add(new Videojuego("Call of Duty","Ps4",20,5));
        videojuegos.add(new Videojuego("Vice City","PC",99,1));
        
for (Videojuego juego : videojuegos) {
    System.out.println(juego);
}


System.out.println("Número de videojuegos: " + videojuegos.size());
    }*/
    /*Ludoteca miLudoteca = new Ludoteca();
    Videojuego videojuegos = new Videojuego("FIFA","PC",67,3);
    miLudoteca.agregar(videojuegos);
    Videojuego videojuegos2 = new Videojuego("Halo","PC",4,189);
    miLudoteca.agregar(videojuegos2);
    Videojuego videojuegos3 = new Videojuego("Mario","Nintendo",95,200);
    miLudoteca.agregar(videojuegos3);
    miLudoteca.buscarPorTitulo("Zelda");
    miLudoteca.buscarPorTitulo("FIFA");
    

    VideojuegoDeportivo vdd = new VideojuegoDeportivo("NBA", "PS4", 3, 5, "Baloncesto");
    VideojuegoEstrategia vee = new VideojuegoEstrategia("Risk", "Móvil", 99, 784, 3);
    VideojuegoOnline voo = new VideojuegoOnline("Fortnite", "Nintendo", 67, 1000, 100);
    VideojuegoRol vrr = new VideojuegoRol("Pokémon", "Nintendo", 50, 365, 5);
*/

/* 
    Ludoteca ludoteca = new Ludoteca();

    Videojuego v1 = new Videojuego("Minecraft","Xbox", 6, 89 );
    Videojuego v2 = new Videojuego("FIFA", "PC", 90, 7);
    Videojuego v3 = new Videojuego("GTA V","PC", 67, 8);

    ludoteca.añadirElemento(v1);
    ludoteca.añadirElemento(v2);
    ludoteca.añadirElemento(v3);

   
    ludoteca.listar();

    
    Videojuego buscado = ludoteca.buscarPorTitulo("Minecraft");

    if (buscado != null) {
        buscado.mostrarFicha();
    } else {
        System.out.println("Videojuego no encontrado");
    }

    
    Videojuego mejor = ludoteca.obtenerMejorValorado();

    if (mejor != null) {
        System.out.println("El videojuego mejor valorado es:");
        mejor.mostrarFicha();
    } else {
        System.out.println("No hay videojuegos en la ludoteca");
    }
} */
Ludoteca ludoteca = new Ludoteca();

   
    ludoteca.listar();

    
    ludoteca.guardarEnFichero();
    }
}
