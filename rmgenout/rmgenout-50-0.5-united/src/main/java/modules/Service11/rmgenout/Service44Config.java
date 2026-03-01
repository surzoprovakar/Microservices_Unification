package modules.Service11.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service44ConfigFromService11")
public class Service44Config {
    @Bean("44FromService11")
    public WebClient service44WebClient() {
        return WebClient.builder().baseUrl("http://service44:8124/").build();
    }

    @Bean("service44ClientFromService11")
    public Service44Client service44Client(@Qualifier("44")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service44WebClient())).build();
        return httpServiceProxyFactory.createClient(Service44Client.class);
    }
}