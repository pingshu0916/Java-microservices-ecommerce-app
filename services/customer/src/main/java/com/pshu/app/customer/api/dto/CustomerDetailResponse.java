package com.pshu.app.customer.api.dto;

import com.pshu.app.address.api.dto.AddressResponse;

import java.util.List;

public record CustomerDetailResponse(
        String id,
        String name,
        String surname,
        String gsmNumber,
        String email,
        String registrationAddress,
        String identityNumber,
        List<AddressResponse> billingAddresses,
        List<AddressResponse> shippingAddresses,
        String activeBillingAddressId,
        String activeShippingAddressId
) {
}
