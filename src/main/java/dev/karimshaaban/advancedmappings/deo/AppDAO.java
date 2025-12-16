package dev.karimshaaban.advancedmappings.deo;

import dev.karimshaaban.advancedmappings.entity.Instructor;
import dev.karimshaaban.advancedmappings.entity.InstructorDetail;

public interface AppDAO {
    void save(Instructor theInstructor);
    Instructor findInstructorById(int theId);
    void deleteInstructorById(int theId);
    InstructorDetail findInstructorDetailById(int theId);
    void deleteInstructorDetailById(int theId);
}
