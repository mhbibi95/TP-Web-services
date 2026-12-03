package Main;

import ws.BanqueServiceImpl;
import javax.xml.ws.Endpoint;

public class ServerJWS {
    public static void main(String[] args) {
        String adresse = "http://localhost:9191/banque";
        Endpoint.publish(adresse, new BanqueServiceImpl());

        System.out.println("Web Service Banque démarré.");
        System.out.println("Endpoint : " + adresse);
        System.out.println("WSDL : " + adresse + "?wsdl");
    }
}