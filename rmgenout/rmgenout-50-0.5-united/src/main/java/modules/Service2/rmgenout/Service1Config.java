package modules.Service2.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration
public class Service1Config {
    @Bean("1")
    public WebClient service1WebClient() {
        return WebClient.builder().baseUrl("http://service1:8081/").build();
    }

    @Bean("service1ClientFromService2")
    public Service1Client service1Client(@Qualifier("1")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service1WebClient())).build();
        return httpServiceProxyFactory.createClient(Service1Client.class);
    }
}