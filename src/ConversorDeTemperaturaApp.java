import java.util.Scanner;

public class ConversorDeTemperaturaApp {

    Double grausCelsius;
    Double temperaturaFahrenheit;
    Double temperaturaKelvin;


    public void obterDados(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite a temperatura em celcius");
        grausCelsius = leitor.nextDouble();


        calcularConversaoDeTemperatura();
    }
    public void calcularConversaoDeTemperatura(){

        temperaturaFahrenheit = (grausCelsius * 1.8) + 32;
        temperaturaKelvin = grausCelsius +  273.15;

        exibirResultado();
    }
    public void exibirResultado(){

        System.out.println(grausCelsius + "°C eqivalem a:");
        System.out.println(temperaturaFahrenheit + "°F (Fahrenheit)");
        System.out.println(temperaturaKelvin + "°K(Kelvin)");

    }
}


