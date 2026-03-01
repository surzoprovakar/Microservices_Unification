package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service11Config {

    @Bean(value = "11")
    public WebClient service11WebClient() {
        return WebClient.builder()
            .baseUrl("http://service11:8091/")
            .build();
    }

    @Bean
    public Service11Client service11Client(@Qualifier("11") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service11WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service11Client.class);
    }
}


