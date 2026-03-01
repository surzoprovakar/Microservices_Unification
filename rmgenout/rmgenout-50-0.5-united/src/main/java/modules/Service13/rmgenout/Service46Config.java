package modules.Service13.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service46ConfigFromService13")
public class Service46Config {
    @Bean("46FromService13")
    public WebClient service46WebClient() {
        return WebClient.builder().baseUrl("http://service46:8126/").build();
    }

    @Bean("service46ClientFromService13")
    public Service46Client service46Client(@Qualifier("46")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service46WebClient())).build();
        return httpServiceProxyFactory.createClient(Service46Client.class);
    }
}