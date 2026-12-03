package com.companny.pinponalv.shoptech.repository;

import com.companny.pinponalv.shoptech.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IAddressRepository extends JpaRepository<Address, Long> {
    Optional<Address> findByUserEmail(String email);
    boolean existsByUserEmail(String email);
}
