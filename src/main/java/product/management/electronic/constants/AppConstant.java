package product.management.electronic.constants;

public class AppConstant {
    public static final String[] WHITE_LIST_URL = {
            "/api/v1/auth/**", "/v2/api-docs", "/v3/api-docs",
            "/v3/api-docs/**", "/swagger-resources", "/swagger-resources/**", "/configuration/ui",
            "/configuration/security", "/swagger-ui/**", "/webjars/**", "/swagger-ui.html", "/api/auth/**",
            "/api/test/**", "/authenticate", "/api/v1/auth/login", "/api/v1/auth/register","/api/user/forgotPassword",
            "/api/categories/getAllCategories","/api/categories/getCategoriesByType/**"
            "/api/categories/getAllCategories","/api/categories/getCategoriesByType/**",
            "/api/products/getAllProducts"

    };
    public static final String[] WHITE_LIST_URL_USER={
            "/api/user/changePassword",
    };
    public static final String[] WHITE_LIST_URL_ADMIN={
            "/api/user/changePassword",
    };
    private AppConstant() {
    }
}
