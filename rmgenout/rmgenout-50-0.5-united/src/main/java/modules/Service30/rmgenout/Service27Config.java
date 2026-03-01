package modules.Service30.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service27ConfigFromService30")
public class Service27Config {
    @Bean("27FromService30")
    public WebClient service27WebClient() {
        return WebClient.builder().baseUrl("http://service27:8107/").build();
    }

    @Bean("service27ClientFromService30")
    public Service27Client service27Client(@Qualifier("27")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service27WebClient())).build();
        return httpServiceProxyFactory.createClient(Service27Client.class);
    }
}