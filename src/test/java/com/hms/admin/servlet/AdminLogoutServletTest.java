package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.admin.model.Log;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class AdminLogoutServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private AdminLogoutServlet servlet;

    @BeforeEach
    public void setup() {
        when(request.getSession()).thenReturn(new HttpSession() {
            @Override
            public void invalidate() {
            }

            @Override
            public void setAttribute(String name, Object value) {
            }

            @Override
            public Object getAttribute(String name) {
                return null;
            }

            @Override
            public Object removeAttribute(String name) {
                return null;
            }

            @Override
            public void setMaxInactiveInterval(int interval) {
            }

            @Override
            public int getMaxInactiveInterval() {
                return 0;
            }

            @Override
            public HttpSessionContext getSessionContext() {
                return null;
            }

            @Override
            public String getId() {
                return null;
            }

            @Override
            public long getCreationTime() {
                return 0;
            }

            @Override
            public long getLastAccessedTime() {
                return 0;
            }

            @Override
            public int getServletContextPath() {
                return 0;
            }

            @Override
            public ServletContext getServletContext() {
                return null;
            }

            @Override
            public Object getAttributeNames() {
                return null;
            }

            @Override
            public void removeAttribute(String name) {
            }

            @Override
            public void setAttribute(String name, Object value, int scope) {
            }

            @Override
            public Object getAttribute(String name, int scope) {
                return null;
            }

            @Override
            public void invalidate() {
            }

            @Override
            public void putValue(String name, Object value) {
            }

            @Override
            public Object getValue(String name) {
                return null;
            }

            @Override
            public void removeValue(String name) {
            }

            @Override
            public int getMaxInactiveInterval() {
                return 0;
            }

            @Override
            public void setMaxInactiveInterval(int interval) {
            }

            @Override
            public HttpSessionContext getSessionContext() {
                return null;
            }

            @Override
            public String getId() {
                return null;
            }

            @Override
            public long getCreationTime() {
                return 0;
            }

            @Override
            public long getLastAccessedTime() {
                return 0;
            }

            @Override
            public int getServletContextPath() {
                return 0;
            }

            @Override
            public ServletContext getServletContext() {
                return null;
            }

            @Override
            public Object getAttributeNames() {
                return null;
            }
        });
    }

    @Test
    public void testDoGet_SessionNotNull() throws ServletException, IOException {
        servlet.doGet(request, response);
        verify(request.getSession()).removeAttribute("adminObj");
        verify(request.getSession()).setAttribute("successMsg", "Admin Logout Successfully");
        verify(response).sendRedirect("admin_login.jsp");
    }

    @Test
    public void testDoGet_SessionNull() throws ServletException, IOException {
        when(request.getSession()).thenReturn(null);
        assertThrows(ServletException.class, () -> servlet.doGet(request, response));
    }

    @Test
    public void testDoGet_RequestNull() throws ServletException, IOException {
        assertThrows(ServletException.class, () -> servlet.doGet(null, response));
    }

    @Test
    public void testDoGet_ResponseNull() throws ServletException, IOException {
        assertThrows(ServletException.class, () -> servlet.doGet(request, null));
    }
}