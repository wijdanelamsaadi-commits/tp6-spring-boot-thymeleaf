package com.example.tp6;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("dev")
class Tp6SpringBootThymeleafApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void aGetRequestCannotDeleteStudents() throws Exception {
		mockMvc.perform(get("/students/delete/1"))
				.andExpect(status().isMethodNotAllowed());
	}

}
