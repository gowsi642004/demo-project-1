package com.example.demo.ServiceImplementation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import com.example.demo.Dto.LessonResourcedto;
import com.example.demo.Entity.Lesson;
import com.example.demo.Entity.LessonResource;
import com.example.demo.Repository.LessonRepository;
import com.example.demo.Repository.LessonResourceRepository;

@ExtendWith(MockitoExtension.class)
class LessonResourceServiceImplTest {

    @Mock
    private LessonRepository lessonRepository;

    @Mock
    private LessonResourceRepository lessonResourceRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private LessonResourceServiceImpl lessonResourceService;

    private Lesson lesson;
    private LessonResource resource;

    @BeforeEach
    void setUp() {
        lesson = new Lesson();
        lesson.setId(1L);
        lesson.setTitle("Intro Lesson");

        resource = new LessonResource();
        resource.setId(10L);
        resource.setFileName("notes.pdf");
        resource.setFileType("PDF");
        resource.setFilePath("/files/notes.pdf");
        resource.setLesson(lesson);
    }

    @Test
    void getResourcesByLesson_shouldReturnMappedDtos() {
        LessonResourcedto dto = new LessonResourcedto();
        dto.setId(10L);
        dto.setFileName("notes.pdf");
        dto.setFileType("PDF");
        dto.setFilePath("/files/notes.pdf");

        when(lessonResourceRepository.findByLessonId(1L)).thenReturn(List.of(resource));
        when(modelMapper.map(resource, LessonResourcedto.class)).thenReturn(dto);

        List<LessonResourcedto> result = lessonResourceService.getResourcesByLesson(1L);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("notes.pdf", result.get(0).getFileName());
    }

    @Test
    void deleteResource_shouldDeleteExistingResource() {
        when(lessonResourceRepository.findById(10L)).thenReturn(Optional.of(resource));

        lessonResourceService.deleteResource(10L);

        verify(lessonResourceRepository).delete(resource);
        verify(lessonResourceRepository).flush();
    }

    @Test
    void saveUploadcareFile_shouldSaveResourceWithLesson() {
        when(lessonRepository.findById(1L)).thenReturn(Optional.of(lesson));
        when(lessonResourceRepository.save(any(LessonResource.class))).thenReturn(resource);

        lessonResourceService.saveUploadcareFile(1L, "https://cdn.example.com/file.pdf");

        verify(lessonResourceRepository).save(any(LessonResource.class));
    }
}

