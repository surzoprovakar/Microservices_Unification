package modules.Service12.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service40ConfigFromService12")
public class Service40Config {
    @Bean("40FromService12")
    public WebClient service40WebClient() {
        return WebClient.builder().baseUrl("http://service40:8120/").build();
    }

    @Bean("service40ClientFromService12")
    public Service40Client service40Client(@Qualifier("40")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service40WebClient())).build();
        return httpServiceProxyFactory.createClient(Service40Client.class);
    }
}