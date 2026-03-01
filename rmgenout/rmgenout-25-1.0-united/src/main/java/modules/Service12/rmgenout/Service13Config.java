package modules.Service12.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service13ConfigFromService12")
public class Service13Config {
    @Bean("13FromService12")
    public WebClient service13WebClient() {
        return WebClient.builder().baseUrl("http://service13:8093/").build();
    }

    @Bean("service13ClientFromService12")
    public Service13Client service13Client(@Qualifier("13")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service13WebClient())).build();
        return httpServiceProxyFactory.createClient(Service13Client.class);
    }
}