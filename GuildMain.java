public class GuildMain {
    public static void main(String[] args) {
        System.out.println("====== Neo-Medan City Guild Defense System 2077 ======\n");
        
        // ^Polymorphism: Agent[] upcasting
        Agent[] guild = new Agent[2];
        guild[0] = new Hacker("NeoByte", 100);
        guild[1] = new Cyborg("SteelFang", 150);
        
        // ^Eksekusi ultimateSkill semua agen (Polymorphism)
        System.out.println("SERANGAN ULTIMATE GUILD:");
        for (Agent agent : guild) {
            agent.ultimateSkill();
        }
        
        System.out.println("\n HACK ATTACK:");
        // ^instanceof + Downcasting untuk Hacker
        for (Agent agent : guild) {
            if (agent instanceof Hacker) {
                Hacker hacker = (Hacker) agent;
                hacker.bypassFirewall();
            } else if (agent instanceof Hackable) {
                ((Hackable) agent).bypassFirewall();
            }
        }
        
        System.out.println("\n SERANGAN MUSUH - TEST HP:");
        // ^Test Custom Exception dengan Try-Catch
        try {
            guild[0].setHp(-10);  // ^Hacker diserang
            guild[1].setHp(0);    // ^Cyborg diserang
        } catch (Exception e) {
            System.out.println("Exception tertangkap: " + e.getMessage());
        }
        
        System.out.println("\n STATUS AKHIR:");
        for (Agent agent : guild) {
            System.out.println(agent.getClass().getSimpleName() + " " + 
                             agent.getHp() + " HP tersisa");
        }
    }
}