package ws;

import ws.entities.Compte;

import javax.jws.WebService;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@WebService(
        endpointInterface = "ws.BanqueService",
        serviceName = "BanqueService",
        portName = "BanqueServicePort",
        targetNamespace = "http://ws.enset.ma/"
)
public class BanqueServiceImpl implements BanqueService {

    private static final BigDecimal TAUX_EUR_DH =
            new BigDecimal("10.80");

    private static final List<Compte> COMPTES =
            new ArrayList<Compte>(Arrays.asList(
                    new Compte(1L, "Ahmed", new BigDecimal("15000.00")),
                    new Compte(2L, "Fatima", new BigDecimal("22500.50")),
                    new Compte(3L, "Youssef", new BigDecimal("8700.00"))
            ));

    @Override
    public BigDecimal conversionEuroEnDH(BigDecimal montantEuro) {
        if (montantEuro == null || montantEuro.signum() < 0) {
            throw new IllegalArgumentException(
                    "Le montant doit être positif ou nul.");
        }
        return montantEuro.multiply(TAUX_EUR_DH);
    }

    @Override
    public Compte consulterCompte(long code) {
        for (Compte compte : COMPTES) {
            if (compte.getCode() == code) {
                return compte;
            }
        }
        return null;
    }

    @Override
    public List<Compte> listeComptes() {
        return new ArrayList<Compte>(COMPTES);
    }
}