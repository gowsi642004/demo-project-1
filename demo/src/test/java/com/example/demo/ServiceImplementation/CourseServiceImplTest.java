package com.example.demo.ServiceImplementation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import com.example.demo.Dto.Coursedto;
import com.example.demo.Entity.Course;
import com.example.demo.Exception.ResourceAlreadyExist;
import com.example.demo.Repository.CourseRepository;

@ExtendWith(MockitoExtension.class)
class CourseServiceImplTest {

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private CourseServiceImpl courseService;

    private Coursedto inputDto;
    private Course course;

    @BeforeEach
    void setUp() {
        inputDto = new Coursedto();
        inputDto.setCourseName("Spring Boot Basics");
        inputDto.setDescription("Intro to Spring Boot");
        inputDto.setDuration("4 weeks");
        inputDto.setMediaUrl("https://example.com/video");
        inputDto.setPrice(49.99);

        course = new Course();
        course.setId(1L);
        course.setCourseName("Spring Boot Basics");
        course.setDescription("Intro to Spring Boot");
        course.setDuration("4 weeks");
        course.setMediaUrl("https://example.com/video");
        course.setPrice(49.99);
        course.setApproved(false);
    }

    @Test
    void createCourse_shouldSaveCourseAndReturnDto() {
        Coursedto expectedDto = new Coursedto();
        expectedDto.setId(1L);
        expectedDto.setCourseName("Spring Boot Basics");
        expectedDto.setApproved(false);

        when(courseRepository.findByCourseName(inputDto.getCourseName())).thenReturn(Optional.empty());
        when(modelMapper.map(inputDto, Course.class)).thenReturn(course);
        when(courseRepository.save(course)).thenReturn(course);
        when(modelMapper.map(course, Coursedto.class)).thenReturn(expectedDto);

        Coursedto result = courseService.createCourse(inputDto);

        assertNotNull(result);
        assertEquals("Spring Boot Basics", result.getCourseName());
        assertFalse(result.isApproved());

        ArgumentCaptor<Course> captor = ArgumentCaptor.forClass(Course.class);
        verify(courseRepository).save(captor.capture());
        assertFalse(captor.getValue().isApproved());
    }

    @Test
    void createCourse_shouldThrowWhenCourseAlreadyExists() {
        when(courseRepository.findByCourseName(inputDto.getCourseName())).thenReturn(Optional.of(course));

        ResourceAlreadyExist exception = assertThrows(ResourceAlreadyExist.class, () -> courseService.createCourse(inputDto));

        assertEquals("course : The field value Course Name is already exist", exception.getMessage());
    }

    @Test
    void getCourseById_shouldReturnDtoWhenCourseExists() {
        Coursedto expectedDto = new Coursedto();
        expectedDto.setId(1L);
        expectedDto.setCourseName("Spring Boot Basics");

        when(courseRepository.findById(1L)).thenReturn(Optional.of(course));
        when(modelMapper.map(course, Coursedto.class)).thenReturn(expectedDto);

        Coursedto result = courseService.getCourseById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Spring Boot Basics", result.getCourseName());
    }

    @Test
    void updateCourse_shouldUpdateAndReturnDto() {
        Coursedto updatedDto = new Coursedto();
        updatedDto.setCourseName("Advanced Spring Boot");
        updatedDto.setDescription("Advanced topic");
        updatedDto.setDuration("6 weeks");
        updatedDto.setMediaUrl("https://example.com/advanced");
        updatedDto.setPrice(89.99);
        updatedDto.setApproved(true);

        when(courseRepository.findById(1L)).thenReturn(Optional.of(course));
        when(courseRepository.save(course)).thenReturn(course);
        when(modelMapper.map(course, Coursedto.class)).thenReturn(updatedDto);

        Coursedto result = courseService.updateCourse(1L, updatedDto);

        assertNotNull(result);
        assertEquals("Advanced Spring Boot", result.getCourseName());
        assertEquals(true, result.isApproved());
    }

    @Test
    void approveCourse_shouldMarkCourseAsApproved() {
        Coursedto approvedDto = new Coursedto();
        approvedDto.setId(1L);
        approvedDto.setApproved(true);

        when(courseRepository.findById(1L)).thenReturn(Optional.of(course));
        when(courseRepository.save(course)).thenReturn(course);
        when(modelMapper.map(course, Coursedto.class)).thenReturn(approvedDto);

        Coursedto result = courseService.approveCourse(1L);

        assertNotNull(result);
        assertEquals(true, result.isApproved());
    }
}

