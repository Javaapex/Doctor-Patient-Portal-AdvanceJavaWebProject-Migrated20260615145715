package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.entity.Specialist;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SpecialistDAOTest {

    @Mock
    private Connection conn;

    @Mock
    private PreparedStatement pstmt;

    @Mock
    private ResultSet resultSet;

    @InjectMocks
    private SpecialistDAO specialistDAO;

    @BeforeEach
    void setup() {
        when(conn.prepareStatement(anyString())).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(resultSet);
    }

    @Test
    void testAddSpecialist() {
        SpecialistDAO specialistDAO = new SpecialistDAO(conn);
        String specialistName = "Test Specialist";
        when(resultSet.next()).thenReturn(true);
        when(resultSet.getInt(1)).thenReturn(1);
        when(resultSet.getString(2)).thenReturn(specialistName);
        boolean result = specialistDAO.addSpecialist(specialistName);
        assertEquals(true, result);
        verify(pstmt, times(1)).executeUpdate();
    }

    @Test
    void testAddSpecialistNullInput() {
        SpecialistDAO specialistDAO = new SpecialistDAO(conn);
        String specialistName = null;
        assertThrows(Exception.class, () -> specialistDAO.addSpecialist(specialistName));
    }

    @Test
    void testAddSpecialistEmptyInput() {
        SpecialistDAO specialistDAO = new SpecialistDAO(conn);
        String specialistName = "";
        assertThrows(Exception.class, () -> specialistDAO.addSpecialist(specialistName));
    }

    @Test
    void testGetAllSpecialist() {
        SpecialistDAO specialistDAO = new SpecialistDAO(conn);
        when(resultSet.next()).thenReturn(true).thenReturn(false);
        when(resultSet.getInt(1)).thenReturn(1);
        when(resultSet.getString(2)).thenReturn("Test Specialist");
        List<Specialist> specialists = specialistDAO.getAllSpecialist();
        assertEquals(1, specialists.size());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    void testGetAllSpecialistEmpty() {
        SpecialistDAO specialistDAO = new SpecialistDAO(conn);
        when(resultSet.next()).thenReturn(false);
        List<Specialist> specialists = specialistDAO.getAllSpecialist();
        assertEquals(0, specialists.size());
        verify(pstmt, times(1)).executeQuery();
    }
}