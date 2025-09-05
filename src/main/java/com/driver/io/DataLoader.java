package com.driver.io;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

import com.driver.io.entity.UserEntity;
import com.driver.io.entity.FoodEntity;
import com.driver.io.entity.OrderEntity;
import com.driver.io.repository.UserRepository;
import com.driver.io.repository.FoodRepository;
import com.driver.io.repository.OrderRepository;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FoodRepository foodRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public void run(String... args) throws Exception {

        // --- USERS ---
        if (userRepository.count() == 0) {  // avoid duplicate insertions
            UserEntity user1 = new UserEntity();
            user1.setUserId("u1");
            user1.setFirstName("John");
            user1.setLastName("Doe");
            user1.setEmail("john@example.com");

            UserEntity user2 = new UserEntity();
            user2.setUserId("u2");
            user2.setFirstName("Jane");
            user2.setLastName("Smith");
            user2.setEmail("jane@example.com");

            userRepository.save(user1);
            userRepository.save(user2);
        }

        // --- FOODS ---
        if (foodRepository.count() == 0) {
            FoodEntity food1 = new FoodEntity();
            food1.setFoodId("f1");
            food1.setFoodName("Pizza");
            food1.setFoodPrice(250);
            food1.setFoodCategory("Italian");

            FoodEntity food2 = new FoodEntity();
            food2.setFoodId("f2");
            food2.setFoodName("Burger");
            food2.setFoodPrice(150);
            food2.setFoodCategory("Fast Food");

            FoodEntity food3 = new FoodEntity();
            food3.setFoodId("f3");
            food3.setFoodName("Pasta");
            food3.setFoodPrice(200);
            food3.setFoodCategory("Italian");

            FoodEntity food4 = new FoodEntity();
            food4.setFoodId("f4");
            food4.setFoodName("Biryani");
            food4.setFoodPrice(300);
            food4.setFoodCategory("Indian");

            foodRepository.save(food1);
            foodRepository.save(food2);
            foodRepository.save(food3);
            foodRepository.save(food4);
        }

        // --- ORDERS ---
        if (orderRepository.count() == 0) {
            OrderEntity order1 = new OrderEntity();
            order1.setOrderId("o1");
            order1.setUserId("u1");
            order1.setItems("f1"); // simple example
            order1.setCost(250);
            order1.setStatus(true);

            OrderEntity order2 = new OrderEntity();
            order2.setOrderId("o2");
            order2.setUserId("u2");
            order2.setItems("f2");
            order2.setCost(150);
            order2.setStatus(true);

            orderRepository.save(order1);
            orderRepository.save(order2);
        }

        System.out.println("Sample data loaded successfully!");
    }
}
