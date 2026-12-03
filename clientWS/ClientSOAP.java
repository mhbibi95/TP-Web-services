package clientWS;

import ws.BanqueService;
import ws.entities.Compte;

import javax.xml.namespace.QName;
import javax.xml.ws.Service;
import java.math.BigDecimal;
import java.net.URL;
import java.util.List;

public class ClientSOAP {
    public static void main(String[] args) throws Exception {
        URL wsdlURL = new URL("http://localhost:9191/banque?wsdl");
        QName serviceName = new QName("http://ws.enset.ma/", "BanqueService");
        QName portName = new QName("http://ws.enset.ma/", "BanqueServicePort");

        Service service = Service.create(wsdlURL, serviceName);
        BanqueService stub = service.getPort(portName, BanqueService.class);

        BigDecimal montantDH =
                stub.conversionEuroEnDH(new BigDecimal("100"));
        System.out.println("100 EUR = " + montantDH + " DH");

        Compte compte = stub.consulterCompte(1L);
        System.out.println("Compte demandé : " + compte);

        List<Compte> comptes = stub.listeComptes();
        System.out.println("Liste des comptes :");
        for (Compte c : comptes) {
            System.out.println(c);
        }
    }
}