package modules.Service12.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service42ConfigFromService12")
public class Service42Config {
    @Bean("42FromService12")
    public WebClient service42WebClient() {
        return WebClient.builder().baseUrl("http://service42:8122/").build();
    }

    @Bean("service42ClientFromService12")
    public Service42Client service42Client(@Qualifier("42")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service42WebClient())).build();
        return httpServiceProxyFactory.createClient(Service42Client.class);
    }
}