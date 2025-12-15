package idGenerator;

public class App {
    public static void main(String[] args) {
        long seedValue = 40L;
        int totalIds = 10;



        for (long i = 0;  i <totalIds; i++ ){
            System.out.println(DeterministicIdGenerator.vpiId(seedValue, i));
        }

        PrintUtil.printDiagonalLine("#", 50);

        for (long i = 0;  i <totalIds; i++ ){
            System.out.println(DeterministicIdGenerator.vpiId(seedValue, i));
        }


    }
}
