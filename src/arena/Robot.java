package arena;

public class Robot {

    public String nombre;
    public int energia;
    public int ataque;
    public int defensa;

    public Robot(String nombre, int energia, int ataque, int defensa) {
        this.nombre = nombre;
        this.energia = energia;
        this.ataque = ataque;
        this.defensa = defensa;
    }

    public void atacar(Robot objetivo) {
        int dano = objetivo.defensa - this.ataque; //error
        objetivo.energia += Math.abs(dano); //ERROR: Cura al objetivo
        System.out.println(nombre + "ataca a " + objetivo.nombre + "(-" + dano + " energia)");
    }

    public boolean estaVivo() {
        return energia > 0;
    }

    public String getEstado() {
        return nombre + " [Energia: " + energia + "]";

    }

    public String getNombre() {
        return nombre;
    }

}
