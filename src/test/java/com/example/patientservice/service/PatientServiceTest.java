package com.example.patientservice.service;

import com.example.patientservice.entity.Patient;
import com.example.patientservice.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PatientServiceTest {

    @Mock
    private PatientRepository patientRepository;

    @InjectMocks
    private PatientService patientService;

    @Test
    void shouldCreatePatient() {
        Patient patient = new Patient();
        patient.setName("Test User");
        patient.setEmail("test@test.com");
        patient.setAge(25);

        when(patientRepository.save(any(Patient.class)))
                .thenReturn(patient);

        Patient saved = patientService.createPatient(patient);

        assertNotNull(saved);
        assertEquals("test@test.com", saved.getEmail());
        verify(patientRepository, times(1)).save(patient);
    }

    @Test
    void shouldGetPatientByEmail() {
        Patient patient = new Patient();
        patient.setEmail("find@test.com");

        when(patientRepository.findByEmail("find@test.com"))
                .thenReturn(Optional.of(patient));

        Patient result = patientService.getPatientByEmail("find@test.com");

        assertNotNull(result);
        assertEquals("find@test.com", result.getEmail());
    }

    @Test
    void shouldThrowExceptionWhenPatientNotFoundByEmail() {
        when(patientRepository.findByEmail("missing@test.com"))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () ->
                patientService.getPatientByEmail("missing@test.com")
        );
    }

    @Test
    void shouldGetPatientById() {
        UUID id = UUID.randomUUID();
        Patient patient = new Patient();
        patient.setId(id);

        when(patientRepository.findById(id))
                .thenReturn(Optional.of(patient));

        Patient result = patientService.getPatientById(id);

        assertEquals(id, result.getId());
    }
}
