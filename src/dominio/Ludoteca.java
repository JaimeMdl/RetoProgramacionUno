package dominio;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;
public class Ludoteca {
    private ArrayList <Videojuego> videojuegos;
    public void ludoteca(){
        this.videojuegos = new ArrayList<>();
    }
    public void agregar(Videojuego videojuegos){
        this.videojuegos.add(videojuegos);
    }
    @Override
    public String toString() {
        if (videojuegos.isEmpty()) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        for (Videojuego v : videojuegos) {
            sb.append(v.toString());
        }
        return sb.toString();
    }
    
        
       
    
    public void añadir(Videojuego videojuego){
    videojuegos.add(videojuego);
    }

    public void listar() {
    for (int i = 0; i < videojuegos.size(); i++) {
        videojuegos.get(i).mostrarFicha();
    }

   
}
 public void mostrarFicha(Videojuego videojuegos, String titulo, int puntuacion, int horasJugadas, String plataforma ) {
    System.out.println("----- FICHA DEL VIDEOJUEGO -----");
    System.out.println("Título: " + titulo);
    System.out.println("Puntuación: " + puntuacion);
    System.out.println("Horas de juego: " + horasJugadas);
    System.out.println("Plataforma: "+ plataforma);
    System.out.println("-------------------------------");
}

public Videojuego buscarPorTitulo(String titulo) {
    for (Videojuego videojuego : videojuegos) {
        if (videojuego.getTitulo().equalsIgnoreCase(titulo)) {
            return videojuego;
        }
    }
    return null;
}

public Videojuego obtenerMejorValorado() {
    if (videojuegos.isEmpty()) {
        return null;
    }

    Videojuego mejor = videojuegos.get(0);

    for (Videojuego videojuego : videojuegos) {
        if (videojuego.getPuntuacion() > mejor.getPuntuacion()) {
            mejor = videojuego;
        }
    }

    return mejor;
}



    private final String fichero = "videojuegos.dat";

    public Ludoteca() {
        videojuegos = new ArrayList<>();
        cargarDesdeFichero();
    }

   
    public void guardarEnFichero() {
        try (ObjectOutputStream salida = new ObjectOutputStream(
                new FileOutputStream(fichero))) {

            salida.writeObject(videojuegos);
            System.out.println("Ludoteca guardada correctamente.");

        } catch (IOException e) {
            System.out.println("Error al guardar la ludoteca.");
        }
    }

   
    @SuppressWarnings("unchecked")
    public void cargarDesdeFichero() {
        try (ObjectInputStream entrada = new ObjectInputStream(
                new FileInputStream(fichero))) {

            videojuegos = (ArrayList<Videojuego>) entrada.readObject();
            System.out.println("Ludoteca cargada correctamente.");

        } catch (FileNotFoundException e) {
            System.out.println("No se ha podido abrir el fichero de datos.");
            System.out.println("Se iniciará una nueva ludoteca vacía.");

        } catch (IOException e) {
            System.out.println("Error al leer el fichero de datos.");
            System.out.println("Se iniciará una nueva ludoteca vacía.");
            videojuegos = new ArrayList<>();

        } catch (ClassNotFoundException e) {
            System.out.println("No se ha podido reconocer la clase Videojuego.");
            System.out.println("Se iniciará una nueva ludoteca vacía.");
            videojuegos = new ArrayList<>();
        }
    }


}


