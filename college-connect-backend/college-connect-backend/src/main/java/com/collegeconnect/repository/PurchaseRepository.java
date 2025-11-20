package com.collegeconnect.repository;

import com.collegeconnect.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PurchaseRepository extends JpaRepository<Purchase, Long> {
    List<Purchase> findByUserIdOrderByPurchasedAtDesc(Long userId);
    List<Purchase> findByStatusOrderByPurchasedAtDesc(PurchaseStatus status);
    List<Purchase> findByUserIdAndStatusIn(Long userId, List<PurchaseStatus> statuses);
}