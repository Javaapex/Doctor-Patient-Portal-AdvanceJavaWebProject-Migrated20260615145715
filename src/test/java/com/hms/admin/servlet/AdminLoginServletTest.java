package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
public class AdminLoginServletTest {

    @Mock
    private HttpServletRequest req;

    @Mock
    private HttpServletResponse resp;

    @Mock
    private HttpSession session;

    @InjectMocks
    private AdminLoginServlet adminLoginServlet;

    @BeforeEach
    public void setup() {
        when(req.getSession()).thenReturn(session);
    }

    @Test
    public void testDoPost_AdminLoginSuccess() throws ServletException, IOException {
        // Arrange
        when(req.getParameter("email")).thenReturn("admin@gmail.com");
        when(req.getParameter("password")).thenReturn("admin");
        when(session.setAttribute("adminObj", new User())).thenReturn(true);

        // Act
        adminLoginServlet.doPost(req, resp);

        // Assert
        verify(session, times(1)).setAttribute("adminObj", new User());
        verify(resp, times(1)).sendRedirect("admin/index.jsp");
    }

    @Test
    public void testDoPost_AdminLoginFailure() throws ServletException, IOException {
        // Arrange
        when(req.getParameter("email")).thenReturn("invalid@gmail.com");
        when(req.getParameter("password")).thenReturn("invalid");

        // Act
        adminLoginServlet.doPost(req, resp);

        // Assert
        verify(session, times(1)).setAttribute("errorMsg", "Invalid Username or Password.");
        verify(resp, times(1)).sendRedirect("admin_login.jsp");
    }

    @Test
    public void testDoPost_NullEmail() throws ServletException, IOException {
        // Arrange
        when(req.getParameter("email")).thenReturn(null);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> adminLoginServlet.doPost(req, resp));
    }

    @Test
    public void testDoPost_EmptyPassword() throws ServletException, IOException {
        // Arrange
        when(req.getParameter("password")).thenReturn("");

        // Act and Assert
        assertThrows(NullPointerException.class, () -> adminLoginServlet.doPost(req, resp));
    }

    @Test
    public void testDoPost_InvalidEmail() throws ServletException, IOException {
        // Arrange
        when(req.getParameter("email")).thenReturn("invalid");

        // Act and Assert
        assertThrows(NullPointerException.class, () -> adminLoginServlet.doPost(req, resp));
    }

    @Test
    public void testDoPost_InvalidPassword() throws ServletException, IOException {
        // Arrange
        when(req.getParameter("password")).thenReturn("invalid");

        // Act and Assert
        assertThrows(NullPointerException.class, () -> adminLoginServlet.doPost(req, resp));
    }

    @Test
    public void testDoPost_Exception() throws ServletException, IOException {
        // Arrange
        when(req.getParameter("email")).thenReturn("admin@gmail.com");
        when(req.getParameter("password")).thenReturn("admin");

        // Act and Assert
        assertThrows(Exception.class, () -> adminLoginServlet.doPost(req, resp));
    }
}