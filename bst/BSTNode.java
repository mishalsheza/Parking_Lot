package bst;

import lot.ParkingTicket;

public class BSTNode {
    public int key;
    public ParkingTicket value;
    public BSTNode left, right;
    public BSTNode(int k, ParkingTicket v){ key=k; value=v; }
}