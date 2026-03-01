package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service8Config {

    @Bean(value = "8")
    public WebClient service8WebClient() {
        return WebClient.builder()
            .baseUrl("http://service8:8088/")
            .build();
    }

    @Bean
    public Service8Client service8Client(@Qualifier("8") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service8WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service8Client.class);
    }
}


