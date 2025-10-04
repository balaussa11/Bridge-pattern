class Plastic implements ToyMaterial {
    @Override
    public void makeToy(String toyName) {
        System.out.println("making a " + toyName + " from plastic.");
    }
}
