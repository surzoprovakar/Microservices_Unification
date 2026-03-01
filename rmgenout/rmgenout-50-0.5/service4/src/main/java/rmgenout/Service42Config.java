package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service42Config {

    @Bean(value = "42")
    public WebClient service42WebClient() {
        return WebClient.builder()
            .baseUrl("http://service42:8122/")
            .build();
    }

    @Bean
    public Service42Client service42Client(@Qualifier("42") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service42WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service42Client.class);
    }
}


