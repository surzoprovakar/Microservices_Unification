package modules.Service11.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service18ConfigFromService11")
public class Service18Config {
    @Bean("18FromService11")
    public WebClient service18WebClient() {
        return WebClient.builder().baseUrl("http://service18:8098/").build();
    }

    @Bean("service18ClientFromService11")
    public Service18Client service18Client(@Qualifier("18")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service18WebClient())).build();
        return httpServiceProxyFactory.createClient(Service18Client.class);
    }
}