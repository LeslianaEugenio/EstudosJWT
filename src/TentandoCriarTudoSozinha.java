import java.util.Base64;
import javax.crypto.spec.SecretKeySpec;
import javax.crypto.Mac;


/*
Vou fazer um README aqui mesmo porque não quero esperar...
README: Essa é a minha classe JWT meu primeiro exemplo no processo de aprendizado sobre JWT, nessa clase eu compreedo,
 vizualizo e pratico como é que segera um token, de acordo coma sua estruturs e composição sabe -se que o jwt é composto
 por 3 partes que são: o header, o payload e o signature.
 Header:podemos dizer que é o cabeçalho(pelo que eu entendi) vai conter o algoritmo e o tipo de token que nesse caso vai
 ser o JWT(Jason Web Token).
 Payload: é onde virá as informação do usuário recebidas ou enviadas no momento do login, ajuda o JWT a reconhecer no
 momento de validar qual usuário precisa ser validado.
 Signature: vai receber o header e o payload para termina o corpo do JWT.
 depois eu tenho uma variável chamada jwt que vai receber o dados completos (header, payload, signature)
 Lembrando que usei um tipo de algoritmo específico de hash para gerar o jwt.

 ephaaaaa essas são as minhas palavras e aquilo que entendi!!!!!!!!!

 */
public class TentandoCriarTudoSozinha {
    static void main(String[] args) throws Exception {
        //HEADER

        String header = "{\"alg\":\"HS256\",\"typ\":\"JWT\"}";
        String encodedHeader = Base64.getUrlEncoder().withoutPadding().encodeToString(header.getBytes());

        //PAYLOAD
        String payload = "{\"sub\":\"user123\", \"nome\": \"Kataleia\",\"role\":\"user\"}";
        String encodedPayload = Base64.getUrlEncoder().withoutPadding().encodeToString(payload.getBytes());

        //SEGREDO
        String minhaChaveSecreta = "ChaveSuperSecreta";

        //SIGNATURE
        String dados = encodedHeader + encodedPayload;
        Mac hmac = Mac.getInstance("HmacSHA256");
        hmac.init(new SecretKeySpec(minhaChaveSecreta.getBytes(), "HmacSHA256"));

        String signature = Base64.getUrlEncoder().withoutPadding().encodeToString(hmac.doFinal(dados.getBytes()));

        //JWT
        String jwt = encodedHeader + "." + encodedPayload + "." + signature;
        System.out.println("Gerando o Token JWT: ");
        System.out.println(jwt);


    }
}
