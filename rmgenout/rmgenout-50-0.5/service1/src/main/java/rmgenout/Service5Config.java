package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service5Config {

    @Bean(value = "5")
    public WebClient service5WebClient() {
        return WebClient.builder()
            .baseUrl("http://service5:8085/")
            .build();
    }

    @Bean
    public Service5Client service5Client(@Qualifier("5") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service5WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service5Client.class);
    }
}


