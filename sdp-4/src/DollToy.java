class DollToy extends Toy {
    public DollToy(ToyMaterial material) {
        super(material);
    }

    @Override
    public void produce() {
        material.makeToy("doll toy");
    }
}
