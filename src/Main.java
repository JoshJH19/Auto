class Principal{
    public static void main(String[] args){
        Coche Micoche = new Coche("chevy",false,0);
        Micoche.avanzar(10000);
        Micoche.encender();
        Micoche.avanzar(60);
        Micoche.avanzar(70);
    }
}