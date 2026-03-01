package modules.Service47.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
@Configuration
public class Service49Config {
    @Bean("49")
    public WebClient service49WebClient() {
        return WebClient.builder().baseUrl("http://service49:8129/").build();
    }

    @Bean
    public Service49Client service49Client(@Qualifier("49")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service49WebClient())).build();
        return httpServiceProxyFactory.createClient(Service49Client.class);
    }
}