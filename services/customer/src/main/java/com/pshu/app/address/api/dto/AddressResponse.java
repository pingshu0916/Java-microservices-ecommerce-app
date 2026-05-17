package com.pshu.app.address.api.dto;

public record AddressResponse(
        String id,
        String contactName,
        String city,
        String country,
        String address,
        String zipCode,
        Boolean isActive
) {
}
