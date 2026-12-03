package ws;

import ws.entities.Compte;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import java.math.BigDecimal;
import java.util.List;

@WebService(name = "BanqueService", targetNamespace = "http://ws.enset.ma/")
public interface BanqueService {

    @WebMethod(operationName = "conversionEuroEnDH")
    @WebResult(name = "montantDH")
    BigDecimal conversionEuroEnDH(
            @WebParam(name = "montantEuro") BigDecimal montantEuro);

    @WebMethod(operationName = "consulterCompte")
    @WebResult(name = "compte")
    Compte consulterCompte(@WebParam(name = "code") long code);

    @WebMethod(operationName = "listeComptes")
    @WebResult(name = "comptes")
    List<Compte> listeComptes();
}