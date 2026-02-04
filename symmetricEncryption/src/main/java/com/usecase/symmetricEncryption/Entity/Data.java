package com.usecase.symmetricEncryption.Entity;


import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


@NoArgsConstructor
public class Data {

     private String text;

     public Data(String text) {
          this.text = text;
     }

     public String getText() {
          return text;
     }

     public void setText(String text) {
          this.text = text;
     }




}
