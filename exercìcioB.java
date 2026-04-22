import static java.lang.IO.*;

void main() {
    int varN = Integer.parseInt(readln("digite um número: "));

    if(varN > 0) {
        IO.print("O número é positivo!");
    } else if(varN < 0) {
        IO.print("O número erA NEGATIVO!" + (varN * -1));
    } else {
        IO.print("Zero é neutro! ");
    }
    
}