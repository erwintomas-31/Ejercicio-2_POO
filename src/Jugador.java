public class Jugador {
    private String nombre;
    private String nickname;
    private int edad;

    public Jugador(String nombre, String nickname, int edad){
        this.nombre=nombre;
        this.nickname=nickname;
        this.edad=edad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getNickname(){
        return nickname;
    }

    public int getEdad(){
        return edad;
    }

    public void setNombre(String nombre){
        this.nombre=nombre; 
    }

    public void setNickname(String nickname){
        this.nickname=nickname;
    }

    public void setEdad(int edad){
        this.edad=edad;
    }
}
