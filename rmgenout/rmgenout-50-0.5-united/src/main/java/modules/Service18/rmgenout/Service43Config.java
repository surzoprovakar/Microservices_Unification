package modules.Service18.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service43ConfigFromService18")
public class Service43Config {
    @Bean("43FromService18")
    public WebClient service43WebClient() {
        return WebClient.builder().baseUrl("http://service43:8123/").build();
    }

    @Bean("service43ClientFromService18")
    public Service43Client service43Client(@Qualifier("43")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service43WebClient())).build();
        return httpServiceProxyFactory.createClient(Service43Client.class);
    }
}