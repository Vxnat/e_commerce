package com.example.e_commerce.repository;

import com.example.e_commerce.entity.ShippingAddress;
import com.example.e_commerce.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface ShippingAddressRepository extends JpaRepository<ShippingAddress,Long> {

    Page<ShippingAddress> findAllByUser(User user , Pageable pageable);

    Optional<ShippingAddress> findByUserAndIsDefault(User user , Boolean isDefault);

    List<ShippingAddress> findAllByUserOrderByIdDesc(User user);
}
