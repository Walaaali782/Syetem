package com.example.demo.Service;

import com.example.demo.DTO.*;
import com.example.demo.Entity.*;
import com.example.demo.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StockService {

    @Autowired
    private StockRepository stockRepository;

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Autowired
    private ProductRepository productRepository;

    public ResponseEntity<?> saveStock(StockRequest request) {
        Optional<Warehouse> warehouse = warehouseRepository.findById(request.getWarehouseId());
        Optional<Product> product = productRepository.findById(request.getProductId());

        if (warehouse.isEmpty() || product.isEmpty()) {
            return ResponseEntity.badRequest().body("Warehouse or Product not found");
        }

        Stock stock = new Stock();
        stock.setWarehouse(warehouse.get());
        stock.setProduct(product.get());
        stock.setQuantity(request.getQuantity());

        Stock savedStock = stockRepository.save(stock);

        StockResponseDTO responseDTO = convertToStockResponseDTO(savedStock);
        return ResponseEntity.ok(responseDTO);
    }

    private StockResponseDTO convertToStockResponseDTO(Stock stock) {
        StockResponseDTO dto = new StockResponseDTO();
        dto.setStockId(stock.getStockId());
        dto.setQuantity(stock.getQuantity());

        // Set Product summary
        Product p = stock.getProduct();
        ProductSummaryDTO productDTO = new ProductSummaryDTO();
        productDTO.setProductId(p.getProductId());
        productDTO.setName(p.getName());
        productDTO.setCode(p.getCode());
        productDTO.setPrice(p.getPrice());
        productDTO.setStockQuantity(p.getStockQuantity());

        dto.setProduct(productDTO);

        // Set Warehouse summary
        Warehouse w = stock.getWarehouse();
        WarehouseSummaryDTO warehouseDTO = new WarehouseSummaryDTO();
        warehouseDTO.setWarehouseId(w.getWarehouseId());
        warehouseDTO.setName(w.getName());
        warehouseDTO.setWorkingHours(w.getWorkingHours());
        warehouseDTO.setLocation(w.getLocation());

        dto.setWarehouse(warehouseDTO);

        return dto;
    }

    public List<StockResponseDTO> getAllStocks() {
        List<Stock> stocks = stockRepository.findAll();
        return stocks.stream()
                     .map(this::convertToStockResponseDTO)
                     .toList();
    }

    public Optional<Stock> getStockById(Long id) {
        return stockRepository.findById(id);
    }

    public Stock saveStock(Stock stock) {
        return stockRepository.save(stock);
    }

    public void deleteStock(Long id) {
        stockRepository.deleteById(id);
    }
}
