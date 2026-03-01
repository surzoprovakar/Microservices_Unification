package modules.Service29.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service33ConfigFromService29")
public class Service33Config {
    @Bean("33FromService29")
    public WebClient service33WebClient() {
        return WebClient.builder().baseUrl("http://service33:8113/").build();
    }

    @Bean("service33ClientFromService29")
    public Service33Client service33Client(@Qualifier("33")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service33WebClient())).build();
        return httpServiceProxyFactory.createClient(Service33Client.class);
    }
}