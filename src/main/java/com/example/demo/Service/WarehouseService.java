package com.example.demo.Service;

import com.example.demo.DTO.ProductSummaryDTO;
import com.example.demo.DTO.StockDTO;
import com.example.demo.DTO.StockMovementDTO;
import com.example.demo.DTO.WarehouseDTO;
import com.example.demo.Entity.Stock;
import com.example.demo.Entity.StockMovement;
import com.example.demo.Entity.Warehouse;
import com.example.demo.Repository.StockMovementRepository;
import com.example.demo.Repository.StockRepository;
import com.example.demo.Repository.WarehouseRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class WarehouseService {

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Autowired
    private StockRepository stockRepository;

    @Autowired
    private StockMovementRepository stockMovementRepository;

    public List<WarehouseDTO> getAllWarehousesWithDetails() {
        List<Warehouse> warehouses = warehouseRepository.findAll();

        return warehouses.stream().map(warehouse -> {
            WarehouseDTO dto = new WarehouseDTO();
            dto.setWarehouseId(warehouse.getWarehouseId());
            dto.setName(warehouse.getName());
            dto.setLocation(warehouse.getLocation());
            dto.setWorkingHours(warehouse.getWorkingHours());

            List<Stock> stocks = stockRepository.findByWarehouseWarehouseId(warehouse.getWarehouseId());
            if (!stocks.isEmpty()) {
                List<StockDTO> stockDTOs = stocks.stream().map(stock -> {
                    StockDTO stockDTO = new StockDTO();
                    stockDTO.setStockId(stock.getStockId());
                    stockDTO.setQuantity(stock.getQuantity());

                    ProductSummaryDTO productDTO = new ProductSummaryDTO();
                    productDTO.setProductId(stock.getProduct().getProductId());
                    productDTO.setName(stock.getProduct().getName());
                    productDTO.setCode(stock.getProduct().getCode());
                    productDTO.setPrice(stock.getProduct().getPrice());
                    productDTO.setStockQuantity(stock.getProduct().getStockQuantity());

                    stockDTO.setProduct(productDTO);
                    return stockDTO;
                }).collect(Collectors.toList());

                dto.setStocks(stockDTOs);
            } else {
                dto.setStocks(null);
            }

            List<StockMovement> stockMovements = stockMovementRepository.findByWarehouseWarehouseId(warehouse.getWarehouseId());

            List<StockMovementDTO> stockMovementDTOs = stockMovements.stream().map(movement -> {
                StockMovementDTO movementDTO = new StockMovementDTO();
                movementDTO.setMovementId(movement.getMovementId());
                movementDTO.setMovementType(movement.getType().name());
                movementDTO.setQuantity(movement.getQuantity());
                movementDTO.setTimestamp(movement.getDate().atStartOfDay());
                movementDTO.setWarehouseId(movement.getWarehouse().getWarehouseId());
                movementDTO.setProductId(movement.getProduct().getProductId());
                return movementDTO;
            }).collect(Collectors.toList());

            dto.setStockMovements(stockMovementDTOs);

            return dto;
        }).collect(Collectors.toList());
    }

    // ✅ إضافة الميثودات المطلوبة

    public Optional<Warehouse> getWarehouseById(Long id) {
        return warehouseRepository.findById(id);
    }

    public Warehouse createWarehouse(Warehouse warehouse) {
        return warehouseRepository.save(warehouse);
    }

    public Optional<Warehouse> updateWarehouse(Long id, Warehouse warehouseDetails) {
        return warehouseRepository.findById(id).map(warehouse -> {
            warehouse.setName(warehouseDetails.getName());
            warehouse.setWorkingHours(warehouseDetails.getWorkingHours());
            warehouse.setLocation(warehouseDetails.getLocation());
            return warehouseRepository.save(warehouse);
        });
    }

    public boolean deleteWarehouse(Long id) {
        if (warehouseRepository.existsById(id)) {
            warehouseRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
