package com.moviestorage.moviestorage.config;

import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI/Swagger 문서 메타데이터를 구성한다.
 */
@Configuration
@SecurityScheme(
        name = "cookieAuth",
        type = SecuritySchemeType.APIKEY,
        in = SecuritySchemeIn.COOKIE,
        paramName = "JSESSIONID"
)
public class OpenApiConfig {

    /**
     * 서비스 메타데이터가 포함된 OpenAPI 객체를 생성한다.
     *
     * @return OpenAPI 설정 객체
     */
    @Bean
    public OpenAPI moviestorageOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Movie Storage API")
                        .version("v1")
                        .description("Movie Storage 웹 애플리케이션의 인증, 사용자, 영상, 메시지 API 문서")
                        .contact(new Contact()
                                .name("Movie Storage Team")
                                .email("support@moviestorage.local"))
                        .license(new License()
                                .name("Internal Use")
                                .url("https://example.com/internal")));
    }
}

