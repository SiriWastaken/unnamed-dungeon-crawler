public class Main {
    public static void main(String[] args){
        Item torch = new Item("Torch", 5, 0);
        System.out.println(torch.getName() + " " + torch.getValue() + " " + torch.getMinXP());
    }
}