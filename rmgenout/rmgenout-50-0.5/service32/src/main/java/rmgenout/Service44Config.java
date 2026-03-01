package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service44Config {

    @Bean(value = "44")
    public WebClient service44WebClient() {
        return WebClient.builder()
            .baseUrl("http://service44:8124/")
            .build();
    }

    @Bean
    public Service44Client service44Client(@Qualifier("44") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service44WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service44Client.class);
    }
}


