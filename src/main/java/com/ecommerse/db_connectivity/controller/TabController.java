package com.ecommerse.db_connectivity.controller;

import com.ecommerse.db_connectivity.entity.Tab;
import com.ecommerse.db_connectivity.service.TabService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/admin/tab")
public class TabController {
    private final TabService tabService;
    public TabController(TabService tabService){
        this.tabService = tabService;
    }
    @GetMapping
    public ResponseEntity<?> getAllTabs() {
        return ResponseEntity.ok(tabService.getAllTabs());
    }
    @PostMapping
    public ResponseEntity<?> createTab(@RequestBody Tab tab){
        return ResponseEntity.ok(tabService.createTab(tab));
    }
}
