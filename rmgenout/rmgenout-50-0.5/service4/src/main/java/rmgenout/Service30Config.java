package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service30Config {

    @Bean(value = "30")
    public WebClient service30WebClient() {
        return WebClient.builder()
            .baseUrl("http://service30:8110/")
            .build();
    }

    @Bean
    public Service30Client service30Client(@Qualifier("30") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service30WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service30Client.class);
    }
}


