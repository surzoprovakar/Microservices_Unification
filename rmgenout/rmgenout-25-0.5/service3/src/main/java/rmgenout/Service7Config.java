package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service7Config {

    @Bean(value = "7")
    public WebClient service7WebClient() {
        return WebClient.builder()
            .baseUrl("http://service7:8087/")
            .build();
    }

    @Bean
    public Service7Client service7Client(@Qualifier("7") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service7WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service7Client.class);
    }
}


