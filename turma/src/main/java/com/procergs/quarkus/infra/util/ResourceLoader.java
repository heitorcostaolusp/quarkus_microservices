package com.procergs.quarkus.infra.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Base64;

public class ResourceLoader {
    
    private static final ClassLoader CLASS_LOADER = ResourceLoader.class.getClassLoader();
    
    public static InputStream getResourceAsStream(String resourcePath) throws IOException {
        // 1. Tentativa: Modo desenvolvimento (filesystem)
        File devFile = new File("src/main/resources/" + resourcePath);
        if (devFile.exists()) {
            return new FileInputStream(devFile);
        }
        
        // 2. Tentativa: Modo produção (classpath)
        InputStream stream = CLASS_LOADER.getResourceAsStream(resourcePath);
        if (stream != null) {
            return stream;
        }
        
        throw new IOException("Recurso não encontrado: " + resourcePath + 
                           " (nem no filesystem nem no classpath)");
    }
    
    public static String loadImageAsBase64(String imagePath) throws IOException {
        try (InputStream is = getResourceAsStream(imagePath)) {
            byte[] imageData = is.readAllBytes();
            return "data:image/png;base64," + Base64.getEncoder().encodeToString(imageData);
        }
    }
}