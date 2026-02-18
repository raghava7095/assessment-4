package com.raghava.jpa;
// import com.raghava.jpa.service.StudentService;
// import com.raghava.jpa.service.CustomerService;
// import com.raghava.jpa.service.ProductService;
// import com.raghava.jpa.service.CourseService;
import com.raghava.jpa.service.PublisherService;
import com.raghava.jpa.util.JPAUtil;

public class App {
    public static void main(String[] args) {
        // StudentService studentService = new StudentService();
        // studentService.hi();
        // CustomerService customerService = new CustomerService();
        // customerService.hi();
        // ProductService productService = new ProductService();
        // productService.hi();
        // CourseService courseService = new CourseService();
        // courseService.hi();
        PublisherService publisherService = new PublisherService();
        publisherService.savePublisher();
        publisherService.displayPublisher(1L);
        JPAUtil.close();
    }
}
