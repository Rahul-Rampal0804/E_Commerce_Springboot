package org.example.ecommercespring.gateway.model;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FakeStoreRating {
    private Double rate;
    private Integer count;
}


