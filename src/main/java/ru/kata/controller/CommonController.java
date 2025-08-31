package ru.kata.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.kata.entity.User;
import ru.kata.service.UserService;

import java.util.List;

@Controller
public class CommonController {

    private final UserService userService;

    @Autowired
    public CommonController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String redirectToUsersTable(){
        return "redirect:/users-table";
    }

    @GetMapping("/users-table")
    public String getUsersTable(Model model) {
        List<User> users = userService.findAllUsers();
        model.addAttribute("users", users);
        return "users-table";
    }

    //region CRUD operations
    @PostMapping(value = "/add-user")
    public String addUser(@RequestParam(name = "first-name") String firstName,
                          @RequestParam(name = "last-name") String lastName,
                          @RequestParam int age) {

        userService.saveUser(firstName, lastName, age);
        return "redirect:/users-table";
    }

    @PostMapping(value = "/delete-user")
    public String deleteUser(@RequestParam int id) {
        userService.deleteUser(id);
        return "redirect:/users-table";
    }

    @RequestMapping(value = "/edit-user", method = RequestMethod.POST)
    public String editUser(@RequestParam int id,
                           @RequestParam(name = "first-name") String firstName,
                           @RequestParam(name = "last-name") String lastName,
                           @RequestParam int age) {

        userService.updateUser(id, firstName, lastName, age);
        return "redirect:/users-table";
    }
    //endregion
}
