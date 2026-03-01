package modules.Service14.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service29ConfigFromService14")
public class Service29Config {
    @Bean("29FromService14")
    public WebClient service29WebClient() {
        return WebClient.builder().baseUrl("http://service29:8109/").build();
    }

    @Bean("service29ClientFromService14")
    public Service29Client service29Client(@Qualifier("29")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service29WebClient())).build();
        return httpServiceProxyFactory.createClient(Service29Client.class);
    }
}