package com.example.Assesmen.Repository;
import com.example.Assesmen.Entity.DatasetRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface DatasetRecordRepository extends JpaRepository<DatasetRecord, Long>{
    List<DatasetRecord> findByDatasetName(String datasetName);
}
