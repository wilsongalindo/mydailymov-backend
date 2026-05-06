package com.mydailymov;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.test.context.ActiveProfiles;

@Disabled
@SpringBootTest
class MydailymovBackendApplicationTests {

	@MockBean
	private AuthenticationManager authenticationManager;

}
