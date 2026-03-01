package modules.Service15.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service31ConfigFromService15")
public class Service31Config {
    @Bean("31FromService15")
    public WebClient service31WebClient() {
        return WebClient.builder().baseUrl("http://service31:8111/").build();
    }

    @Bean("service31ClientFromService15")
    public Service31Client service31Client(@Qualifier("31")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service31WebClient())).build();
        return httpServiceProxyFactory.createClient(Service31Client.class);
    }
}