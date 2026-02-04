package com.usecase.symmetricEncryption.Controller;

import com.usecase.symmetricEncryption.Entity.Data;
import com.usecase.symmetricEncryption.Service.EncryptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/encryption")
public class EncryptionController {

    @Autowired
    private EncryptionService encryptionService;

    @PostMapping("/encrypt")
    public String encrypt(@RequestBody Data textData){
        try {
            return encryptionService.encryption(textData.getText());

        } catch (Exception e) {
            throw new RuntimeException("Error during Runtime:"+e.getMessage(),e);
        }
    }

    @PostMapping("/decrypt")
    public  String decrypt(@RequestBody Data textData){
        try {
            return encryptionService.decryption(textData.getText());

        } catch (Exception e) {
            throw new RuntimeException("Error During Decryption");
        }
    }

}
