package de.bcxp.business;

import java.util.List;

/**
 * Interface für Business-Logik
 */
public interface BusinessService {
    
    void processData(String input);
    
    List<String> getAllProcessedData();
    
    String generateReport();
    
    void cleanup();
}
