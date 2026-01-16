package com.lc.movie.util;

import org.springframework.web.multipart.MultipartFile;
import java.io.File;

public class FileUploadUtil {

    public static String saveFile(MultipartFile file, String uploadPath) {
        try {
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            File dir = new File(uploadPath);
            if (!dir.exists()) dir.mkdirs();

            File uploadFile = new File(dir, fileName);
            System.out.println("-------------!!!!!--------"+uploadFile.getAbsolutePath());
            file.transferTo(uploadFile);

            return fileName;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
