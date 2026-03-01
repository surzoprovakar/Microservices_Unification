package modules.Service17.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service30ConfigFromService17")
public class Service30Config {
    @Bean("30FromService17")
    public WebClient service30WebClient() {
        return WebClient.builder().baseUrl("http://service30:8110/").build();
    }

    @Bean("service30ClientFromService17")
    public Service30Client service30Client(@Qualifier("30")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service30WebClient())).build();
        return httpServiceProxyFactory.createClient(Service30Client.class);
    }
}