package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service39Config {

    @Bean(value = "39")
    public WebClient service39WebClient() {
        return WebClient.builder()
            .baseUrl("http://service39:8119/")
            .build();
    }

    @Bean
    public Service39Client service39Client(@Qualifier("39") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service39WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service39Client.class);
    }
}


