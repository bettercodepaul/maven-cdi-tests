package de.bcxp.business;

import de.bcxp.persistence.DataService;
import de.bcxp.utils.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation der Business-Logik
 */
public class BusinessServiceImpl implements BusinessService {
    
    private final DataService dataService;
    
    public BusinessServiceImpl(DataService dataService) {
        this.dataService = dataService;
        System.out.println("BusinessServiceImpl created with DataService: " + 
                          dataService.getClass().getSimpleName());
    }
    
    @Override
    public void processData(String input) {
        if (StringUtils.isNotEmpty(input)) {
            String processedData = StringUtils.capitalize(input) + " [PROCESSED]";
            dataService.save(processedData);
            System.out.println("Processed and saved: " + processedData);
        }
    }
    
    @Override
    public List<String> getAllProcessedData() {
        return dataService.findAll();
    }
    
    @Override
    public String generateReport() {
        List<String> allData = dataService.findAll();
        long totalCount = dataService.count();
        
        String dataList = allData.stream()
                .collect(Collectors.joining(", "));
        
        return String.format("BUSINESS REPORT\n" +
                           "===============\n" +
                           "Total Records: %d\n" +
                           "Data: %s\n" +
                           "Generated at: %s",
                           totalCount, dataList, new java.util.Date());
    }
    
    @Override
    public void cleanup() {
        // In einer echten Anwendung würde hier Cleanup-Logik stehen
        System.out.println("BusinessService cleanup completed");
    }
}