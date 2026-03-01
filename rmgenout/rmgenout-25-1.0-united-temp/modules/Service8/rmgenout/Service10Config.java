package modules.Service8.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
@Configuration
public class Service10Config {
    @Bean("10")
    public WebClient service10WebClient() {
        return WebClient.builder().baseUrl("http://service10:8090/").build();
    }

    @Bean
    public Service10Client service10Client(@Qualifier("10")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service10WebClient())).build();
        return httpServiceProxyFactory.createClient(Service10Client.class);
    }
}