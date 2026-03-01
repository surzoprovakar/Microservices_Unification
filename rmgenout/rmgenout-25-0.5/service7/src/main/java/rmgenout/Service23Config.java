package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service23Config {

    @Bean(value = "23")
    public WebClient service23WebClient() {
        return WebClient.builder()
            .baseUrl("http://service23:8103/")
            .build();
    }

    @Bean
    public Service23Client service23Client(@Qualifier("23") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service23WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service23Client.class);
    }
}


