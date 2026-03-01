package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service24Config {

    @Bean(value = "24")
    public WebClient service24WebClient() {
        return WebClient.builder()
            .baseUrl("http://service24:8104/")
            .build();
    }

    @Bean
    public Service24Client service24Client(@Qualifier("24") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service24WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service24Client.class);
    }
}


