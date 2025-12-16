package dev.karimshaaban.advancedmappings;

import dev.karimshaaban.advancedmappings.deo.AppDAO;
import dev.karimshaaban.advancedmappings.entity.Course;
import dev.karimshaaban.advancedmappings.entity.Instructor;
import dev.karimshaaban.advancedmappings.entity.InstructorDetail;
import dev.karimshaaban.advancedmappings.entity.Review;
import org.aspectj.weaver.ast.Test;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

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
            //One to One
//            createInstructor(appDAO);
//            findInstructor(appDAO);
//            deleteInstructor(appDAO);
//            findInstructorDetails(appDAO);
//            deleteInstructorDetail(appDAO);
            //Many to one
//            createInstructorWithCourses(appDAO);
//            findInstructorWithCourses(appDAO);
//            findInstructorWithCoursesJoinFetch(appDAO);
//            updateInstructor(appDAO);
//            updateCourse(appDAO);
            // deleteInstructor(appDAO);
//            deleteCourse(appDAO);
//             createCourseAndReviews(appDAO);

//             retrieveCourseAndReviews(appDAO);

            deleteCourseAndReviews(appDAO);
        };
    }
    private void deleteCourseAndReviews(AppDAO appDAO) {

        int theId = 10;

        System.out.println("Deleting course id: " + theId);

        appDAO.deleteCourseById(theId);

        System.out.println("Done!");
    }

    private void retrieveCourseAndReviews(AppDAO appDAO) {

        // get the course and reviews
        int theId = 10;
        Course tempCourse = appDAO.findCourseAndReviewsByCourseId(theId);

        // print the course
        System.out.println(tempCourse);

        // print the reviews
        System.out.println(tempCourse.getReviews());
    }

    private void createCourseAndReviews(AppDAO appDAO) {

        // create a course
        Course tempCourse = new Course("Pacman - How To Score One Million Points");

        // add some reviews
        tempCourse.addReview(new Review("Great course ... loved it!"));
        tempCourse.addReview(new Review("Cool course, job well done."));
        tempCourse.addReview(new Review("What a dumb course, you are an idiot!"));

        // save the course ... and leverage the cascade all
        System.out.println("Saving the course");
        System.out.println(tempCourse);
        System.out.println(tempCourse.getReviews());

        appDAO.save(tempCourse);

        System.out.println("Done!");
    }
    private void deleteCourse(AppDAO appDAO) {

        int theId = 10;

        System.out.println("Deleting course id: " + theId);

        appDAO.deleteCourseById(theId);

        System.out.println("Done!");
    }
    private void updateCourse(AppDAO appDAO) {
        int theId = 10;
        Course tempCourse = appDAO.findCourseById(theId);
        tempCourse.setTitle("Enjoying the simple things");
        appDAO.update(tempCourse);

    }

    private void updateInstructor(AppDAO appDAO) {
        int theId = 1;
        Instructor instructor = appDAO.findInstructorById(theId);
        instructor.setLastName("Tester");
        appDAO.update(instructor);
        System.out.println(instructor);
    }

    private void findInstructorWithCoursesJoinFetch(AppDAO appDAO) {
        //this acts like eager loading but we default to lazy
        //so now we can use both
        int theId = 1;
        Instructor instructor = appDAO.findInstructorByIdJoinFetch(theId);
        System.out.println(instructor);
        System.out.println(instructor.getCourses());
    }

    private void findInstructorWithCourses(AppDAO appDAO) {
        int theId = 1;
        Instructor instructor = appDAO.findInstructorById(theId); // only loads instructor without courses due to lazy loading
        System.out.println("The instructor: " + instructor);
        List<Course> courses = appDAO.findCoursesByInstructorId(theId); //courses are loaded AT THIS POINT
        instructor.setCourses(courses);
        System.out.println("The associated courses: " + instructor.getCourses());
    }


    private void createInstructorWithCourses(AppDAO appDAO) {
        //create instructor
        Instructor instructor = new Instructor("Susan","Public","susan.public@luv2code.com");

        //create the instructor detail
        InstructorDetail instructorDetail = new InstructorDetail("https://www.youtube.com/susan","video games");
        instructor.setInstructorDetail(instructorDetail);
        Course tempCourse1 = new Course("Air Guitar - The Ultimate Guide");
        Course tempCourse2 = new Course("The Pinball MasterClass");
        instructor.add(tempCourse1);
        instructor.add(tempCourse2);
        //this will also save the courses because of CascadeType.Persist
        System.out.println("Saving instructor: " + instructor);
        System.out.println("The courses: " + instructor.getCourses());
        appDAO.save(instructor);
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
