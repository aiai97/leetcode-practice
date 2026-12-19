package org.fulfillrouter.algomasterio.lld.todo.classrelationship;


import java.util.ArrayList;
import java.util.List;

class Instructor {
    private final String name;

    Instructor(String name) {
        this.name = name;
    }

    String name() {
        return name;
    }
}

class Course {
    private final String title;
    private Instructor instructor;  // should be allowed to

    Course(String title) {
        this.title = title;
    }

    String title() {
        return title;
    }

    Instructor instructor() {
        return instructor;
    }

    void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }
}
public class CourseRegistry {
    private final List<Instructor> instructors = new ArrayList<>();
    private final List<Course> courses = new ArrayList<>();
}
