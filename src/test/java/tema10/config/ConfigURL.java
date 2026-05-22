package tema10.config;

public class ConfigURL {
    // labels
    public static final String FAKE_STORE_API_DOMAIN = "https://fakestoreapi.com";
    public static final String DUMMY_DDMAIN= "https://dummyjson.com";
    public static final String HTTP_BIN_DOMAIN = "https://httpbin.org";

    // endpoints

    // https://fakestoreapi.com/products/
    // https://fakestoreapi.com/products?id=1
    public static final String FAKE_STORE_PRODUCTS_ENDPOINT = FAKE_STORE_API_DOMAIN + "/products";

    // https://dummyjson.com/products?limit=5
    // https://dummyjson.com/products/search?q=phone
    public static final String DUMMY_Products_ENDPOINT = DUMMY_DDMAIN + "/products";
    public static final String DUMMY_Products_Search_ENDPOINT = DUMMY_Products_ENDPOINT + "/search";
    // https://dummyjson.com/auth/login
    // https://dummyjson.com/auth/me
    public static final String DUMMY_Auth_Login_ENDPOINT = DUMMY_DDMAIN + "/auth/login";
    public static final String DUMMY_Auth_me_ENDPOINT = DUMMY_DDMAIN + "/auth/me";

    // https://httpbin.org/headers
    // https://httpbin.org/basic-auth/user/passwd
    public static final String HTTP_BIN_HEADERS_ENDPOINT = HTTP_BIN_DOMAIN + "/headers";
    public static final String HTTP_BIN_Basic_Auth_ENDPOINT = HTTP_BIN_DOMAIN + "/basic-auth/user/passwd";
}