package de.bcxp.persistence;

import java.util.List;
import java.util.Optional;

/**
 * Interface für Datenzugriff
 */
public interface DataService {
    
    void save(String data);
    
    Optional<String> findById(Long id);
    
    List<String> findAll();
    
    void deleteById(Long id);
    
    long count();
}