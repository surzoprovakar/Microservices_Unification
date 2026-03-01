package modules.Service18.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service16ConfigFromService18")
public class Service16Config {
    @Bean("16FromService18")
    public WebClient service16WebClient() {
        return WebClient.builder().baseUrl("http://service16:8096/").build();
    }

    @Bean("service16ClientFromService18")
    public Service16Client service16Client(@Qualifier("16")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service16WebClient())).build();
        return httpServiceProxyFactory.createClient(Service16Client.class);
    }
}