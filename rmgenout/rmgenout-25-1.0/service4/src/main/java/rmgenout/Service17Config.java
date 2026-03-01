package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service17Config {

    @Bean(value = "17")
    public WebClient service17WebClient() {
        return WebClient.builder()
            .baseUrl("http://service17:8097/")
            .build();
    }

    @Bean
    public Service17Client service17Client(@Qualifier("17") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service17WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service17Client.class);
    }
}


