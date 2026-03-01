package modules.Service19.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
@Configuration
public class Service27Config {
    @Bean("27")
    public WebClient service27WebClient() {
        return WebClient.builder().baseUrl("http://service27:8107/").build();
    }

    @Bean
    public Service27Client service27Client(@Qualifier("27")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service27WebClient())).build();
        return httpServiceProxyFactory.createClient(Service27Client.class);
    }
}