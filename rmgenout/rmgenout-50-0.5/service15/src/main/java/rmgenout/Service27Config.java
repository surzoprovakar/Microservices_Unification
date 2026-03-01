package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service27Config {

    @Bean(value = "27")
    public WebClient service27WebClient() {
        return WebClient.builder()
            .baseUrl("http://service27:8107/")
            .build();
    }

    @Bean
    public Service27Client service27Client(@Qualifier("27") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service27WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service27Client.class);
    }
}


