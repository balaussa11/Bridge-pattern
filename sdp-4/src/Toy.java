abstract class Toy {
    protected ToyMaterial material;

    protected Toy(ToyMaterial material) {
        this.material = material;
    }

    public abstract void produce();
}