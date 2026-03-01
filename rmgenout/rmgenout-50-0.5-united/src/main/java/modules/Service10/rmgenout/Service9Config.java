package modules.Service10.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service9ConfigFromService10")
public class Service9Config {
    @Bean("9FromService10")
    public WebClient service9WebClient() {
        return WebClient.builder().baseUrl("http://service9:8089/").build();
    }

    @Bean("service9ClientFromService10")
    public Service9Client service9Client(@Qualifier("9")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service9WebClient())).build();
        return httpServiceProxyFactory.createClient(Service9Client.class);
    }
}