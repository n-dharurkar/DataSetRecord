package com.example.Assesmen.Service;

import com.example.Assesmen.Entity.DatasetRecord;
import com.example.Assesmen.Repository.DatasetRecordRepository;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DatasetService {

    private final DatasetRecordRepository repository;
    private final ObjectMapper objectMapper;

    public DatasetService(DatasetRecordRepository repository,
                          ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    // Insert Record
    public Map<String, Object> insertRecord(
            String datasetName,
            Map<String, Object> record) throws Exception {

        DatasetRecord entity = DatasetRecord.builder()
                .datasetName(datasetName)
                .recordData(objectMapper.writeValueAsString(record))
                .build();

        DatasetRecord savedEntity = repository.save(entity);

        return Map.of(
                "message", "Record added successfully",
                "dataset", datasetName,
                "recordId", savedEntity.getId()
        );
    }

    // Query Dataset
    public Object queryDataset(String datasetName,
                               String groupBy,
                               String sortBy) throws Exception {

        if (groupBy != null && sortBy != null) {
            throw new RuntimeException(
                    "Cannot use groupBy and sortBy together");
        }

        List<DatasetRecord> records =
                repository.findByDatasetName(datasetName);

        List<Map<String, Object>> parsedRecords =
                new ArrayList<>();

        for (DatasetRecord record : records) {
            parsedRecords.add(
                    objectMapper.readValue(
                            record.getRecordData(),
                            new TypeReference<>() {}
                    )
            );
        }

        // GROUP BY
        if (groupBy != null) {
            return Map.of(
                    "groupedRecords",
                    parsedRecords.stream()
                            .collect(Collectors.groupingBy(
                                    r -> String.valueOf(
                                            r.get(groupBy))
                            ))
            );
        }

        // SORT BY
        if (sortBy != null) {
            return parsedRecords.stream()
                    .sorted((a, b) -> {
                        Object val1 = a.get(sortBy);
                        Object val2 = b.get(sortBy);

                        if (val1 instanceof Comparable
                                && val2 instanceof Comparable) {
                            return ((Comparable) val1)
                                    .compareTo(val2);
                        }
                        return 0;
                    })
                    .toList();
        }

        return parsedRecords;
    }
}
