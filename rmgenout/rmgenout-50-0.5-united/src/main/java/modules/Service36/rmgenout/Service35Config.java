package modules.Service36.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service35ConfigFromService36")
public class Service35Config {
    @Bean("35FromService36")
    public WebClient service35WebClient() {
        return WebClient.builder().baseUrl("http://service35:8115/").build();
    }

    @Bean("service35ClientFromService36")
    public Service35Client service35Client(@Qualifier("35")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service35WebClient())).build();
        return httpServiceProxyFactory.createClient(Service35Client.class);
    }
}