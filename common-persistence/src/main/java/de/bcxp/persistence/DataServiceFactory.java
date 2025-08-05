package de.bcxp.persistence;

import java.util.Optional;
import java.util.List;
import java.util.Arrays;

/**
 * Factory für DataService - ermöglicht verschiedene Implementierungen
 */
public class DataServiceFactory {
    
    private DataServiceFactory() {
        // Factory class
    }
    
    /**
     * Erstellt die Standard-Implementation des DataService
     */
    public static DataService createDefault() {
        return new DataServiceImpl();
    }
    
    /**
     * Erstellt eine Test-Implementation mit vorgefüllten Daten
     */
    public static DataService createForTest() {
        DataService service = new DataServiceImpl();
        service.save("Test Data 1");
        service.save("Test Data 2");
        service.save("Test Data 3");
        return service;
    }
    
    /**
     * Erstellt eine Mock-Implementation für Unit Tests
     */
    public static DataService createMock() {
        return new DataService() {
            @Override
            public void save(String data) {
                System.out.println("Mock: Saving " + data);
            }
            
            @Override
            public Optional<String> findById(Long id) {
                return Optional.of("Mock data for ID: " + id);
            }
            
            @Override
            public List<String> findAll() {
                return Arrays.asList("Mock Data 1", "Mock Data 2");
            }
            
            @Override
            public void deleteById(Long id) {
                System.out.println("Mock: Deleting ID " + id);
            }
            
            @Override
            public long count() {
                return 2L;
            }
        };
    }
}