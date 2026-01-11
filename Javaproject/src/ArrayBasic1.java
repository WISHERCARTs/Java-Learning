public class ArrayBasic1 {
    public static void main(String[]agrs){
        //Array2 มิติ
        String [][] product = {
            {"chair","table","lamp"},
            {"keyboard","mouse","notebook"},
            {"water","pepsi","coke"}
        };
        // System.out.println("Before : " + product[1][2]); //[row][column]
        // product[1][2] = "Labtop";
        // System.out.println("After : " + product[1][2]); //[row][column]

        for(int row = 0; row<product.length; row++){ 
            for(int column = 0; column<product[row].length; column++){
                System.out.println("row : "+ row +" column : " + column + " = product : "+ product[row][column]);
            }
        }
    }
}