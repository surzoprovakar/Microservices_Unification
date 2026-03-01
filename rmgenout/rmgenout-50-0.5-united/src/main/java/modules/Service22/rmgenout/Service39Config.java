package modules.Service22.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service39ConfigFromService22")
public class Service39Config {
    @Bean("39FromService22")
    public WebClient service39WebClient() {
        return WebClient.builder().baseUrl("http://service39:8119/").build();
    }

    @Bean("service39ClientFromService22")
    public Service39Client service39Client(@Qualifier("39")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service39WebClient())).build();
        return httpServiceProxyFactory.createClient(Service39Client.class);
    }
}