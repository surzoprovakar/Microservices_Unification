package modules.Service13.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service45ConfigFromService13")
public class Service45Config {
    @Bean("45FromService13")
    public WebClient service45WebClient() {
        return WebClient.builder().baseUrl("http://service45:8125/").build();
    }

    @Bean("service45ClientFromService13")
    public Service45Client service45Client(@Qualifier("45")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service45WebClient())).build();
        return httpServiceProxyFactory.createClient(Service45Client.class);
    }
}