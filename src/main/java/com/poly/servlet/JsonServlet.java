package com.poly.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.poly.util.RestIO;
import java.io.IOException;
import java.util.Map;

@WebServlet("/json-data")
public class JsonServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Tạo đối tượng Map chứa dữ liệu JSON yêu cầu [cite: 83, 84, 85, 86]
        Map<String, Object> data = Map.of(
                "manv", "TeoNV",
                "hoTen", "Nguyễn Văn Tèo",
                "gioiTinh", true,
                "luong", 950.5
        );

        // Sử dụng RestIO để gửi Object JSON về client
        RestIO.writeObject(resp, data);
    }
}