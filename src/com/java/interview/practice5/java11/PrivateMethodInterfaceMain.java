package com.java.interview.practice5.java11;

public class PrivateMethodInterfaceMain implements PrivateMethodInterface{

    public static void main(String[] args) {

        PrivateMethodInterface i  = new PrivateMethodInterfaceMain();
        i.error("sacv");
    }

    @Override
    public int method(int x, int y) {
        return 0;
    }
}
