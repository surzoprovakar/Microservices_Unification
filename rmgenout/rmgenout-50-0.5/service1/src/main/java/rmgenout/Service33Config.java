package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service33Config {

    @Bean(value = "33")
    public WebClient service33WebClient() {
        return WebClient.builder()
            .baseUrl("http://service33:8113/")
            .build();
    }

    @Bean
    public Service33Client service33Client(@Qualifier("33") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service33WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service33Client.class);
    }
}


