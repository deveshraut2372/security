package com.devesh.product.configuration;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class configure {


    @Value("${cloudinary.cloud-name}")
    private String cloudName;

    @Value("${cloudinary.api-key}")
    private String apikey;

    @Value("${cloudinary.api-secret-key}")
    private String apiSecrateKey;


    @Bean
    public Cloudinary cloudinary()
    {
        return new Cloudinary(ObjectUtils.asMap(
                "cloud_name",cloudName,
                        "api_key",apikey,
                        "api_secret",apiSecrateKey
        ));
    }


}
