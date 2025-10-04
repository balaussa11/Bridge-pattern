class CarToy extends Toy {
    public CarToy(ToyMaterial material) {
        super(material);
    }

    @Override
    public void produce() {
        material.makeToy("car toy");
    }
}
