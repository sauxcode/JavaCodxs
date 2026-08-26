import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class httprogram {
	public static void main(String[] args) throws Exception {
	
		/*URLs examples: put any link into the variable: search 
		* UASD Virtual/forodeaprendizaje/u4e02:https://ciencias.uasd.edu.do/mod/forum/discuss.php?d=585685
		* Github del profe (usted): https://api.github.com/repos/edjnolasco/portafolio
		* Una partidita en ajedrech: 
		* !Table grati!: https://www.temu.com/kuiper/uk1.html?subj=selkill-un&_bg_fs=1&_p_mat2_type=m2002&_p_jump_id=1068&_x_vst_scene=adg&_p_rfs=1&_x_ads_channel=kol_tiktok&_x_campaign=10082106&_x_cid=2101515008kol_tiktok&_x_ns_creative=2101515008&query=dzr7459&refer_page_name=search_result&refer_page_id=10009_1762476192769_cq3mw8y5ya&refer_page_sn=10009&_x_sessn_id=n2f2i2gfem
		* Un videito especial: https://www.youtube.com/watch?v=k0TTX2CxPBI
		*/
		
		try {
		    HttpClient clt = HttpClient.newHttpClient(); //Cliente gestr. PeticionHttp-
			
			String search = "https://www.chess.com/play/online"; //Lo separé para más comodidad
			
			String adressurl = search, homeicon = "🏘️", refrechicon = "🔄️", seticon = "⚙️";
			HttpRequest appq = HttpRequest.newBuilder().uri(URI.create(adressurl)).build();
			//Proceso al enviar solicitud
			HttpResponse<String> ans = clt.send(appq, HttpResponse.BodyHandlers.ofString());

			String conteni2 = ans.body();//Show answer
			int d = 1000, e = conteni2.length();
			if (search.length() >= 50) {
				adressurl = adressurl.substring(0, 50) + "... ";
			}
			else {
				adressurl = adressurl.substring(0, 33) + "             ";
			}
			System.out.println("\t \t \t \t \t \t \tmaijor-browser.exe \t \t \t \t \t \t    - | O | X \n--------------------------------------------------------------------------------------------------------------------------------------\n <= => | " + refrechicon + "  | " + homeicon + "  | [" + adressurl +  "] | Código de estado: " + ans.statusCode() + " | " + seticon + "  | Tamaño : " + e + " Bytes. \n--------------------------------------------------------------------------------------------------------------------------------------\n");
			int fin = 200;
			String setconten = conteni2.substring(0, fin);
			
			/*Developer mode:
			String zero = " ", desc = " ";
			int i = 0;
			
			if(i==1){
			    desc=conteni2;
			    
			}else if(i==0){
			    desc=setconten;
			    
			}else{
			    desc=zero;
			    System.out.println("\n \n \n \t \t \t     cargando... \n \n \n \n");
			    e = 0;
			}*/
			
			System.out.println(setconten);//set "setconten" for "desc".
			double res = (e/d), fn = (double) fin/d;
			if(e > 200) {
				System.out.println("\n \n [(!) El contenido de la dirección ha superado el límite permitido: " + res + " / " + fn +" MBs. Solo verá el límite de bytes permitidos. ] \n " );
			}
			System.out.println("--------------------------------------------------------------------------------------------------------------------------------------");
		}
		catch(IllegalArgumentException e) {
			System.out.println(" \n \n \n \n \t  [  (X) URL-in not supported in the maijor-browser!  ]  ");
		}
	}
}