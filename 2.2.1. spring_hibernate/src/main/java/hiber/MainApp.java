package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.CarService;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.util.List;

public class MainApp {
   public static void main(String[] args) throws SQLException {
      AnnotationConfigApplicationContext context = 
            new AnnotationConfigApplicationContext(AppConfig.class);

      UserService userService = context.getBean(UserService.class);
      CarService carService = context.getBean(CarService.class);

      User user1 = new User("User1", "Lastname1", "user1@mail.ru");
      User user2 = new User("User2", "Lastname2", "user2@mail.ru");
      User user3 = new User("User3", "Lastname3", "user3@mail.ru");
      User user4 = new User("User4", "Lastname4", "user4@mail.ru");
      User user5 = new User("User5", "Lastname5", "user5@mail.ru");

      userService.add(user1);
      userService.add(user2);
      userService.add(user3);
      userService.add(user4);
      userService.add(user5);

      Car car1 = new Car("Audi", 6);
      Car car2 = new Car("Mazda", 3);
      Car car3 = new Car("Kia", 2);
      Car car4 = new Car("BMW", 5);
      Car car5 = new Car("Audi", 6);

      carService.add(car1);
      carService.add(car2);
      carService.add(car3);
      carService.add(car4);
      carService.add(car5);

      List<User> users = userService.listUsers();
      for (User user : users) {
         System.out.println("Id = "+user.getId());
         System.out.println("First Name = "+user.getFirstName());
         System.out.println("Last Name = "+user.getLastName());
         System.out.println("Email = "+user.getEmail());
         System.out.println();
      }

      List<Car> cars = carService.listCars();
      for (Car car : cars) {
         System.out.println("Id = "+car.getId());
         System.out.println("Model = "+car.getModel());
         System.out.println("Series = "+car.getSeries());
         System.out.println();
      }


      // Назначаем каждому user машину car
      int count = Math.min(cars.size(), users.size());
      for (int i = 0; i < count; i++) {
         users.get(i).setCar(cars.get(i));
         userService.update(users.get(i));
      }

      System.out.println();

      System.out.println("Get user by model and series");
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
