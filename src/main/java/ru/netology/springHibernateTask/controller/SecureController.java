package ru.netology.springHibernateTask.controller;

import jakarta.annotation.security.RolesAllowed;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/secure-data")
public class SecureController {

    @Secured("ROLE_READ")
    @GetMapping("/read-only")
    public String getReadOnlyData() {
        return "Это данные, доступные только для чтения (ROLE_READ)";
    }

    @RolesAllowed("WRITE")
    @GetMapping("/write-only")
    public String getWriteOnlyData() {
        return "Это данные, доступные только для записи (ROLE_WRITE)";
    }

    @PreAuthorize("hasAnyRole('WRITE', 'DELETE')")
    @GetMapping("/write-or-delete")
    public String getWriteOrDeleteData() {
        return "Это данные, доступные для записи или удаления (ROLE_WRITE или ROLE_DELETE)";
    }

    @GetMapping("/my-data")
    @PreAuthorize("#username == authentication.name")
    public String getMyData(@RequestParam String username) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return String.format("Привет, %s! Это твои личные данные. Аутентифицированный пользователь: %s",
                username, authentication.getName());
    }
}