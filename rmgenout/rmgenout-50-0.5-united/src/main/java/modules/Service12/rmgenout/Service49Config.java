package modules.Service12.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service49ConfigFromService12")
public class Service49Config {
    @Bean("49FromService12")
    public WebClient service49WebClient() {
        return WebClient.builder().baseUrl("http://service49:8129/").build();
    }

    @Bean("service49ClientFromService12")
    public Service49Client service49Client(@Qualifier("49")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service49WebClient())).build();
        return httpServiceProxyFactory.createClient(Service49Client.class);
    }
}