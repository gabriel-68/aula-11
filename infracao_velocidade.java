import static java.lang.IO.*;

void main() {
    int velocidade = Integer.parseInt(readln("Digite a velocidade: "));

    if(velocidade <=80){
        IO.print("menor que 80 sem multa");


    }else if(velocidade >80 && velocidade <=100){
        IO.print("maior que o permitido  multa leve");

    }else {
        IO.print("maior que 20  multa grave");
    }

    
}