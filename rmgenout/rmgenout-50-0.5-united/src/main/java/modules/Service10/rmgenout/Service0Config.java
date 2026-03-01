package modules.Service10.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service0ConfigFromService10")
public class Service0Config {
    @Bean("0FromService10")
    public WebClient service0WebClient() {
        return WebClient.builder().baseUrl("http://service0:8080/").build();
    }

    @Bean("service0ClientFromService10")
    public Service0Client service0Client(@Qualifier("0")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service0WebClient())).build();
        return httpServiceProxyFactory.createClient(Service0Client.class);
    }
}