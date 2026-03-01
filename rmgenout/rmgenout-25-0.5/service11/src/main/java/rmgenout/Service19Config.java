package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service19Config {

    @Bean(value = "19")
    public WebClient service19WebClient() {
        return WebClient.builder()
            .baseUrl("http://service19:8099/")
            .build();
    }

    @Bean
    public Service19Client service19Client(@Qualifier("19") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service19WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service19Client.class);
    }
}


