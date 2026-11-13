package com.companny.pinponalv.shoptech.service.impl;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CloudinaryService {
    @Value("${cloudinary.cloud.name}")
    private String cloudName;
    @Value("${cloudinary.api.key}")
    private String apiKey;
    @Value("${cloudinary.api.secret}")
    private String apiSecret;

    private Cloudinary cloudinary;

    /*@PostConstruct hace que se ejecute una sola automaticamente.
    * justo despues de que spring termine de inyectar los @value.
    * Lo necesitamos porque el objeto cloudinary no se puede construir en el momento en que se declara
    * el campo (los @value todavia no tienen valor en ese punto)*/
    @PostConstruct
    public void init(){
        //a config le guardo los valores en cloud_name,api_key,api_secret
        Map config = new HashMap();
        config.put("cloud_name", cloudName);
        config.put("api_key", apiKey);
        config.put("api_secret", apiSecret);
        cloudinary = new Cloudinary(config);
    }

    public String uploadImage(MultipartFile file){
        try {
            /*file.getBytes() convierte el archivo recibido a un arreglo de bytes.
            * Ya que la libreria de cloudinary lo requiere asi.
            *
            * ObjectUtils.asMap("resource_type", "auto") le dice a cloudinary que detecte
            * automaticamente el tipo de archivo que se subio.*/
            Map uploadResult = cloudinary.uploader()
                    .upload(file.getBytes() , ObjectUtils.asMap("resource_type", "auto"));

            /*uploadResult es donde guardamos la respuesta de cloudinary con toda la info del archivo subido
            * (id,formato, tama;o, url, etc). De ahi mismo sacamos el"secure_url" para guardarla en nuestra
            * base de datos */

            return (String) uploadResult.get("secure_url");
        }catch (IOException e){
            // getBytes() y upload() pueden fallar por temas de red o de lectura del archivo.
            // Envolvemos el error original en una RuntimeException para no forzar a quien
            // llama a este paraa manejar una excepción checked.
            throw  new RuntimeException("Fallo al subir la imagen: " + e.getMessage());
        }
    }
}
