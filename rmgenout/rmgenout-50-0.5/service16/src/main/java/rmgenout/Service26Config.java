package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service26Config {

    @Bean(value = "26")
    public WebClient service26WebClient() {
        return WebClient.builder()
            .baseUrl("http://service26:8106/")
            .build();
    }

    @Bean
    public Service26Client service26Client(@Qualifier("26") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service26WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service26Client.class);
    }
}


