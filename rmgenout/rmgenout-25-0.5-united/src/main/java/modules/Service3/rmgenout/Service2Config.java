package modules.Service3.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service2ConfigFromService3")
public class Service2Config {
    @Bean("2FromService3")
    public WebClient service2WebClient() {
        return WebClient.builder().baseUrl("http://service2:8082/").build();
    }

    @Bean("service2ClientFromService3")
    public Service2Client service2Client(@Qualifier("2")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service2WebClient())).build();
        return httpServiceProxyFactory.createClient(Service2Client.class);
    }
}