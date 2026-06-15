public abstract class Pet {
    String name;
    String breed;
    boolean canWalk;
    int limbs;
    public Pet(boolean canWalk, int limbs){
        this.canWalk = canWalk;
        this.limbs = limbs;
    }

}