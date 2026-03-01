package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service21Config {

    @Bean(value = "21")
    public WebClient service21WebClient() {
        return WebClient.builder()
            .baseUrl("http://service21:8101/")
            .build();
    }

    @Bean
    public Service21Client service21Client(@Qualifier("21") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service21WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service21Client.class);
    }
}


