package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service12Config {

    @Bean(value = "12")
    public WebClient service12WebClient() {
        return WebClient.builder()
            .baseUrl("http://service12:8092/")
            .build();
    }

    @Bean
    public Service12Client service12Client(@Qualifier("12") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service12WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service12Client.class);
    }
}


