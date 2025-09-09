package com.luffy.product.utils;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class SingleResponseWrapper<T> {
  private T data;
/*
    public ResponseWrapper(T product) {
        this.data = product;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
*/
}

