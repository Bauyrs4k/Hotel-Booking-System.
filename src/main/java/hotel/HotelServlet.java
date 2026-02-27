package hotel;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(urlPatterns = {"/", "/bookings"})
public class HotelServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Поддержка DELETE через формы с _method=delete
        if ("POST".equalsIgnoreCase(req.getMethod()) && "delete".equalsIgnoreCase(req.getParameter("_method"))) {
            doDelete(req, resp);
        } else {
            super.service(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html; charset=UTF-8");
        PrintWriter out = resp.getWriter();

        String path = req.getServletPath();
        if ("/bookings".equals(path)) {
            showBookings(out, req);
        } else {
            showHome(out, req);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String guestName = req.getParameter("guestName");
        int roomNumber = Integer.parseInt(req.getParameter("roomNumber"));

        HotelData.getInstance().bookRoom(roomNumber, guestName);

        // После брони возвращаем на главную
        resp.sendRedirect(req.getContextPath() + "/");
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int roomNumber = Integer.parseInt(req.getParameter("roomNumber"));
        HotelData.getInstance().cancelBooking(roomNumber);

        // После отмены брони возвращаем на страницу бронирований
        resp.sendRedirect(req.getContextPath() + "/bookings");
    }

    private void showHome(PrintWriter out, HttpServletRequest req) {
        List<Room> rooms = HotelData.getInstance().getRooms();

        out.println(header("Grand Hotel"));

        out.println("<div class='container'>");
        out.println("<h1>🏨 Grand Hotel</h1>");
        out.println("<a href='" + req.getContextPath() + "/bookings'>Просмотр всех бронирований</a><br><br>");

        // Таблица комнат
        out.println("<table>");
        out.println("<tr><th>Номер</th><th>Тип</th><th>Цена</th><th>Статус</th></tr>");
        for (Room r : rooms) {
            String status = r.isBooked() ? "Занята" : "Свободна";
            String color = r.isBooked() ? "#f8d7da" : "#d4edda"; // красный = занято, зеленый = свободно
            out.println("<tr style='background-color:" + color + "'><td>" + r.getNumber() + "</td><td>" + r.getType() + "</td><td>" +
                    r.getPrice() + " ₸</td><td>" + status + "</td></tr>");
        }
        out.println("</table>");

        // Форма бронирования
        out.println("<h2>Забронировать комнату</h2>");
        out.println("<form method='post' action='" + req.getContextPath() + "/'>");
        out.println("Гость: <input name='guestName' required><br><br>");
        out.println("Комната: <select name='roomNumber'>");
        for (Room r : rooms) {
            if (!r.isBooked()) {
                out.println("<option value='" + r.getNumber() + "'>" + r.getNumber() + " - " + r.getType() + "</option>");
            }
        }
        out.println("</select><br><br>");
        out.println("<button type='submit'>Забронировать</button>");
        out.println("</form>");

        out.println("</div>");
        out.println(footer());
    }

    private void showBookings(PrintWriter out, HttpServletRequest req) {
        List<Booking> bookings = HotelData.getInstance().getBookings();

        out.println(header("Все бронирования"));

        out.println("<div class='container'>");
        out.println("<h1>📋 Все бронирования</h1>");
        out.println("<a href='" + req.getContextPath() + "/'>Главная</a><br><br>");

        // Таблица бронирований
        out.println("<table>");
        out.println("<tr><th>Номер</th><th>Гость</th><th>Тип</th><th>Цена</th><th>Действие</th></tr>");
        for (Booking b : bookings) {
            out.println("<tr><td>" + b.getRoomNumber() + "</td><td>" + b.getGuestName() +
                    "</td><td>" + b.getRoomType() + "</td><td>" + b.getPrice() + " ₸</td>" +
                    "<td><form method='post' action='" + req.getContextPath() + "/' style='display:inline;'>" +
                    "<input type='hidden' name='_method' value='delete'>" +
                    "<input type='hidden' name='roomNumber' value='" + b.getRoomNumber() + "'>" +
                    "<button type='submit'>Отменить</button></form></td></tr>");
        }
        out.println("</table>");

        out.println("</div>");
        out.println(footer());
    }

    private String header(String title) {
        return "<!DOCTYPE html><html><head><meta charset='UTF-8'><title>" + title +
                "</title><style>" +
                "body{font-family:Arial,sans-serif;background:#f0f0f0;padding:20px;}" +
                ".container{background:white;padding:20px;border-radius:10px;max-width:900px;margin:auto;}" +
                "table{border-collapse:collapse;width:100%;margin-bottom:20px;}" +
                "th,td{border:1px solid #aaa;padding:8px;text-align:center;}" +
                "th{background:#eee;}" +
                "button{padding:5px 10px;border:none;background:#d9534f;color:white;border-radius:5px;cursor:pointer;}" +
                "button:hover{background:#c9302c;}" +
                "input, select{padding:5px;margin-bottom:10px;width:100%;}" +
                "a{margin-bottom:15px;display:inline-block;text-decoration:none;color:#337ab7;}" +
                "a:hover{color:#23527c;}" +
                "</style></head><body>";
    }

    private String footer() {
        return "<hr><p style='text-align:center;'>© 2026 Grand Hotel</p></body></html>";
    }
}