package voting;

public final class Registration {
    public static boolean registerUser(User user) {
        return VotingSystem.update(state -> {
            String key = "user." + user.voterId();
            if (state.containsKey(key)) return false;
            state.setProperty(key, user.name() + " | " + user.age());
            return true;
        });
    }
}
