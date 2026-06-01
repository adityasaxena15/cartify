package com.sample.cartify.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class ProductDTO {


@NotBlank(message= "cant keep empty")
    private String name;
@Positive(message ="zero se badha" )
    private Double price;
}
   /* public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
}*/
