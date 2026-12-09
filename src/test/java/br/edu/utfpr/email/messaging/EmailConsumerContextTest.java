package br.edu.utfpr.email.messaging;

import br.edu.utfpr.email.config.JacksonConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

import static org.assertj.core.api.Assertions.assertThat;

class EmailConsumerContextTest {

    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withUserConfiguration(JacksonConfig.class, EmailConsumer.class);

    @Test
    void registersObjectMapperAndInjectsItIntoConsumer() {
        contextRunner.run(context -> {
            assertThat(context).hasSingleBean(ObjectMapper.class);
            assertThat(context).hasSingleBean(EmailConsumer.class);
        });
    }
}
