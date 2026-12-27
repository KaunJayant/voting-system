package voting;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;

public class BallotTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) throws Exception {
        Path dir = Files.createTempDirectory("ballot-test");
        System.setProperty("voting.dir", dir.toString());
        try {
            check(!VotingSystem.castVote("DEMO-01", "Independent Party"), "Unknown voter");
            User first = new User("Sam", 23, "demo-01");
            check(Registration.registerUser(first), "First registration");
            check(!Registration.registerUser(new User("Sam", 23, " DEMO-01 ")), "Duplicate ID");
            check(!VotingSystem.castVote("demo-01", "Unknown"), "Unknown party");

            var workers = Executors.newFixedThreadPool(2);
            try {
                Callable<Boolean> cast = () -> VotingSystem.castVote("DEMO-01", "Independent Party");
                var attempts = workers.invokeAll(List.of(cast, cast));
                check(attempts.get(0).get() ^ attempts.get(1).get(), "Exactly one vote should succeed");
            } finally {
                workers.shutdown();
            }
            check(!VotingSystem.castVote("demo-01", "Republican Party"), "Repeat vote");
            check(VotingSystem.results().equals(
                "Democratic Party: 0\nRepublican Party: 0\nIndependent Party: 1\n"), "Incorrect totals");
            System.out.println("Ballot checks passed.");
        } finally {
            Files.deleteIfExists(dir.resolve("election.properties"));
            Files.deleteIfExists(dir.resolve("election.lock"));
            Files.deleteIfExists(dir);
        }
    }
}
