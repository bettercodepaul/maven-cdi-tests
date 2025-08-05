package de.bcxp.test;

import de.bcxp.business.BusinessService;
import de.bcxp.business.BusinessServiceFactory;
import de.bcxp.persistence.DataService;
import de.bcxp.persistence.DataServiceFactory;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;

/**
 * CDI-Konfiguration für Tests
 * Diese Klasse verbindet die Factory-Pattern aus den Common-Modulen
 * mit CDI für die Test-Integration
 */
@ApplicationScoped
public class TestConfiguration {
    
    /**
     * Produziert DataService-Instanz für CDI
     * Verwendet die Factory aus dem common-persistence Modul
     */
    @Produces
    @ApplicationScoped
    public DataService createDataService() {
        System.out.println("CDI Producer: Creating DataService for tests");
        return DataServiceFactory.createForTest();
    }
    
    /**
     * Produziert BusinessService-Instanz für CDI
     * Verwendet die Factory aus dem common-business Modul
     * und injiziert automatisch den DataService
     */
    @Produces
    @ApplicationScoped
    public BusinessService createBusinessService(DataService dataService) {
        System.out.println("CDI Producer: Creating BusinessService with injected DataService");
        return BusinessServiceFactory.create(dataService);
    }
    
    /**
     * Alternative Producer für Mock-Implementierungen
     * Kann durch Qualifier oder Profile gesteuert werden
     */
    public DataService createMockDataService() {
        System.out.println("CDI Producer: Creating Mock DataService");
        return DataServiceFactory.createMock();
    }
    
    public BusinessService createMockBusinessService() {
        System.out.println("CDI Producer: Creating Mock BusinessService");
        return BusinessServiceFactory.createWithMock();
    }
}