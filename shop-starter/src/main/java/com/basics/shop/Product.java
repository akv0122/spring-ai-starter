package com.basics.shop;

public record Product(String name,
                      double price,
                      int inStock,
                      int maxPreOrder,
                      String description)
{
}
