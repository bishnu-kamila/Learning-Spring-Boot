package org.example.basicsboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class BasicSBootApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(BasicSBootApplication.class, args);
        StudentReository studentReository = context.getBean(StudentReository.class);

// Insert Single data

        Student student = new Student();
        student.setId(1);
        student.setName("Centurion");
        student.setAddress("Jatni");
        student.setDept("Btech");

//        studentReository.save(student);


// Insert Multiple data at a time

        Student student1 = new Student();
        student1.setId(2);
        student1.setName("Rama");
        student1.setAddress("BBSR");
        student1.setDept("MCA");

        Student student2 = new Student();
        student2.setId(3);
        student2.setName("Hari");
        student2.setAddress("CTC");
        student2.setDept("BCA");

        Student student3 = new Student();
        student3.setId(4);
        student3.setName("Ramesh");
        student3.setAddress("Bhadrak");
        student3.setDept("MBA");

        ArrayList<Student> list = new ArrayList<>();
        list.add(student);
        list.add(student1);
        list.add(student2);
        list.add(student3);
//        studentReository.saveAll(list);//

// Read Data by Id
 //       Optional<Student> data = studentReository.findById(1);

   //     try {
     //       if(data.isPresent()){
     //           Student std = data.get();
     //           System.out.println(std);
     //       } else{
        //         System.out.println("Data not Available");
        //    }
     //   } catch (Exception e) {
     //       throw new RuntimeException(e);
     //   }





// Read all the data from table

        // List<Student> getAll = studentReository.findAll();

      ///  System.out.println(getAll);


    Optional<Student> getData = studentReository.findById(3);
    if(getData.isPresent()){
        Student s = getData.get();
        s.setName("Harihar Mahapatra");
        studentReository.save(s);
    }else throw new RuntimeException("Data not found");




    }
}
