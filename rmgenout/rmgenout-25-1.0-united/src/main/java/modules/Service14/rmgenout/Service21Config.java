package modules.Service14.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service21ConfigFromService14")
public class Service21Config {
    @Bean("21FromService14")
    public WebClient service21WebClient() {
        return WebClient.builder().baseUrl("http://service21:8101/").build();
    }

    @Bean("service21ClientFromService14")
    public Service21Client service21Client(@Qualifier("21")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service21WebClient())).build();
        return httpServiceProxyFactory.createClient(Service21Client.class);
    }
}