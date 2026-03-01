package modules.Service14.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service6ConfigFromService14")
public class Service6Config {
    @Bean("6FromService14")
    public WebClient service6WebClient() {
        return WebClient.builder().baseUrl("http://service6:8086/").build();
    }

    @Bean("service6ClientFromService14")
    public Service6Client service6Client(@Qualifier("6")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service6WebClient())).build();
        return httpServiceProxyFactory.createClient(Service6Client.class);
    }
}