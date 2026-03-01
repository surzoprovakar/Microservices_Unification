package modules.Service14.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service25ConfigFromService14")
public class Service25Config {
    @Bean("25FromService14")
    public WebClient service25WebClient() {
        return WebClient.builder().baseUrl("http://service25:8105/").build();
    }

    @Bean("service25ClientFromService14")
    public Service25Client service25Client(@Qualifier("25")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service25WebClient())).build();
        return httpServiceProxyFactory.createClient(Service25Client.class);
    }
}