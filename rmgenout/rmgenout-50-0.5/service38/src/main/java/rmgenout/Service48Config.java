package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service48Config {

    @Bean(value = "48")
    public WebClient service48WebClient() {
        return WebClient.builder()
            .baseUrl("http://service48:8128/")
            .build();
    }

    @Bean
    public Service48Client service48Client(@Qualifier("48") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service48WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service48Client.class);
    }
}


