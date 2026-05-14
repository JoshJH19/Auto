public class Coche {
    private String Modelo;
    private boolean encendido;
    private double velocidade;
    public Coche(String Modelo,boolean encendido, double velocidade) {
        this.Modelo = Modelo;
        this.velocidade = 0;
        this.encendido = false;
    }
    public String getModelo() {
        return Modelo;
    }
    public void setModelo(String Modelo) {
        this.Modelo = Modelo;
    }
    public double getVelocidade() {
        return velocidade;
    }
    public void setVelocidade(double velocidade) {
        this.velocidade = velocidade;
    }
    public boolean isEncendido() {
        return encendido;
    }
    public void setEncendido(boolean encendido) {
        this.encendido = encendido;
    }
    public void encender(){
        this.encendido = true;
        System.out.println("Coche encendido");
    }
    public void avanzar(int incrementar){
        if (this.encendido == true){
        System.out.println("Coche avanzar");
        this.velocidade+=incrementar;
        System.out.println("El coche ;" + this.Modelo + "a avanzado :"+ this.velocidade+"Km/h");
        }else {
        System.out.println("Coche apagado");
        }
    }
}

