package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service37Config {

    @Bean(value = "37")
    public WebClient service37WebClient() {
        return WebClient.builder()
            .baseUrl("http://service37:8117/")
            .build();
    }

    @Bean
    public Service37Client service37Client(@Qualifier("37") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service37WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service37Client.class);
    }
}


