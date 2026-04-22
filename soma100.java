import static java.lang.IO.*;

void main() {
    int abc1 = Integer.parseInt(readln("Digite um número: "));

    int abc2 = Integer.parseInt(readln("Digite um número: "));

    int abc3 = Integer.parseInt(readln("Digite um número: "));

    int soma = abc1 + abc2 + abc3;
    if (soma >= 100) {
        print(abc1 + "+" + abc1 + abc2 + abc3);
    } else {
        print("A soma é menor que 100!");
    }


}