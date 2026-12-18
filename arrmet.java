 class arrmet {
    int num[][]=new int[3][4];
    void arr(){

        for(int i=1;i<3;i++){
            for(int j=1;j<=4;j++){
                System.out.print(num[i][j]+" ");
            }
            System.out.println();

        }
        
    }
        public static void main(String[] args) {
        arrmet arm=new arrmet();
        arm.arr();
    }
    
}
