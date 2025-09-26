package com.learning;

public class Main {
    public static void main(String[] args) {
        // สร้างกระปุกออมสิน
        PiggyBank bank = new PiggyBank("น้องพอใจ");

        // ดูเงินครั้งแรก (ควรจะเป็น 0)
        bank.showMoney();

        // หย่อนเงิน 2-3 ครั้ง
        bank.addMoney(20);
        bank.addMoney(50);
        bank.addMoney(100);

        // ดูยอดเงินอีกครั้ง
        bank.showMoney();
    }
}
