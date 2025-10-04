public class ToyShopDemo {
    public static void main(String[] args) {
        ToyMaterial plastic = new Plastic();
        ToyMaterial wood = new Wood();

        Toy carPlastic = new CarToy(plastic);
        Toy dollWood = new DollToy(wood);

        carPlastic.produce(); // наш output выводит: making a dar Toy from plastic.
        dollWood.produce();   // наш output выводит:making a doll toy from plastic
    }
}