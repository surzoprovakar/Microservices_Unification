package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service22Config {

    @Bean(value = "22")
    public WebClient service22WebClient() {
        return WebClient.builder()
            .baseUrl("http://service22:8102/")
            .build();
    }

    @Bean
    public Service22Client service22Client(@Qualifier("22") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service22WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service22Client.class);
    }
}


