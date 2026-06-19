package com.pragma;

import com.pragma.controller.UserController;
import com.pragma.security.JwtTokenUtil;
import com.pragma.service.UserService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @MockBean
    private JwtTokenUtil jwtTokenUtil;

    @Test
    public void testLogin() throws Exception {
        Mockito.when(userService.findByUsername("user1")).thenReturn(new com.pragma.model.User("user1", "password1"));
        Mockito.when(jwtTokenUtil.generateToken("user1")).thenReturn("token");
        mockMvc.perform(post("/api/users/login").param("username", "user1").param("password", "password1"))
           .andExpect(status().isOk());
    }
}