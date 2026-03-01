package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service4Config {

    @Bean(value = "4")
    public WebClient service4WebClient() {
        return WebClient.builder()
            .baseUrl("http://service4:8084/")
            .build();
    }

    @Bean
    public Service4Client service4Client(@Qualifier("4") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service4WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service4Client.class);
    }
}


