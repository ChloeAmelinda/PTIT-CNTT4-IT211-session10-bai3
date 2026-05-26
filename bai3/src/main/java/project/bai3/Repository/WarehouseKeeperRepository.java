package project.bai3.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import project.bai3.enity.WarehouseKeeper;

import java.util.Optional;

@Repository
public interface WarehouseKeeperRepository
        extends JpaRepository<WarehouseKeeper, Long> {

    Optional<WarehouseKeeper> findByStaffCode(String staffCode);
}
