package modules.Service5.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service19ConfigFromService5")
public class Service19Config {
    @Bean("19FromService5")
    public WebClient service19WebClient() {
        return WebClient.builder().baseUrl("http://service19:8099/").build();
    }

    @Bean("service19ClientFromService5")
    public Service19Client service19Client(@Qualifier("19")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service19WebClient())).build();
        return httpServiceProxyFactory.createClient(Service19Client.class);
    }
}