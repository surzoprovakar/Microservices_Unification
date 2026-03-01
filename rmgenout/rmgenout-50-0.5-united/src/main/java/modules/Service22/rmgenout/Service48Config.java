package modules.Service22.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service48ConfigFromService22")
public class Service48Config {
    @Bean("48FromService22")
    public WebClient service48WebClient() {
        return WebClient.builder().baseUrl("http://service48:8128/").build();
    }

    @Bean("service48ClientFromService22")
    public Service48Client service48Client(@Qualifier("48")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service48WebClient())).build();
        return httpServiceProxyFactory.createClient(Service48Client.class);
    }
}