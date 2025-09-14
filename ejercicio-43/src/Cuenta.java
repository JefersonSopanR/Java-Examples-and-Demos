import java.time.chrono.MinguoEra;

public class Cuenta {
      private String _iban;
      private int _saldo;

      //SETTERS
    public void setIban(String iban) {
        this._iban = iban;
    }
    public void set_saldo(int saldo) {
        this._saldo = saldo;
    }
    //GETTERS
    public String getIban(){
        return _iban;
    }
    public int get_saldo(){
        return _saldo;
    }
    //CONSTRUCTOR
    public Cuenta(String iban, int saldo){
        this._saldo = saldo;
        this._iban = iban;
    }
    //METODOS
    public void RetirarFondos(int retiro) {
        if (_saldo - retiro >= 0)
            this._saldo -= retiro;
    }

    public void IngresarFondos(int ingreso){
        if (ingreso <= 1000)
            this._saldo += ingreso;
    }
    public void MostrarInfo(){
        System.out.println("Informacion de la cuenta");
        System.out.println("Saldo actual: " + _saldo);
        System.out.println("Iba: " + _iban);
    }
}
