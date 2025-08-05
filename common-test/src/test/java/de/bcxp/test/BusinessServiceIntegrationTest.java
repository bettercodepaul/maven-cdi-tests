package de.bcxp.test;

import de.bcxp.business.BusinessService;
import de.bcxp.persistence.DataService;
import jakarta.inject.Inject;
import org.jboss.weld.junit5.WeldJunit5Extension;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Integrationstests für BusinessService mit CDI
 * Demonstriert die Kombination von Factory Pattern und CDI
 */
@ExtendWith(WeldJunit5Extension.class)
class BusinessServiceIntegrationTest {
    
    @Inject
    private BusinessService businessService;
    
    @Inject
    private DataService dataService;
    
    @BeforeEach
    void setUp() {
        System.out.println("\n=== Test Setup ===");
        System.out.println("BusinessService injected: " + businessService.getClass().getSimpleName());
        System.out.println("DataService injected: " + dataService.getClass().getSimpleName());
        System.out.println("Initial data count: " + dataService.count());
    }
    
    @Test
    void testCDIInjection() {
        System.out.println("\n=== Testing CDI Injection ===");
        
        // Verify that CDI injection worked
        assertNotNull(businessService, "BusinessService should be injected");
        assertNotNull(dataService, "DataService should be injected");
        
        // Verify that the same DataService instance is used
        assertTrue(dataService.count() > 0, "DataService should have test data");
        
        System.out.println("✓ CDI injection successful");
    }
    
    @Test
    void testDataProcessing() {
        System.out.println("\n=== Testing Data Processing ===");
        
        long initialCount = dataService.count();
        System.out.println("Initial count: " + initialCount);
        
        // Process some data through business service
        businessService.processData("integration test data");
        businessService.processData("another test entry");
        
        long finalCount = dataService.count();
        System.out.println("Final count: " + finalCount);
        
        assertEquals(initialCount + 2, finalCount, 
                    "Should have 2 more entries after processing");
        
        System.out.println("✓ Data processing successful");
    }
    
    @Test
    void testReportGeneration() {
        System.out.println("\n=== Testing Report Generation ===");
        
        // Add some test data
        businessService.processData("report test data");
        
        String report = businessService.generateReport();
        
        assertNotNull(report, "Report should not be null");
        assertTrue(report.contains("BUSINESS REPORT"), "Report should contain header");
        assertTrue(report.contains("Total Records:"), "Report should contain record count");
        
        System.out.println("Generated Report:");
        System.out.println(report);
        System.out.println("✓ Report generation successful");
    }
    
    @Test
    void testBusinessLogicIntegration() {
        System.out.println("\n=== Testing Full Integration ===");
        
        // Test full workflow
        businessService.processData("workflow test");
        
        List<String> allData = businessService.getAllProcessedData();
        
        assertTrue(allData.size() > 0, "Should have processed data");

        allData.forEach(data -> {
            System.out.println("Processed Data: " + data);
        });

        // Verify that data was processed correctly (capitalized and marked)
        boolean hasProcessedData = allData.stream()
                .anyMatch(data -> data.contains("PROCESSED") && 
                               data.startsWith("Workflow"));
        
        assertTrue(hasProcessedData, "Should contain properly processed data");
        
        System.out.println("All processed data: " + allData);
        System.out.println("✓ Full integration successful");
    }
}
