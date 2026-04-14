package com.api.hng.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.BufferingClientHttpRequestFactory;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.web.client.RestTemplate;

import java.net.http.HttpClient;
import java.time.Duration;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

@Configuration
public class ApplicationConfig {

    // Timeout constants (in milliseconds)
    @Value("${app.config.rest-template.connect-timeout}")
    private  long CONNECT_TIMEOUT; //5 seconds initially but is alterable in application.yaml file

    @Value("${app.config.rest-template.read-timeout}")
    private  long READ_TIMEOUT;     // 10 seconds but is alterable in application.yaml file

    @Bean(name = "restTemplate")
    public RestTemplate restTemplate() {
        return new RestTemplate(clientHttpRequestFactory());
    }

    private ClientHttpRequestFactory clientHttpRequestFactory() {

       /*
            we use httpclient to set connect timeout for RestTemplate since
            JdkClientHttpRequestFactory doesnt support direct connection timeout configuration
        */
       HttpClient httpClient = HttpClient.newBuilder()
               .connectTimeout(Duration.ofMillis(CONNECT_TIMEOUT))
               .build();

        JdkClientHttpRequestFactory factory = new JdkClientHttpRequestFactory(httpClient);
        
        factory.setReadTimeout(Duration.ofMillis(READ_TIMEOUT));

        //buffering client version is used to enable multiple reads for logging purpose
        return new BufferingClientHttpRequestFactory(factory);
    }
}
