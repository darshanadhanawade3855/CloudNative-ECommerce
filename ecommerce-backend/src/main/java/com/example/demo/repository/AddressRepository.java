package com.example.demo.repository;

import com.example.demo.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {

    // Get all addresses of a user
    List<Address> findByUserId(Long userId);

    // Get addresses by city
    List<Address> findByCity(String city);

    // Get addresses by state
    List<Address> findByState(String state);

    // Get addresses by country
    List<Address> findByCountry(String country);

    // Get addresses by address type (HOME / OFFICE)
    List<Address> findByAddressType(String addressType);

}