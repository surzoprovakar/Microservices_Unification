package rmgenout;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class Service20Config {

    @Bean(value = "20")
    public WebClient service20WebClient() {
        return WebClient.builder()
            .baseUrl("http://service20:8100/")
            .build();
    }

    @Bean
    public Service20Client service20Client(@Qualifier("20") WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory
            .builder(WebClientAdapter.forClient(service20WebClient()))
            .build();
        return httpServiceProxyFactory.createClient(Service20Client.class);
    }
}


