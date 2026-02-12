package com.example.Assesmen.Controller;

import com.example.Assesmen.Service.DatasetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/dataset")
public class DatasetController {
    private final DatasetService service;

    public DatasetController(DatasetService service) {
        this.service = service;
    }

    @PostMapping("/{datasetName}/record")
    public ResponseEntity<?> insertRecord(
            @PathVariable String datasetName,
            @RequestBody Map<String, Object> record)
            throws Exception {

        return ResponseEntity.ok(
                service.insertRecord(datasetName, record)
        );
    }

    @GetMapping("/{datasetName}/query")
    public ResponseEntity<?> queryDataset(
            @PathVariable String datasetName,
            @RequestParam(required = false) String groupBy,
            @RequestParam(required = false) String sortBy)
            throws Exception {

        return ResponseEntity.ok(
                service.queryDataset(datasetName, groupBy, sortBy)
        );
    }
}
