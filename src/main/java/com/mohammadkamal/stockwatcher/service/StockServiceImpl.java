package com.mohammadkamal.stockwatcher.service;

import com.mohammadkamal.stockwatcher.exception.ResourceAlreadyExistException;
import com.mohammadkamal.stockwatcher.exception.ResourceNotFoundException;
import com.mohammadkamal.stockwatcher.model.Stock;
import com.mohammadkamal.stockwatcher.repository.StockRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StockServiceImpl implements StockService{


    private final StockRepository stockRepository;

    public StockServiceImpl(StockRepository stockRepository){
        this.stockRepository = stockRepository;
    }

    @Override
    public void addStock(Stock stock) {
        if(stockRepository.findBySymbol(stock.getSymbol()).isPresent()){
            throw new ResourceAlreadyExistException("The stock with symbol " + stock.getSymbol() + " is already exists.");
        }
        stockRepository.save(stock);
    }

    @Override
    public Stock getStockBySymbol(String symbol) {

        return stockRepository.findBySymbol(symbol)
                .orElseThrow(() -> new ResourceNotFoundException("Stock with symbol: " + symbol + " dosen`t exists"));
    }

    @Override
    public List<Stock> getAllStock() {
        return stockRepository.findAll();
    }
}
