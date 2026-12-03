package com.companny.pinponalv.shoptech.dto;

public record AddressUpdateRequest(
        String street,
        String city,
        String state,
        String zip,
        String number,
        String description
){
}
