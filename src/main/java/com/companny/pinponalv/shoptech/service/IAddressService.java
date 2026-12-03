package com.companny.pinponalv.shoptech.service;

import com.companny.pinponalv.shoptech.dto.AddressRequest;
import com.companny.pinponalv.shoptech.dto.AddressResponse;
import com.companny.pinponalv.shoptech.dto.AddressUpdateRequest;

import java.util.List;

public interface IAddressService {
    AddressResponse addAddress(String email,AddressRequest addressRequest);
    AddressResponse updateAddress(String email, AddressUpdateRequest addressUpdateRequest);
    AddressResponse getAddress(String email);
    void deleteAddress(String email);
}
