public class GestionPuntajes {
    private int[] puntajes;
    private int partidasJugadas;
    private int maxPartidas=10;

    public GestionPuntajes(){
        puntajes = new int[maxPartidas];
        partidasJugadas=0;
    }

    public boolean registrarPuntaje(int puntaje){
        if(partidasJugadas >= maxPartidas){
            return false;
        }
        else{
        puntajes[partidasJugadas]=puntaje;
        partidasJugadas++;
        return true;
        }
    }

    public int obtenerPuntaje(int numeroPartida){
        int posicion=numeroPartida-1;
        return puntajes[posicion];
    }

    public boolean modificarPuntaje(int numeroPartida, int nuevoPuntaje){
        int posicion=numeroPartida-1;
        if(posicion<0 || posicion>=partidasJugadas){
            return false;
        }
        else{
        puntajes[posicion]=nuevoPuntaje;
        return true; 
        }
    }

    public double calcularPromedio(){
        if(partidasJugadas==0){
            return 0;
        }
        else{
        int suma=0;
        for(int i=0; i<partidasJugadas; i++){
            suma+=puntajes[i];
        }
        return suma/partidasJugadas;
        }
    }

    public int obtenerPuntajeMasAlto(){
    int mayor=puntajes[0];
    for(int i=0; i<partidasJugadas; i++){
        if(mayor<puntajes[i]){
            mayor=puntajes[i];
        }
    }
    return mayor;
    }

    public int obtenerPuntajeMasBajo(){
        int menor=puntajes[0];
        for(int i=0; i<partidasJugadas; i++){
            if(menor>puntajes[i]){
                menor=puntajes[i];
            }
    }
    return menor; 
    }

    public int obtenerPartidasDisponibles(){
        return maxPartidas-partidasJugadas;
    }

    public int getPartidasJugadas(){
        return partidasJugadas;
    }
}
