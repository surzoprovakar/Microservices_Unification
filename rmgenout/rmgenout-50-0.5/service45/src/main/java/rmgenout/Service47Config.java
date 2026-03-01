package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service47Config {

    @Bean(value = "47")
    public WebClient service47WebClient() {
        return WebClient.builder()
            .baseUrl("http://service47:8127/")
            .build();
    }

    @Bean
    public Service47Client service47Client(@Qualifier("47") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service47WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service47Client.class);
    }
}


