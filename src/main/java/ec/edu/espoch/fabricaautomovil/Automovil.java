
package ec.edu.espoch.fabricaautomovil;

/**
 *
 * @author tatia
 */
public class Automovil {
    private String marca;
    private int modelo;
    private double motor;
    private TipoDeCombustible tipoDeCombustible;
    private TipoDeAutomovil tipoDeAutomovil;
    private int numeroPuertas;
    private int cantidadAsientos;
    private double velocidadMax;
    private Color color;
    private double velocidadActual;

//constructor
public Automovil(String marca, int modelo, double motor, TipoDeCombustible tipoDeCombustible, TipoDeAutomovil tipoAutmovil, int numeroPuertas, int cantidadAsientos, double velocidadMax, Color color, double velocidadActual) {
    this.marca = marca;
    this.modelo = modelo;
    this.motor = motor;
    this.tipoDeCombustible = tipoDeCombustible;
    this.tipoDeAutomovil = tipoAutmovil;
    this.numeroPuertas = numeroPuertas;
    this.cantidadAsientos = cantidadAsientos;
    this.velocidadMax = velocidadMax;
    this.color = color;
    this.velocidadActual = velocidadActual;
}

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getModelo() {
        return modelo;
    }

    public void setModelo(int modelo) {
        this.modelo = modelo;
    }

    public double getMotor() {
        return motor;
    }

    public void setMotor(double motor) {
        this.motor = motor;
    }

    public TipoDeCombustible getTipoDeCombustible() {
        return tipoDeCombustible;
    }

    public void setTipoDeCombustible(TipoDeCombustible tipoDeCombustible) {
        this.tipoDeCombustible = tipoDeCombustible;
    }

    public TipoDeAutomovil getTipoAutmovil() {
        return tipoDeAutomovil;
    }

    public void setTipoAutmovil(TipoDeAutomovil tipoAutmovil) {
        this.tipoDeAutomovil = tipoAutmovil;
    }

    public int getNumeroPuertas() {
        return numeroPuertas;
    }

    public void setNumeroPuertas(int numeroPuertas) {
        this.numeroPuertas = numeroPuertas;
    }

    public int getCantidadAsientos() {
        return cantidadAsientos;
    }

    public void setCantidadAsientos(int cantidadAsientos) {
        this.cantidadAsientos = cantidadAsientos;
    }

    public double getVelocidadMax() {
        return velocidadMax;
    }

    public void setVelocidadMax(double velocidadMax) {
        this.velocidadMax = velocidadMax;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public double getVelocidadActual() {
        return velocidadActual;
    }

    public void setVelocidadActual(double velocidadActual) {
        this.velocidadActual = velocidadActual;
    }
    //No se debe acelerar mas alla de la velocidad maxima permitida
    public void acelerar(double aumentarVelo){
        if(aumentarVelo<0){
        System.out.println("El aumnto de velocidad debe ser positivo");
        return;
        }
        if(velocidadActual==velocidadMax){
            System.out.println("El automovil ya esta en su velocidad maxima no se puede acelerar mas");
            return;
        }
        if(velocidadActual+aumentarVelo>velocidadMax){
            velocidadActual=velocidadMax;
            System.out.println("No se puede superar la velocidad maxima");
        }else {
            velocidadActual=velocidadActual+aumentarVelo;
        }
    }
    //No es posible desacelerar una velocidad negativa
    public void desacelerar(double disminuirVelo){
        if(disminuirVelo<0){
            System.out.println("La disminucion debe ser positiva");
            return;
        }
        if(velocidadActual-disminuirVelo>=0){
            velocidadActual=velocidadActual-disminuirVelo;
        }else{
            velocidadActual=0;
            System.out.println("No se puede tener una velocidad negativa, la velocidad actual se restablecio a 0");
        }
    }    
    //Colocar la velocidad en 0
    public void frenar() {
        velocidadActual=0;
    }
    //Cociente entr la distancia y velocidad actual
    public double calcuTiempoLlegada(double distancia){
        if(distancia<0){
            System.out.println("La distanciaa no puede ser negativa");
            return 0;
        }
            if(velocidadActual<=0){
            System.out.println("No se puede calcular el tiempo porque la velocidad actual es cero");
            return 0;
        }
        return distancia/velocidadActual;
    }
    public void mostrarAtributos() {
        System.out.println("Marca: "+marca);
        System.out.println("Modelo: "+modelo);
        System.out.println("Motor: "+motor);
        System.out.println("Tipo de combustible: "+tipoDeCombustible);
        System.out.println("Tipo de automovil: "+tipoDeAutomovil);
        System.out.println("Numero de puertas: "+numeroPuertas);
        System.out.println("Cantidad de asientos:  "+cantidadAsientos);
        System.out.println("Velocidad maxima: "+velocidadMax);
        System.out.println("Color: "+color);
        System.out.println("Velocidad actual: "+velocidadActual);
        System.out.println();
    }
}
