package dev.karimshaaban.advancedmappings.deo;

import dev.karimshaaban.advancedmappings.entity.Instructor;
import dev.karimshaaban.advancedmappings.entity.InstructorDetail;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
@Repository
public class AppDAOImpl implements AppDAO{
    //define entity manager
    private EntityManager entityManager;
    //inject entity manager using constructor injection
    @Autowired
    public AppDAOImpl(EntityManager entityManager){
        this.entityManager = entityManager;
    }
    @Override
    @Transactional
    public void save(Instructor theInstructor) {
        //this will also save the details object because CASCADETYPE.ALL
        entityManager.persist(theInstructor);
    }

    @Override
    public Instructor findInstructorById(int theId) {
        //this will also retrieve the instructor details object
        //because of the default behavior on @OneToOne fetch type is eager
        return entityManager.find(Instructor.class,theId);
    }

    @Override
    @Transactional
    public void deleteInstructorById(int theId) {
        //this would also delete the associated Instructor details object because of CASCADETYPE.ALL
        //retrieve the instructor
        Instructor tempInstructor = entityManager.find(Instructor.class,theId);
        //delete the instructor
        entityManager.remove(tempInstructor);
    }

    @Override
    public InstructorDetail findInstructorDetailById(int theId) {
        //this would also retrieve instructor because of default behavior of @OneToOne
        return entityManager.find(InstructorDetail.class,theId);
    }

    @Override
    @Transactional
    public void deleteInstructorDetailById(int theId) {
        InstructorDetail temp = entityManager.find(InstructorDetail.class,theId);
        //remove the bi-directional link
        //remove the associated object reference
        //we delete instructordetail we have to keep the foreign key there null
        temp.getInstructor().setInstructorDetail(null);

        entityManager.remove(temp);
    }
}
