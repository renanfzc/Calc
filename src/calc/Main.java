package calc;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		var scanner =  new Scanner(System.in);
		System.out.println("Informe o número da operação que deseja realizar (1 = sum, 2 = subtraction)");
		var operationOption = scanner.nextInt();
		while(operationOption < 1 || operationOption > 2) {
			System.out.println("Escolha um opção válida (1 = sum, 2 = subtraction)");
			operationOption = scanner.nextInt();		
		}
		var selectedOperation = Operation.values()[operationOption - 1];
		System.out.println("Informe os números que serão usados na operação separados por vírgula (Ex. 1,2,3,4)");
		var numbers = scanner.next();
		var numberArray = Arrays.stream(numbers.split(",")).
				mapToLong(s -> Long.parseLong(s)).
				toArray();
		var result = selectedOperation.getOperationCallback().exec(numberArray);
		var operationToShow = numbers.replaceAll(",", selectedOperation.getSignal());
		System.out.printf("O resultado da operação %s é: %s \n", operationToShow, result);
	}

}
