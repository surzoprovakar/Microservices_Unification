package modules.Service10.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service14ConfigFromService10")
public class Service14Config {
    @Bean("14FromService10")
    public WebClient service14WebClient() {
        return WebClient.builder().baseUrl("http://service14:8094/").build();
    }

    @Bean("service14ClientFromService10")
    public Service14Client service14Client(@Qualifier("14")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service14WebClient())).build();
        return httpServiceProxyFactory.createClient(Service14Client.class);
    }
}