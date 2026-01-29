package com.example.cachelab.service;

import com.example.cachelab.model.DataItem;
import com.example.cachelab.support.repo.DataItemRepository;
import org.springframework.stereotype.Service;

@Service
public class DataUpdateService {
    private final DataItemRepository dataItemRepository;

    public DataUpdateService(DataItemRepository dataItemRepository) {
        this.dataItemRepository = dataItemRepository;
    }

    public DataItem simulateUpdate(Long id) {
        DataItem item = dataItemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("資料項目不存在"));
        item.setVersion(item.getVersion() + 1);
        item.setPayload(item.getPayload() + "_v" + item.getVersion());
        return dataItemRepository.save(item);
    }
}
