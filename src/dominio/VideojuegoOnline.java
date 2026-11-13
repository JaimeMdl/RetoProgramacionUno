package dominio;

public class VideojuegoOnline extends Videojuego{
    private int numeroJugadoresOnline;
public VideojuegoOnline(String titulo, String plataforma,int puntuacion, int horasJugadas, int numeroFacciones) {
        super(titulo, plataforma, puntuacion, horasJugadas); 
        this.numeroJugadoresOnline = numeroJugadoresOnline;
    }


    public int getNumeroJugadoresOnline() {
        return numeroJugadoresOnline;
}
}
