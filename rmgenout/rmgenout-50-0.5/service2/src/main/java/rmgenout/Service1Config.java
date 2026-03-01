package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service1Config {

    @Bean(value = "1")
    public WebClient service1WebClient() {
        return WebClient.builder()
            .baseUrl("http://service1:8081/")
            .build();
    }

    @Bean
    public Service1Client service1Client(@Qualifier("1") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service1WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service1Client.class);
    }
}


