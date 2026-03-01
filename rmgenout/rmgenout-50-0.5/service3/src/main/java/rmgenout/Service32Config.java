package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service32Config {

    @Bean(value = "32")
    public WebClient service32WebClient() {
        return WebClient.builder()
            .baseUrl("http://service32:8112/")
            .build();
    }

    @Bean
    public Service32Client service32Client(@Qualifier("32") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service32WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service32Client.class);
    }
}


