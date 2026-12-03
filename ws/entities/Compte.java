package ws.entities;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;
import java.math.BigDecimal;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "compte", propOrder = {"code", "titulaire", "solde"})
public class Compte {

    private long code;
    private String titulaire;
    private BigDecimal solde;

    public Compte() {
    }

    public Compte(long code, String titulaire, BigDecimal solde) {
        this.code = code;
        this.titulaire = titulaire;
        this.solde = solde;
    }

    public long getCode() {
        return code;
    }

    public void setCode(long code) {
        this.code = code;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public void setTitulaire(String titulaire) {
        this.titulaire = titulaire;
    }

    public BigDecimal getSolde() {
        return solde;
    }

    public void setSolde(BigDecimal solde) {
        this.solde = solde;
    }

    @Override
    public String toString() {
        return "Compte{code=" + code + ", titulaire='" + titulaire
                + "', solde=" + solde + " DH}";
    }
}