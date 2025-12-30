package org.example.service;

import org.example.model.Teacher;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TeacherService {

    private final Map<Integer, Teacher> teachers = new HashMap<>();

    public Teacher addTeacher(Teacher teacher) {
        teachers.put(teacher.getId(), teacher);
        return teacher;
    }

    public Collection<Teacher> getAllTeachers() {
        return teachers.values();
    }

    public Teacher updateTeacher(int id, Teacher updatedTeacher) {

        Teacher existingTeacher = teachers.get(id);

        if (existingTeacher == null) {
            throw new RuntimeException("Teacher with ID " + id + " not found");
        }

        existingTeacher.setName(updatedTeacher.getName());
        existingTeacher.setSubject(updatedTeacher.getSubject());

        return existingTeacher;
    }


    public void deleteTeacher(int id) {
        teachers.remove(id);
    }
}
