package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service34Config {

    @Bean(value = "34")
    public WebClient service34WebClient() {
        return WebClient.builder()
            .baseUrl("http://service34:8114/")
            .build();
    }

    @Bean
    public Service34Client service34Client(@Qualifier("34") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service34WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service34Client.class);
    }
}


