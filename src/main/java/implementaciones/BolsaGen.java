package implementaciones;

import java.util.ArrayList;
import java.util.List;

//CREACION DE LAS CLASES GENERICAS
public class BolsaGen<T> {
    private final List<T> elementos;
    
    public BolsaGen(){
        this.elementos = new ArrayList<>();
    }
    
    public void agregar(T item){
        elementos.add(item);
    }
    
    public T remover(int index){
        if (index < 0 || index >= elementos.size()){
            throw new IndexOutOfBoundsException("Invalido" +index);
        }
        return elementos.remove(index);
    }
    
    public List<T> mostrarElementos(){
        return new ArrayList<>(elementos);
    }
    
}
