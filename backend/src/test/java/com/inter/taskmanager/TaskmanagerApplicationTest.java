package com.inter.taskmanager;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.runner.WebApplicationContextRunner;
import org.springframework.boot.autoconfigure.jackson.JacksonAutoConfiguration;
import org.springframework.boot.autoconfigure.web.servlet.WebMvcAutoConfiguration;

import com.inter.taskmanager.api.HealthController;

class TaskmanagerApplicationTest {

	private final WebApplicationContextRunner contextRunner = new WebApplicationContextRunner()
			.withUserConfiguration(HealthController.class)
			.withConfiguration(org.springframework.boot.autoconfigure.AutoConfigurations.of(
					JacksonAutoConfiguration.class,
					WebMvcAutoConfiguration.class));

	@Test
	void healthControllerLoadsWithoutDatabase() {
		contextRunner.run(context -> org.assertj.core.api.Assertions.assertThat(context)
				.hasSingleBean(HealthController.class));
	}

}
