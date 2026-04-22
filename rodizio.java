import static java.lang.IO.*;

void main() {

    int placa = Integer.parseInt(readln("Digite a placa do carro: "));

    if (placa ==1 ||placa==2) {
        IO.print("Segunda-feira");
    }else if (placa == 3 || placa == 4) {
            IO.print("Terça-feira");
        }

    else if (placa == 5 || placa == 6){
        IO.print("Quarta-feira");
    }
        else if (placa == 6 || placa == 7) {
            IO.print("Quinta-feira");
        }
        else if (placa == 8 || placa == 9) {
            IO.print("Sexta-feira");
        }
        else {
            IO.print("Placa invalida");
        }
    print("diaRodízio");
}
