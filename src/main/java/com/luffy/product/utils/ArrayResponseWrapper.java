package com.luffy.product.utils;

import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ArrayResponseWrapper<T> {
  private List<T> data;
}
