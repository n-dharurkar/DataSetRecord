package com.example.Assesmen.Service;

import com.example.Assesmen.Entity.DatasetRecord;
import com.example.Assesmen.Repository.DatasetRecordRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


public class DatasetServiceTest {
    @Mock
    private DatasetRecordRepository repository;

    @InjectMocks
    private DatasetService service;

    private ObjectMapper objectMapper;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        objectMapper = new ObjectMapper();
        service = new DatasetService(repository, objectMapper);
    }

    // ✅ Test Insert Record
    @Test
    void shouldInsertRecordSuccessfully() throws Exception {

        Map<String, Object> record = Map.of(
                "id", 1,
                "name", "John",
                "age", 30
        );

        DatasetRecord savedEntity = DatasetRecord.builder()
                .id(1L)
                .datasetName("employee")
                .recordData(objectMapper.writeValueAsString(record))
                .build();

        when(repository.save(any())).thenReturn(savedEntity);

        Map<String, Object> response =
                service.insertRecord("employee", record);

        assertEquals("Record added successfully",
                response.get("message"));

        verify(repository, times(1)).save(any());
    }

    // ✅ Test Group By
    @Test
    void shouldGroupByDepartment() throws Exception {

        Map<String, Object> r1 = Map.of(
                "name", "John",
                "department", "IT"
        );

        Map<String, Object> r2 = Map.of(
                "name", "Jane",
                "department", "IT"
        );

        DatasetRecord d1 = DatasetRecord.builder()
                .datasetName("employee")
                .recordData(objectMapper.writeValueAsString(r1))
                .build();

        DatasetRecord d2 = DatasetRecord.builder()
                .datasetName("employee")
                .recordData(objectMapper.writeValueAsString(r2))
                .build();

        when(repository.findByDatasetName("employee"))
                .thenReturn(List.of(d1, d2));

        Object result = service.queryDataset(
                "employee", "department", null);

        assertTrue(result instanceof Map);
    }

    // ✅ Test Sort By
    @Test
    void shouldSortByAge() throws Exception {

        Map<String, Object> r1 = Map.of(
                "name", "John",
                "age", 30
        );

        Map<String, Object> r2 = Map.of(
                "name", "Jane",
                "age", 25
        );

        DatasetRecord d1 = DatasetRecord.builder()
                .datasetName("employee")
                .recordData(objectMapper.writeValueAsString(r1))
                .build();

        DatasetRecord d2 = DatasetRecord.builder()
                .datasetName("employee")
                .recordData(objectMapper.writeValueAsString(r2))
                .build();

        when(repository.findByDatasetName("employee"))
                .thenReturn(List.of(d1, d2));

        Object result =
                service.queryDataset("employee", null, "age");

        assertTrue(result instanceof List);

        List<?> list = (List<?>) result;
        assertEquals(2, list.size());
    }

    // ✅ Negative Test
    @Test
    void shouldThrowExceptionIfBothGroupAndSortProvided() {

        RuntimeException exception =
                assertThrows(RuntimeException.class, () ->
                        service.queryDataset(
                                "employee",
                                "department",
                                "age")
                );

        assertEquals("Cannot use groupBy and sortBy together",
                exception.getMessage());
    }
}
