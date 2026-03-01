package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service38Config {

    @Bean(value = "38")
    public WebClient service38WebClient() {
        return WebClient.builder()
            .baseUrl("http://service38:8118/")
            .build();
    }

    @Bean
    public Service38Client service38Client(@Qualifier("38") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service38WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service38Client.class);
    }
}


