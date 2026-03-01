package modules.Service11.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service12ConfigFromService11")
public class Service12Config {
    @Bean("12FromService11")
    public WebClient service12WebClient() {
        return WebClient.builder().baseUrl("http://service12:8092/").build();
    }

    @Bean("service12ClientFromService11")
    public Service12Client service12Client(@Qualifier("12")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service12WebClient())).build();
        return httpServiceProxyFactory.createClient(Service12Client.class);
    }
}