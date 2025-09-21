package com.mohammadkamal.stockwatcher.controller;

import com.mohammadkamal.stockwatcher.exception.ResourceNotFoundException;
import com.mohammadkamal.stockwatcher.model.Stock;
import com.mohammadkamal.stockwatcher.service.StockService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stock")
public class StockController {

    private final StockService stockService;

    public StockController(StockService stockService){
        this.stockService  = stockService;
    }

    @PostMapping
    public ResponseEntity<Stock> addStock(@RequestBody @Valid Stock stock){

        stockService.addStock(stock);
        return ResponseEntity.status(HttpStatus.CREATED).body(stock);
    }

    @GetMapping("/{symbol}")
    public ResponseEntity<Stock> getStockBySymbol(@PathVariable String symbol){

        Stock stock = stockService.getStockBySymbol(symbol);
        return ResponseEntity.ok(stock);
    }

    @GetMapping
    public ResponseEntity<List<Stock>> getAllStock(){

        return ResponseEntity.ok(stockService.getAllStock());
    }

}
