package com.example.test_wyboru;

public class Pytanie {
    private String trescPytania;
    private  String[] odpowiedzi;
    private  int poprawnaOdpowiedz;
    private boolean czyPoprawnieOdpowiedziano;
    private int udzielonaOdp = -1;

    private int idUdzielonejOdpowiedzi = -1;

    public Pytanie(String trescPytania,
                   String odpA,String odpB,String odpC,String odpD, int poprawnaOdpowiedz) {

        this.trescPytania = trescPytania;
        this.poprawnaOdpowiedz = poprawnaOdpowiedz;
        odpowiedzi = new String[]{
                odpA,
                odpB,
                odpC,
                odpD
        };
    }

    public String[] getOdpowiedzi() {
        return odpowiedzi;
    }

    public String getTrescPytania() {
        return trescPytania;
    }

    public int getPoprawnaOdpowiedz() {
        return poprawnaOdpowiedz;
    }

    public boolean isCzyPoprawnieOdpowiedziano() {
        return czyPoprawnieOdpowiedziano;
    }

    public Pytanie(String trescPytania, String[] odpowiedzi, int poprawnaOdpowiedz, boolean czyPoprawnieOdpowiedziano, int idUdzielonejOdpowiedzi) {
        this.trescPytania = trescPytania;
        this.odpowiedzi = odpowiedzi;
        this.poprawnaOdpowiedz = poprawnaOdpowiedz;
        this.czyPoprawnieOdpowiedziano = czyPoprawnieOdpowiedziano;
        this.idUdzielonejOdpowiedzi = idUdzielonejOdpowiedzi;
    }

    public void sprawdzOdpowiedz(int i) {

    }

    public int getUdzielonaOdp() {
        return udzielonaOdp;
    }

    public void setUdzielonaOdp(int udzielonaOdp) {
        this.udzielonaOdp = udzielonaOdp;
    }
}
