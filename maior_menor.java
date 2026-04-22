import static java.lang.IO.*;

void main() {


    int varA = Integer.parseInt(readln("Digite um número: "));
    int varB = Integer.parseInt(readln("Digite um número: "));

    if(varA > varB) {
        IO.print(varA + " - " + varB + " = " + (varA - varB));
    } else if(varB > varA) {
        IO.print(varB + " - " + varA + " = " + (varB - varA));
    } else {
        IO.print(varB + " = " + varA);
    }

}