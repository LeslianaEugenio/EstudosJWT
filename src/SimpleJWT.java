import java.util.Base64;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class SimpleJWT {
    static void main(String[] args) throws Exception {
        //HEADER
        String header = "{\"alg\":\"HS256\", \"typ\":\"JWT\"}";
        String codificarHeader = Base64.getUrlEncoder().withoutPadding().encodeToString(header.getBytes());

        //PAYLOAD
        String payload = "{\"sub\":\"1234567890\" , \"nome\":\"Lesliana\",\"role\":\"Admin\"}";
        String codificarPayload = Base64.getUrlEncoder().withoutPadding().encodeToString(payload.getBytes());

        //SECREt (Segredo, que faz com que o token nao pode ser mudado sem descobrir ele o segredo)
        String secret = "MinhaChaveSuperSecreta";

        //SIGNATURE
        String data = codificarHeader + "." + codificarPayload;
        Mac hmac = Mac.getInstance("HmacSHA256");
        hmac.init(new SecretKeySpec(secret.getBytes(), "HmacSHA256"));
        String signature = Base64.getUrlEncoder().withoutPadding().encodeToString(hmac.doFinal(data.getBytes()));

        //TOKEN FINAL
        String jwt = codificarHeader + "."  + codificarPayload + "." + signature;
        System.out.println("Token JWT gerado: " + jwt);


    }
}
