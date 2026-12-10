package day09;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {
private static final List<Product> PRODUCTS = List.of(
new Product(1, "태블릿", 189000, 9),
new Product(2, "로지텍 마우스", 32000, 3),
new Product(3, "기계식 키보드", 59000, 5),
new Product(4, "외장하드", 119000, 10));
@Override
protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
String q = request.getParameter("q");
List<Product> result = new ArrayList<>();
for (Product p : PRODUCTS) {
if (q == null || q.isBlank() || p.getName().contains(q)) {
result.add(p);
}
}
request.setAttribute("products", result);
request.getRequestDispatcher("/WEB-INF/views/products.jsp").forward(request, response);
}
}

