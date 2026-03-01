package modules.Service19.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
@Configuration
public class Service31Config {
    @Bean("31")
    public WebClient service31WebClient() {
        return WebClient.builder().baseUrl("http://service31:8111/").build();
    }

    @Bean
    public Service31Client service31Client(@Qualifier("31")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service31WebClient())).build();
        return httpServiceProxyFactory.createClient(Service31Client.class);
    }
}