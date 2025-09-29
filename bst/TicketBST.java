package bst;

import lot.ParkingTicket;

public class TicketBST {
    private BSTNode root = null;

    public void insert(ParkingTicket t){ root = insertRec(root, t.ticketId, t); }

    private BSTNode insertRec(BSTNode node, int k, ParkingTicket v){
        if(node==null) return new BSTNode(k, v);
        if(k < node.key) node.left = insertRec(node.left, k, v);
        else node.right = insertRec(node.right, k, v);
        return node;
    }

    public ParkingTicket search(int ticketId){
        BSTNode n = root;
        while(n!=null){
            if(ticketId == n.key) return n.value;
            n = ticketId < n.key ? n.left : n.right;
        }
        return null;
    }

    public void delete(int ticketId){ root = deleteRec(root, ticketId); }

    private BSTNode deleteRec(BSTNode node, int k){
        if(node==null) return null;
        if(k < node.key) node.left = deleteRec(node.left, k);
        else if(k > node.key) node.right = deleteRec(node.right, k);
        else {
            if(node.left==null) return node.right;
            if(node.right==null) return node.left;
            BSTNode succParent = node;
            BSTNode succ = node.right;
            while(succ.left!=null){ succParent = succ; succ = succ.left; }
            node.key = succ.key;
            node.value = succ.value;
            if(succParent.left == succ) succParent.left = succ.right;
            else succParent.right = succ.right;
        }
        return node;
    }
}