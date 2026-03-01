package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service43Config {

    @Bean(value = "43")
    public WebClient service43WebClient() {
        return WebClient.builder()
            .baseUrl("http://service43:8123/")
            .build();
    }

    @Bean
    public Service43Client service43Client(@Qualifier("43") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service43WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service43Client.class);
    }
}


