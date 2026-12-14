package ar.edu.ipm.tareas;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(properties = {
		"app.jwt.secret=test-secret-de-al-menos-32-caracteres-xx",
		"app.cors.origin=http://localhost:5173" })
@ActiveProfiles("dev")
class TaskAppTests {

	@Test
	void contextLoads() {
	}

}
