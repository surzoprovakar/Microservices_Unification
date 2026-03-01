package modules.Service11.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
@Configuration
public class Service28Config {
    @Bean("28")
    public WebClient service28WebClient() {
        return WebClient.builder().baseUrl("http://service28:8108/").build();
    }

    @Bean
    public Service28Client service28Client(@Qualifier("28")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service28WebClient())).build();
        return httpServiceProxyFactory.createClient(Service28Client.class);
    }
}