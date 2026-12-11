package org.example.graphql;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
public class UserResolver {

    // Имитация базы данных
    private final Map<String, User> users = Map.of(
            "U001", new User("U001", "Иван Иванов", "ivan@example.com", 25),
            "U002", new User("U002", "Мария Петрова", "maria@example.com", 30),
            "U003", new User("U003", "Алексей Смирнов", "alex@example.com", 22)
    );

    // Обработчик для получения одного пользователя
    @QueryMapping
    public User getUserById(@Argument String id) {
        return users.get(id);
    }

    // Обработчик для получения всех пользователей
    @QueryMapping
    public List<User> getAllUsers() {
        System.out.println("=== МЕТОД getAllUsers ВЫЗВАН ===");
        return new ArrayList<>(users.values());
    }
}
