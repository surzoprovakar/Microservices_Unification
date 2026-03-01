package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service14Config {

    @Bean(value = "14")
    public WebClient service14WebClient() {
        return WebClient.builder()
            .baseUrl("http://service14:8094/")
            .build();
    }

    @Bean
    public Service14Client service14Client(@Qualifier("14") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service14WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service14Client.class);
    }
}


