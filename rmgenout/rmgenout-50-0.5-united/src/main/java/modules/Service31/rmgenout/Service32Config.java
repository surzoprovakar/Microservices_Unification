package modules.Service31.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service32ConfigFromService31")
public class Service32Config {
    @Bean("32FromService31")
    public WebClient service32WebClient() {
        return WebClient.builder().baseUrl("http://service32:8112/").build();
    }

    @Bean("service32ClientFromService31")
    public Service32Client service32Client(@Qualifier("32")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service32WebClient())).build();
        return httpServiceProxyFactory.createClient(Service32Client.class);
    }
}