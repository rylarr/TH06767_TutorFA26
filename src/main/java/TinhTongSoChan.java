public class TinhTongSoChan {
    //Bai toan tinh tong cac so chan tu 1 den 100
        public int tinhTong(int a, int b){
            if(a < 1 || b > 100 || a > b) // a la so bat dau ; b la so ket thuc
                throw new IllegalArgumentException("Chi nhan ca so tu 1 den 100");
            int tong = 0;
            for (int i = a; i <= b; i++){
                if (i % 2 == 0){ //kiem tra so chan
                    tong += i;
                }
            }
            return tong;
        }
}
