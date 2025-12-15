package com.poly.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.poly.entity.Employee;
import com.poly.util.RestIO;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/employees/*")
public class EmployeeRestServlet extends HttpServlet {

    // Giả lập Database bằng Map
    private Map<String, Employee> map = new HashMap<>(Map.of(
            "NV01", new Employee("NV01", "Nhân viên 01", true, 500.0),
        "NV02", new Employee("NV02", "Nhân viên 02", false, 1500.0),
        "NV03", new Employee("NV03", "Nhân viên 03", true, 5000.0),
        "NV04", new Employee("NV04", "Nhân viên 04", false, 2500.0),
        "NV05", new Employee("NV05", "Nhân viên 05", true, 3500.0)
    ));

    private String getIdFromPath(HttpServletRequest req) {
        String info = req.getPathInfo();
        if (info == null || info.length() <= 1) {
            return null;
        }
        // Bỏ qua ký tự '/' đầu tiên
        return info.substring(1).trim();
    }

    // GET: /employees (lấy tất cả) hoặc /employees/ID (lấy theo ID) [cite: 110, 111]
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = getIdFromPath(req);

        if (id == null) { // GET: /employees
            RestIO.writeObject(resp, map.values()); // Lấy tất cả [cite: 213]
        } else { // GET: /employees/ID
            RestIO.writeObject(resp, map.get(id)); // Lấy theo ID [cite: 216]
        }
    }

    // POST: /employees (thêm mới) [cite: 112]
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Đọc JSON và chuyển sang Employee Object
        Employee employee = RestIO.readObject(req, Employee.class);

        // Thêm vào Map
        map.put(employee.getId(), employee);

        // Trả về Object đã thêm
        RestIO.writeObject(resp, employee);
    }

    // PUT: /employees/ID (cập nhật) [cite: 113]
    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = getIdFromPath(req);
        if (id == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        // Đọc JSON và chuyển sang Employee Object
        Employee employee = RestIO.readObject(req, Employee.class);

        // Cập nhật (overwrite) vào Map
        map.put(id, employee);

        // Trả về Object rỗng (thành công)
        RestIO.writeEmptyObject(resp);
    }

    // DELETE: /employees/ID (xóa) [cite: 114]
    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = getIdFromPath(req);
        if (id != null) {
            map.remove(id);
        }

        // Trả về Object rỗng (thành công)
        RestIO.writeEmptyObject(resp);
    }
}