package com.basics.shop;

import java.time.LocalDate;

public record Order(String id,
                    String customerId,
                    String product,
                    double price,
                    String status,
                    LocalDate deliveredOn)
{
}
