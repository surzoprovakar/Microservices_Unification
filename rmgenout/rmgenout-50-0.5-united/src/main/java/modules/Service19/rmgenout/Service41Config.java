package modules.Service19.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service41ConfigFromService19")
public class Service41Config {
    @Bean("41FromService19")
    public WebClient service41WebClient() {
        return WebClient.builder().baseUrl("http://service41:8121/").build();
    }

    @Bean("service41ClientFromService19")
    public Service41Client service41Client(@Qualifier("41")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service41WebClient())).build();
        return httpServiceProxyFactory.createClient(Service41Client.class);
    }
}