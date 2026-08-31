package hr.algebra.projekt2.interfaces;

import hr.algebra.projekt2.exceptions.NotFound;

import java.util.List;
import java.util.Optional;

public interface Repository <T>{
    public List<T> getAll();
    public T getById(int id) throws NotFound;
    public T getByName(String name) throws NotFound;
    public void deleteById(int id);
    public void add(T entity);
    default boolean isEmpty(){
        return getAll().isEmpty();
    }
    default boolean exists(int id){
        try{
            getById(id);
            return true;
        }
        catch (NotFound e){
            return false;
        }
    }
}
