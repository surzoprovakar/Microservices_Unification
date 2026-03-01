package modules.Service2.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service3ConfigFromService2")
public class Service3Config {
    @Bean("3FromService2")
    public WebClient service3WebClient() {
        return WebClient.builder().baseUrl("http://service3:8083/").build();
    }

    @Bean("service3ClientFromService2")
    public Service3Client service3Client(@Qualifier("3")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service3WebClient())).build();
        return httpServiceProxyFactory.createClient(Service3Client.class);
    }
}