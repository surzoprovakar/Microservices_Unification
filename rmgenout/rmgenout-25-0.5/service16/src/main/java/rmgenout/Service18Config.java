package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service18Config {

    @Bean(value = "18")
    public WebClient service18WebClient() {
        return WebClient.builder()
            .baseUrl("http://service18:8098/")
            .build();
    }

    @Bean
    public Service18Client service18Client(@Qualifier("18") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service18WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service18Client.class);
    }
}


