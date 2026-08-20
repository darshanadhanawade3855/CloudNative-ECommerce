package com.example.demo.service;

import com.example.demo.entity.Address;
import com.example.demo.exception.AddressNotFoundException;
import com.example.demo.repository.AddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressServiceImpl implements AddressService {

    @Autowired
    private AddressRepository addressRepository;

    // Add Address
    @Override
    public Address addAddress(Address address) {
        return addressRepository.save(address);
    }

    // Get All Addresses
    @Override
    public List<Address> getAllAddresses() {
        return addressRepository.findAll();
    }

    // Get Address By ID
    @Override
    public Address getAddressById(Long id) {

        return addressRepository.findById(id)
                .orElseThrow(() ->
                        new AddressNotFoundException("Address not found with ID: " + id));
    }

    // Get Addresses By User ID
    @Override
    public List<Address> getAddressesByUserId(Long userId) {
        return addressRepository.findByUserId(userId);
    }

    // Update Address
    @Override
    public Address updateAddress(Long id, Address address) {

        Address existingAddress = addressRepository.findById(id)
                .orElseThrow(() ->
                        new AddressNotFoundException("Address not found with ID: " + id));

        existingAddress.setFullName(address.getFullName());
        existingAddress.setMobileNumber(address.getMobileNumber());
        existingAddress.setAddressLine1(address.getAddressLine1());
        existingAddress.setAddressLine2(address.getAddressLine2());
        existingAddress.setCity(address.getCity());
        existingAddress.setState(address.getState());
        existingAddress.setCountry(address.getCountry());
        existingAddress.setPostalCode(address.getPostalCode());
        existingAddress.setAddressType(address.getAddressType());

        return addressRepository.save(existingAddress);
    }

    // Delete Address
    @Override
    public void deleteAddress(Long id) {

        Address address = addressRepository.findById(id)
                .orElseThrow(() ->
                        new AddressNotFoundException("Address not found with ID: " + id));

        addressRepository.delete(address);
    }
}