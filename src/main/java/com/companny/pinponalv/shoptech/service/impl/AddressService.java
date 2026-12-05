package com.companny.pinponalv.shoptech.service.impl;

import com.companny.pinponalv.shoptech.exception.ConflictException;
import com.companny.pinponalv.shoptech.exception.ResourceNotFoundException;
import com.companny.pinponalv.shoptech.dto.AddressRequest;
import com.companny.pinponalv.shoptech.dto.AddressResponse;
import com.companny.pinponalv.shoptech.dto.AddressUpdateRequest;
import com.companny.pinponalv.shoptech.model.Address;
import com.companny.pinponalv.shoptech.model.UserSec;
import com.companny.pinponalv.shoptech.repository.IAddressRepository;
import com.companny.pinponalv.shoptech.repository.UserSecRepository;
import com.companny.pinponalv.shoptech.service.IAddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AddressService implements IAddressService {

    private final IAddressRepository addressRepository;
    private final UserSecRepository userSecRepository;


    @Transactional
    @Override
    public AddressResponse addAddress(String email,AddressRequest addressRequest) {
        if(addressRepository.existsByUserEmail(email)){
            throw new ConflictException("El usuario ya tiene una direccion");
        }
        UserSec user = userSecRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Address address = new Address();
        address.setUser(user);
        address.setStreet(addressRequest.street());
        address.setCity(addressRequest.city());
        address.setState(addressRequest.state());
        address.setZip(addressRequest.zip());
        address.setNumber(addressRequest.number());
        address.setDescription(addressRequest.description());

        try {
            Address savedAddress = addressRepository.save(address);
            return toAddressResponse(savedAddress);
        } catch (DataIntegrityViolationException e) {
            throw new ConflictException("El usuario ya tiene una direccion");
        }
    }

    @Transactional
    @Override
    public AddressResponse updateAddress(String email, AddressUpdateRequest addressUpdateRequest) {
        Address address = addressRepository.findByUserEmail(email)
                .orElseThrow( () -> new ResourceNotFoundException("Address not found!") );

        if(addressUpdateRequest.street() != null){
            address.setStreet(addressUpdateRequest.street());
        }
        if(addressUpdateRequest.city() != null){
            address.setCity(addressUpdateRequest.city());
        }
        if(addressUpdateRequest.state() != null){
            address.setState(addressUpdateRequest.state());
        }
        if(addressUpdateRequest.zip() != null){
            address.setZip(addressUpdateRequest.zip());
        }
        if(addressUpdateRequest.number() != null){
            address.setNumber(addressUpdateRequest.number());
        }
        if(addressUpdateRequest.description() != null){
            address.setDescription(addressUpdateRequest.description());
        }

        Address savedAddress = addressRepository.save(address);

        return toAddressResponse(savedAddress);
    }

    @Transactional(readOnly = true)
    @Override
    public AddressResponse getAddress(String email) {
        Address address = addressRepository.findByUserEmail(email).orElseThrow( () -> new ResourceNotFoundException("Address not found!") );
        return toAddressResponse(address);
    }

    @Transactional
    @Override
    public void deleteAddress(String email) {
        Address address = addressRepository.findByUserEmail(email).orElseThrow(() -> new ResourceNotFoundException("Address not found"));
        addressRepository.delete(address);
    }

    private AddressResponse toAddressResponse(Address address){
        return new AddressResponse(
                address.getStreet(),
                address.getCity(),
                address.getState(),
                address.getZip(),
                address.getNumber(),
                address.getDescription()
        );
    }
}
