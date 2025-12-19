public class Main {

    public static void main(String[] args) {
        Tree myFavouriteMangoTree = new Tree(120, 5, TreeType.MANGO);
        myFavouriteMangoTree.announceTallness();

        Tree myFavouriteOakTree = new Tree(70, 20, TreeType.OAK);
        myFavouriteOakTree.announceTallness();

        System.out.println(Tree.TRUNK_COLOR);
    }

}
