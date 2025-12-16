package dev.karimshaaban.advancedmappings;

import dev.karimshaaban.advancedmappings.deo.AppDAO;
import dev.karimshaaban.advancedmappings.entity.Instructor;
import dev.karimshaaban.advancedmappings.entity.InstructorDetail;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AdvancedmappingsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AdvancedmappingsApplication.class, args);
	}
    @Bean
    public CommandLineRunner commandLineRunner(AppDAO appDAO){
        //executed after spring beans have been loaded
        //lambda offer short implementation of functional interfaces
        return runner ->{
//            createInstructor(appDAO);
//            findInstructor(appDAO);
//            deleteInstructor(appDAO);
//            findInstructorDetails(appDAO);
//            deleteInstructorDetail(appDAO);
        };
    }

    private void deleteInstructorDetail(AppDAO appDAO) {
        int theId = 4;
        appDAO.deleteInstructorDetailById(theId);
    }

    private void findInstructorDetails(AppDAO appDAO) {
        int theId = 2;
        InstructorDetail ID = appDAO.findInstructorDetailById(theId);
        System.out.println(ID);
        System.out.println(ID.getInstructor());
    }

    private void deleteInstructor(AppDAO appDAO) {
        int id = 1;
        appDAO.deleteInstructorById(id);
    }

    private void findInstructor(AppDAO appDAO) {
        int theId = 1;
        Instructor instructor = appDAO.findInstructorById(theId);
        System.out.println("Found instructor " + instructor);
    }

    private void createInstructor(AppDAO appDAO) {
        //create instructor
        Instructor instructor = new Instructor("Chad","Darby","darby@luv2code.com");

        //create the instructor detail
        InstructorDetail instructorDetail = new InstructorDetail("https://www.luv2code.com/youtube","Luv 2 code!!!");
        instructor.setInstructorDetail(instructorDetail);
        System.out.println("Saving instructor: " + instructor);
        appDAO.save(instructor);
    }
}
