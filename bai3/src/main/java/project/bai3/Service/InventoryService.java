package project.bai3.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import project.bai3.Repository.ProductRepository;
import project.bai3.Repository.WarehouseKeeperRepository;
import project.bai3.enity.Product;

@Service
@RequiredArgsConstructor
@Transactional
public class InventoryService {

    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository keeperRepository;

    public void exportProduct(String sku,
                              Long quantity,
                              Long keeperId) {

        keeperRepository.findById(keeperId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Không tìm thấy nhân viên kho"));

        Product product = productRepository.findBySku(sku)
                .orElseThrow(() ->
                        new IllegalArgumentException("Không tìm thấy SKU"));

        if (product.getQuantity() < quantity) {
            throw new IllegalArgumentException(
                    "Số lượng xuất hàng vượt quá tồn kho hiện tại!");
        }

        productRepository.exportProduct(sku, quantity);
    }
}
