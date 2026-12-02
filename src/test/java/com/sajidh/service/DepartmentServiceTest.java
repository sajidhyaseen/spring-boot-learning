package com.sajidh.service;

import com.sajidh.dto.DepartmentRequestDTO;
import com.sajidh.model.Department;
import com.sajidh.repository.DepartmentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DepartmentServiceTest {

    @Mock
    private DepartmentRepository repository;

    @InjectMocks
    private DepartmentService service;

    @Test
    void addDepartmentCreatesEntityWithoutClientSuppliedId() {
        DepartmentRequestDTO request = new DepartmentRequestDTO();
        request.setName("Engineering");

        Department savedDepartment = new Department();
        savedDepartment.setId(1);
        savedDepartment.setName("Engineering");
        when(repository.save(any(Department.class)))
                .thenReturn(savedDepartment);

        Department result = service.addDepartment(request);

        ArgumentCaptor<Department> captor =
                ArgumentCaptor.forClass(Department.class);
        verify(repository).save(captor.capture());
        assertEquals(0, captor.getValue().getId());
        assertEquals("Engineering", captor.getValue().getName());
        assertEquals(1, result.getId());
    }
}
