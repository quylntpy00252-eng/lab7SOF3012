package com.poly.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import com.poly.util.RestIO;
import java.io.File;
import java.io.IOException;
import java.util.Map;

// Phải có annotation này để xử lý form-data (file upload)
@WebServlet("/upload-file")
@MultipartConfig
public class UploadServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            // Lấy phần file được upload
            Part filePart = req.getPart("file"); // "file" là tên của input file trong HTML

            // Lấy đường dẫn tuyệt đối để lưu trữ
            String realPath = req.getServletContext().getRealPath("/files");
            File uploadDir = new File(realPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs(); // Tạo thư mục nếu chưa có
            }

            // Tên file gốc
            String fileName = filePart.getSubmittedFileName();

            // Lưu file
            filePart.write(new File(uploadDir, fileName).getAbsolutePath());

            // Tạo đối tượng JSON trả về thông tin file [cite: 96, 97, 103]
            Map<String, Object> fileInfo = Map.of(
                    "name", fileName,
                    "type", filePart.getContentType(),
                    "size", filePart.getSize()
            );

            RestIO.writeObject(resp, fileInfo);

        } catch (Exception e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            RestIO.writeObject(resp, Map.of("error", e.getMessage()));
        }
    }
}