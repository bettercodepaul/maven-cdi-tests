package de.bcxp.business;

import de.bcxp.persistence.DataService;
import de.bcxp.persistence.DataServiceFactory;

/**
 * Factory für BusinessService
 */
public class BusinessServiceFactory {
    
    private BusinessServiceFactory() {
        // Factory class
    }
    
    /**
     * Erstellt BusinessService mit Standard-DataService
     */
    public static BusinessService createDefault() {
        DataService dataService = DataServiceFactory.createDefault();
        return new BusinessServiceImpl(dataService);
    }
    
    /**
     * Erstellt BusinessService mit vorgegebenem DataService
     */
    public static BusinessService create(DataService dataService) {
        return new BusinessServiceImpl(dataService);
    }
    
    /**
     * Erstellt BusinessService für Tests mit Mock-DataService
     */
    public static BusinessService createForTest() {
        DataService dataService = DataServiceFactory.createForTest();
        return new BusinessServiceImpl(dataService);
    }
    
    /**
     * Erstellt BusinessService mit Mock-DataService
     */
    public static BusinessService createWithMock() {
        DataService dataService = DataServiceFactory.createMock();
        return new BusinessServiceImpl(dataService);
    }
}