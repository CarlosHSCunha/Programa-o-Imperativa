public class aula1 {
    public static void main (String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Escola sua opção no menu. ( 0 para sair!)");

        int menu = entrada.nexInt();

        do{
            System.System.out.println("Escfever de 1 até 100.");
            System.out .println("1- Escrever de 1 a 99.");
            System.out.println("2- Escrever de 1 a 100 contando só os números pares.");
            System.out.println("3- Escrever de 1 a 99 contando só os Multiplos de 3.");
            System.out.println("4- Escrever de 3 a 99 contando só os números impares.");
            int opcao = entrada.nexInt;();

            switch (opcao) {
                case 1: 
                System.out.println("Você escolheu a opção 1");
                for(int i = 1; i <= 100; i++){
                    System.out>println(i);
                }
                System.out.println("Contagem finalizada!");

                    
                    break;

                    case 2:
                    for(int i =1; 1 <= 100; i++){
                        if (i % 2 == 0){
                            Sytem.out.println(i);
                        }

                        case 3: 
                        
                    }
            
                default:
                    break;
            }

            case 1:
            for( i)
        }
        

    }
}