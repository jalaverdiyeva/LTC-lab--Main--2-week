//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //1)ilkin məlumatlar üçün dəyişənlərin yaradılması
        double grossMaas=2000.0;
        double vergiFaizi=0.14;//14% deməkdir

        //2)hesablamaların aparılması
        double vergiMeblegi=grossMaas*vergiFaizi;
        double xalisMaas=grossMaas-vergiMeblegi;

        //3)nəticələrin ekrana çıxarılması
        System.out.println("gross maaş: "+grossMaas+" AZN");
        System.out.println("vergi: "+vergiMeblegi+" AZN");
        System.out.println("sizə çatan xalis maaş: "+xalisMaas+" AZN");
    }
}