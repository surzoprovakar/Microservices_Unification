package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service46Config {

    @Bean(value = "46")
    public WebClient service46WebClient() {
        return WebClient.builder()
            .baseUrl("http://service46:8126/")
            .build();
    }

    @Bean
    public Service46Client service46Client(@Qualifier("46") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service46WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service46Client.class);
    }
}


