package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.util.List;

public class MainApp {
   public static void main(String[] args) throws SQLException {
      AnnotationConfigApplicationContext context = 
            new AnnotationConfigApplicationContext(AppConfig.class);

      UserService userService = context.getBean(UserService.class);

      userService.add(new User("User1", "Lastname1", "user1@mail.ru", new Car("Audi", 6)));
      userService.add(new User("User2", "Lastname2", "user2@mail.ru", new Car("Mazda", 3)));
      userService.add(new User("User3", "Lastname3", "user3@mail.ru", new Car("Kia", 2)));
      userService.add(new User("User4", "Lastname4", "user4@mail.ru", new Car("BMW", 5)));
      userService.add(new User("User5", "Lastname5", "user5@mail.ru", new Car("Audi", 6)));

      List<User> users = userService.listUsers();
      for (User user : users) {
         System.out.println("Id = "+user.getId());
         System.out.println("First Name = "+user.getFirstName());
         System.out.println("Last Name = "+user.getLastName());
         System.out.println("Email = "+user.getEmail());
         System.out.println(user.getCar() != null ? user.getCar() : "Car: no car");
         System.out.println();
      }

      // Получаем User по model и series класса Car
      List<User> usersResult1 = userService.getUsersByCar("Audi", 6);
      for (User user: usersResult1) {
         System.out.println(user);
      }

      List<User> usersResult2 = userService.getUsersByCar("Audi", 3);
      for (User user: usersResult2) {
         System.out.println(user);
      }

      context.close();
   }
}
