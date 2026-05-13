public abstract class Agent {
    protected String name;
    private int hp;
    
    public Agent(String name, int hp) {
        this.name = name;
        setHp(hp);  // ^Gunakan setter untuk validasi
    }
    
    // ^Getter HP
    public int getHp() {
        return hp;
    }
    
    // ^Setter HP dengan validasi
    public void setHp(int hp) {
        if (hp <= 0) {
            try {
                throw new DeadAgentException(name + " HP: " + hp);
            } catch (DeadAgentException e) {
                System.out.println(e.getMessage());
            }
        } else {
            this.hp = hp;
        }
    }
    
    // ^Method abstrak - Polymorphism
    public abstract void ultimateSkill();
}