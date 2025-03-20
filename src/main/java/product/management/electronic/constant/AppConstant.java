package product.management.electronic.constant;

import java.util.regex.Pattern;

public class AppConstant {
    private AppConstant() {
    }
    public static final String[] WHITE_LIST_URL = {
            "/api/v1/auth/**", "/v2/api-docs", "/v3/api-docs",
            "/v3/api-docs/**", "/swagger-resources", "/swagger-resources/**", "/configuration/ui",
            "/configuration/security", "/swagger-ui/**", "/webjars/**", "/swagger-ui.html", "/api/auth/**",
            "/api/test/**", "/authenticate", "/api/v1/auth/login", "/api/v1/auth/register",

            //haven't done it yet default all
            "/statistics",
            "/categories/**",
            "/orders/**",
            "/users/**",
            "/products/**"
    };
}
