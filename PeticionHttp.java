/* INF-5150. Unidad 04. Ejercio 02. 
 Conexión HTTP con java.net.http */

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class PeticionHttp {
    public static void main(String[] args) throws Exception {
    	//Crea un cliente HTTP que gestionará las peticiones.
        HttpClient cliente = HttpClient.newHttpClient();
        //Construye una solicitud GET al sitio indicado.
        HttpRequest solicitud = HttpRequest.newBuilder()
                .uri(URI.create("https://api.github.com/repos/edjnolasco/portafolio"))
                .build();
        
//Envía la solicitud y obtiene la respuesta como texto (String).
        HttpResponse<String> respuesta = cliente.send(solicitud, HttpResponse.BodyHandlers.ofString());
        
//Muestra el código HTTP (ej. 200 OK) y el contenido devuelto por la API.
        System.out.println("Código de estado: " + respuesta.statusCode());
        System.out.println("Contenido:\n" + respuesta.body());
    }
}