import java.util.Base64;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;


public class JwtValidator {
    static void main(String[] args) throws Exception {
        //Chave secreta usada para gerar e validar o token
        String secret = "MinhaChaveSuperSecreta";

        //JWT recebido, simulando o que vem de uma requisição
        String token = "";

        //Dividir o token em suas 3 partes
        String[] partesDoToken = token.split("\\.");
        String header = partesDoToken[0];
        String payload = partesDoToken[1];
        String signature = partesDoToken[2];

        //Recriar a assinatura com o mesmo segredo usado na criação
        String data = header + "." + payload;
        String recalcularSignature = hmacSha256(data, secret);

        //Comparar as duas assinaturas

        if (recalcularSignature.equals(signature)) {
            System.out.println("Token válido ninguém alterou o conteúdo");
        } else {
            System.out.println("Token inválido alguém alterou o conteúdo");
        }

        //Decodificar o payload para ler os dados do usuário
        String decodificarPayload = new String(Base64.getUrlEncoder().encode(payload.getBytes()));
        System.out.println("Dados contidos no payload : " + decodificarPayload);
    }

        //Método auxiliar que gera assinatura HMAC SHA-256
        private static String hmacSha256(String data, String secret) throws Exception{
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret.getBytes(), "HmacSHA256"));
            byte[] hash = mac.doFinal(data.getBytes());
            return Base64.getUrlEncoder().withoutPadding().encodeToString(hash);








        }





    }
