package idGenerator;

public final class PrintUtil{
    
    private PrintUtil(){
    }

    public static void printDiagonalLine(String separator, int printWidth){

        if(separator.isBlank() || printWidth < 0){
            System.out.println("==============================================================");
        }

        System.out.println();
        for(int i=0; i<printWidth; i++){
            System.out.print(separator);
            if(i == printWidth -1)
                System.out.println("\n");
        }



    }
    
}
