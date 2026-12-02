package murach.download;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;


import murach.business.User;
import murach.data.UserIO;
import murach.util.CookieUtil;
import murach.business.Product;
import murach.data.ProductIO;

@WebServlet("/download")
public class DownloadServlet extends HttpServlet {

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String action = request.getParameter("action");
        if (action == null) {
            action = "viewAlbums";
        }

        String url = "/index.jsp";
        if (action.equals("viewAlbums")) {
            url = "/index.jsp";
        } else if (action.equals("checkUser")) {
            url = checkUser(request, response);
        } else if (action.equals("viewCookies")) {
            url = "/view_cookies.jsp";
        } else if (action.equals("deleteCookies")) {
            url = deleteCookies(request, response);
        }

        getServletContext().getRequestDispatcher(url).forward(request, response);
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String action = request.getParameter("action");
        String url = "/index.jsp";

        if (action.equals("registerUser")) {
            url = registerUser(request, response);
        }

        getServletContext().getRequestDispatcher(url).forward(request, response);
    }

    private String checkUser(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String productCode = request.getParameter("productCode");
        HttpSession session = request.getSession();
        String filepath = getServletContext().getRealPath("/WEB-INF/products.txt");
        // Yêu cầu 2: Đọc thông tin Product từ file và lưu vào session
        ServletContext sc = this.getServletContext();
        String productPath = sc.getRealPath("/WEB-INF/products.txt");

        Product product = ProductIO.getProduct(productCode, filepath);
        session.setAttribute("product", product);

        User user = (User) session.getAttribute("user");

        String url;
        if (user == null) {
            Cookie[] cookies = request.getCookies();
            String emailAddress = CookieUtil.getCookieValue(cookies, "userEmail");

            if (emailAddress == null || emailAddress.equals("")) {
                url = "/register.jsp";
            } else {
                String path = sc.getRealPath("/WEB-INF/EmailList.txt");
                user = UserIO.getUser(emailAddress, path);
                if (user == null) {
                    user = new User("", "", emailAddress);
                }
                session.setAttribute("user", user);
                url = "/" + product.getCode().trim() + "_download.jsp";
            }
        } else {
            url = "/" + product.getCode() + "_download.jsp";
        }
        return url;
    }

    private String registerUser(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String email = request.getParameter("email");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");

        User user = new User(firstName, lastName, email);

        ServletContext sc = getServletContext();
        String path = sc.getRealPath("/WEB-INF/EmailList.txt");
        UserIO.add(user, path);

        HttpSession session = request.getSession();
        session.setAttribute("user", user);

        Cookie c = new Cookie("userEmail", email);
        c.setMaxAge(60 * 60 * 24 * 365 * 3);
        c.setPath("/");
        response.addCookie(c);

        Cookie emailCookie = new Cookie("userEmail", email);
        emailCookie.setMaxAge(60 * 60 * 24 * 365 * 3);
        emailCookie.setPath("/");
        response.addCookie(emailCookie);

        Cookie firstNameCookie = new Cookie("firstNameCookie", firstName);
        firstNameCookie.setMaxAge(60 * 60 * 24 * 365 * 3);
        firstNameCookie.setPath("/");
        response.addCookie(firstNameCookie);

        // Yêu cầu 3: Lấy đối tượng Product từ session để tạo URL chuyển hướng
        Product product = (Product) session.getAttribute("product");
        String url = "/" + product.getCode().trim() + "_download.jsp";
        return url;
    }

    private String deleteCookies(HttpServletRequest request, HttpServletResponse response) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                cookie.setMaxAge(0); // Đặt tuổi thọ = 0 để trình duyệt xóa ngay lập tức
                cookie.setPath("/");
                response.addCookie(cookie);
            }
        }
        return "/delete_cookies.jsp";
    }
}