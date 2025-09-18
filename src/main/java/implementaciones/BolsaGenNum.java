package implementaciones;

import excepciones.BolsaException;

public class BolsaGenNum<T extends Number> extends BolsaGen<T>{
    
    
    public double suma(){
        if(mostrarElementos().isEmpty()){//verificador si la bolsa esta vacia
            throw new BolsaException("Esta vacia");//si llega a estar vacia lanzara esta excepcion
        }
        double total = 0.0;//acumulador de elementos
        for(T elemento : mostrarElementos()){//Muestra la lista de elementos
            total += elemento.doubleValue();
        }
        return total;
    }
    
    public double promedio(){
        if(mostrarElementos().isEmpty()){
            throw new BolsaException("Esta vacia");
        }
        return suma()/mostrarElementos().size();
    }
    
    public int mayores(){
        if(mostrarElementos().isEmpty()){
            throw new BolsaException("Esta vacia");
        }
        double prom = promedio(); //calcula el promedio de los elementos usando el metodo
        int contador = 0;
        for (T elemento : mostrarElementos()){
            if(elemento.doubleValue() > prom){//convertidor de cada elemento a double y compara si es mayor que el promedio
                contador++;
            }
        }
        return contador;
    }
    
}
