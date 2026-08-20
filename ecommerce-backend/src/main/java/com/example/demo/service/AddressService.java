package com.example.demo.service;

import com.example.demo.entity.Address;

import java.util.List;

public interface AddressService {

    // Add Address
    Address addAddress(Address address);

    // Get All Addresses
    List<Address> getAllAddresses();

    // Get Address By Id
    Address getAddressById(Long id);

    // Get Addresses By User
    List<Address> getAddressesByUserId(Long userId);

    // Update Address
    Address updateAddress(Long id, Address address);

    // Delete Address
    void deleteAddress(Long id);
}