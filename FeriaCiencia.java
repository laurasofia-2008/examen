 class Inventor {
    private String nombre;
    private int edad;
    private int nivelCreatividad; 

    public Inventor(String nombre, int edad, int nivelCreatividad) {
        this.nombre = nombre;
        this.edad = edad;
        this.nivelCreatividad = nivelCreatividad;
    }
    public String getNombre(){
        return nombre;
    }
    public int getEdad(){
        return edad;
    }   
    public int getNivelCreatividad(){
        return nivelCreatividad;
    }
    public void ganarPuntos(int puntos){
        if (puntos > 0){
            nivelCreatividad += puntos;
            System.out.println(nombre + " ganó " + puntos + " puntos, el total es: " + nivelCreatividad);
        }
    }
    public void mostrarInfo(){
        System.out.println("Nombre: " + nombre + "  Edad: " + edad + "  Creatividad: " + nivelCreatividad);
    }
    public void presentarInvento(){
        System.out.println(nombre + " presenta un invento.");
    }
}
    class mecanico extends Inventor{
        public mecanico(String nombre, int edad, int nivelCreatividad){
            super(nombre, edad, nivelCreatividad);
        }
        @Override
        public void presentarInvento(){
            System.out.println(getNombre() + " (Inventor Mecanico) muestra una nueva maquina.");
        }
    }
class programador extends Inventor{
    public programador (String nombre, int edad, int nivelCreatividad){
        super(nombre, edad, nivelCreatividad);
    }
    @Override
    public void presentarInvento(){
        System.out.println(getNombre() + " (Inventor Programador) presenta una app con IA.");
    }
}
class cientifico extends Inventor{
    public cientifico (String nombre, int edad, int nivelCreatividad){
        super(nombre, edad, nivelCreatividad);
    }
    @Override
    public void presentarInvento(){
        System.out.println(getNombre() + " (Inventor Cientifico) revela un gran descubrimiento.");
    }
}
public class FeriaCiencia{
    public static void main (String[] args){
        Inventor inv1 = new mecanico("juan", 25, 50);
        Inventor inv2 = new programador("maik", 30, 50);
        Inventor inv3 = new cientifico("Sofía", 28, 50);

        Inventor[] inventores = {inv1, inv2, inv3};

        inv1.ganarPuntos(15);
        inv2.ganarPuntos(10);
        inv3.ganarPuntos(20);

        System.out.println("Presentación ante el jurado");
        for (Inventor i : inventores) {
            i.mostrarInfo();
            i.presentarInvento();
            System.out.println("");
        
        }
    }
}