package com.hiberus.banking.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentOrderJpaRepository extends JpaRepository<PaymentOrderEntity, String> {
}