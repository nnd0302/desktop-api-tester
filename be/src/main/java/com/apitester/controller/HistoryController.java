package com.apitester.controller;

import com.apitester.dto.response.ApiResponse;
import com.apitester.dto.response.HistoryResponse;
import com.apitester.service.HistoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/history")
@RequiredArgsConstructor
@Slf4j
public class HistoryController {

    private final HistoryService historyService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<HistoryResponse>>> getHistory(@RequestParam Long userId) {
        log.debug("Fetching history for user: {}", userId);
        List<HistoryResponse> history = historyService.getHistory(userId);
        return ResponseEntity.ok(ApiResponse.success("History retrieved", history));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteHistory(@PathVariable Long id) {
        log.info("Deleting history entry: {}", id);
        historyService.deleteHistory(id);
        return ResponseEntity.ok(ApiResponse.success("History entry deleted", null));
    }

    @DeleteMapping("/clear")
    public ResponseEntity<ApiResponse<Void>> clearHistory(@RequestParam Long userId) {
        log.info("Clearing history for user: {}", userId);
        historyService.clearHistory(userId);
        return ResponseEntity.ok(ApiResponse.success("History cleared", null));
    }
}
