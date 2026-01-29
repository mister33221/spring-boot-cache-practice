package com.example.cachelab.support.repo;

import com.example.cachelab.model.DataItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DataItemRepository extends JpaRepository<DataItem, Long> {
}
