import static java.lang.IO.*;

void main() {
    int num = Integer.parseInt(readln("Digite um  de 1 a 9: "));

    if(num >= 1 && num <= 9) {
        IO.print("O valor está na faixa permitida");
    } else {
        print("O valor está fora de faixa");
    }


}