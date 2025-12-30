package org.example.controller;

import org.example.model.Teacher;
import org.example.service.TeacherService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@CrossOrigin(origins = "*")
public class TeacherController {

    private final TeacherService service;

    public TeacherController(TeacherService service) {
        this.service = service;
    }

    // POST /teachers
    @PostMapping("/teachers")
    public Teacher addTeacher(@RequestBody Teacher teacher) {
        return service.addTeacher(teacher);
    }

    // GET /teachers
    @GetMapping("/teachers")
    public Collection<Teacher> getTeachers() {
        return service.getAllTeachers();
    }

    // PUT /teachers/{id}
    @PutMapping("/teachers/{id}")
    public Teacher updateTeacher(@PathVariable int id,
                                 @RequestBody Teacher teacher) {
        return service.updateTeacher(id, teacher);
    }

    // DELETE /teachers/{id}
    @DeleteMapping("/teachers/{id}")
    public String deleteTeacher(@PathVariable int id) {
        service.deleteTeacher(id);
        return "Teacher deleted successfully";
    }
}
