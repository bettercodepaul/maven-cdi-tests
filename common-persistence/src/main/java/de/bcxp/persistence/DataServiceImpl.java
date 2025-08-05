package de.bcxp.persistence;

import de.bcxp.utils.StringUtils;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * In-Memory Implementation des DataService
 */
public class DataServiceImpl implements DataService {
    
    private final Map<Long, String> dataStore = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    
    @Override
    public void save(String data) {
        if (StringUtils.isNotEmpty(data)) {
            Long id = idGenerator.getAndIncrement();
            dataStore.put(id, StringUtils.sanitize(data));
            System.out.println("Saved data with ID: " + id + ", Data: " + data);
        }
    }
    
    @Override
    public Optional<String> findById(Long id) {
        return Optional.ofNullable(dataStore.get(id));
    }
    
    @Override
    public List<String> findAll() {
        return new ArrayList<>(dataStore.values());
    }
    
    @Override
    public void deleteById(Long id) {
        dataStore.remove(id);
    }
    
    @Override
    public long count() {
        return dataStore.size();
    }
}