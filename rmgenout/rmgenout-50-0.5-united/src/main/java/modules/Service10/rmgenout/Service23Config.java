package modules.Service10.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service23ConfigFromService10")
public class Service23Config {
    @Bean("23FromService10")
    public WebClient service23WebClient() {
        return WebClient.builder().baseUrl("http://service23:8103/").build();
    }

    @Bean("service23ClientFromService10")
    public Service23Client service23Client(@Qualifier("23")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service23WebClient())).build();
        return httpServiceProxyFactory.createClient(Service23Client.class);
    }
}