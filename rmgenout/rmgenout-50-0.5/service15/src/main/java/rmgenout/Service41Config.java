package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service41Config {

    @Bean(value = "41")
    public WebClient service41WebClient() {
        return WebClient.builder()
            .baseUrl("http://service41:8121/")
            .build();
    }

    @Bean
    public Service41Client service41Client(@Qualifier("41") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service41WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service41Client.class);
    }
}


