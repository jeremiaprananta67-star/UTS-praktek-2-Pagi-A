public class DeadAgentException extends Exception {
    public DeadAgentException(String message) {
        super("AGENT MATI: " + message);
    }
}
