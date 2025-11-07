
package ec.edu.espoch.fabricaautomovil;

/**
 *
 * @author tatia
 */
public class FabricaAutomovil {

    public static void main(String[] args) {
        //Auto uno del ejercicio
        System.out.println("AUTO UNO");
        Automovil autoUno = new Automovil("HONDA", 1999,4, TipoDeCombustible.BIOETAMOL, TipoDeAutomovil.COMPACTO,4, 5, 120, Color.ROJO, 0);
        autoUno.mostrarAtributos();
        
        autoUno.setVelocidadActual(100);
        System.out.println("Velocidad actual: "+autoUno.getVelocidadActual());
        
        autoUno.acelerar(20);
        System.out.println("Acelerar 20km/h: "+autoUno.getVelocidadActual());
        
        autoUno.desacelerar(50);
        System.out.println("Desacelerar 50km/h: "+autoUno.getVelocidadActual());
        
        autoUno.frenar();
        System.out.println("Frenar: "+autoUno.getVelocidadActual());
        
        //Auto dos para verificar si los condicionales funcionan bien
        System.out.println();
        System.out.println("AUTO DOS");
        Automovil autoDos = new Automovil("KIA", 2024,4, TipoDeCombustible.GASOLINA, TipoDeAutomovil.FAMILIAR,4, 5, 180, Color.BLANCO, 0);
        autoDos.mostrarAtributos();
        
        autoDos.setVelocidadActual(150);
        System.out.println("Velocidad actual: "+autoDos.getVelocidadActual());
        
        autoDos.acelerar(-20);
        System.out.println("Velocidad con aceleracion: "+autoDos.getVelocidadActual());
        
        autoDos.desacelerar(-50);
        System.out.println("Velocidad con desaceleracion: "+autoDos.getVelocidadActual());
        
        autoDos.frenar();
        System.out.println("Frenar: "+autoDos.getVelocidadActual());
        
        //Auto tres para verificar si los condicionales funcionan bien
        System.out.println();
        System.out.println("AUTO TRES");
        Automovil autoTres = new Automovil("TOYOTA", 2020,4, TipoDeCombustible.DIESEL, TipoDeAutomovil.FAMILIAR,6, 5, 180, Color.AZUL, 0);
        autoTres.mostrarAtributos();
        
        autoTres.setVelocidadActual(180);
        System.out.println("Velocidad actual: "+autoTres.getVelocidadActual());
        
        autoTres.acelerar(20);
        System.out.println("Velocidad con aceleracion:"+autoTres.getVelocidadActual());
        
        autoTres.desacelerar(3);
        System.out.println("Velocidad con desaceleracion: "+autoTres.getVelocidadActual());
        
        autoTres.frenar();
        System.out.println("Frenar: "+autoTres.getVelocidadActual());
        
        //Auto cuatro todo con el tiempo de llegada
        System.out.println();
        System.out.println("AUTO CUATRO");
        Automovil autoCuatro = new Automovil("CHEVROLET", 2019,4, TipoDeCombustible.GASNATURAL, TipoDeAutomovil.EJECUTIVO,4, 5, 200, Color.NEGRO, 0);
        autoCuatro.mostrarAtributos();
        
        autoCuatro.setVelocidadActual(140);
        System.out.println("Velocidad actual: "+autoCuatro.getVelocidadActual());
        
        autoCuatro.acelerar(30);
        System.out.println("Velocidad con aceleracion:"+autoCuatro.getVelocidadActual());
        
        autoCuatro.desacelerar(15);
        System.out.println("Velocidad con desaceleracion: "+autoCuatro.getVelocidadActual());
        
        double tiempo=autoCuatro.calcuTiempoLlegada(175);
        System.out.println("Tiempo de llegada en horas: "+tiempo);
        
        autoCuatro.frenar();
        System.out.println("Frenar: "+autoCuatro.getVelocidadActual());   
        
    }
}
