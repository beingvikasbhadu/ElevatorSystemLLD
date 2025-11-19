package com.floor;

import com.externalButton.ExternalButton;

public class Floor {
   private Integer id;
   private ExternalButton externalButton;

   public Floor(Integer id,String input)
   {
       this.id=id;
       this.externalButton=new ExternalButton(id,input);
   }

    public ExternalButton getExternalButton() {
        return externalButton;
    }
}
