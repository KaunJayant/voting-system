package voting;

import java.io.*;
import java.nio.channels.FileChannel;
import java.nio.file.*;
import java.util.*;
import java.util.function.Predicate;

public final class VotingSystem {
    static final List<String> PARTIES = List.of(
        "Democratic Party", "Republican Party", "Independent Party");

    public static boolean castVote(String id, String party) {
        String voter = id.strip().toUpperCase(Locale.ROOT);
        if (!PARTIES.contains(party)) return false;
        return update(state -> {
            if (!state.containsKey("user." + voter) || state.containsKey("voted." + voter)) {
                return false;
            }
            String key = "count." + party;
            int count = Integer.parseInt(state.getProperty(key, "0"));
            state.setProperty(key, Integer.toString(count + 1));
            state.setProperty("voted." + voter, "true");
            return true;
        });
    }

    static String results() {
        StringBuilder summary = new StringBuilder();
        update(state -> {
            for (String party : PARTIES) {
                summary.append(party).append(": ")
                    .append(state.getProperty("count." + party, "0")).append('\n');
            }
            return false;
        });
        return summary.toString();
    }

    // Serialize independent app instances and commit a complete snapshot in one rename.
    static synchronized boolean update(Predicate<Properties> change) {
        Path dir = Path.of(System.getProperty("voting.dir",
            Path.of(System.getProperty("user.home"), ".voting-demo").toString()));
        Path data = dir.resolve("election.properties");
        try {
            Files.createDirectories(dir);
            try (var channel = FileChannel.open(dir.resolve("election.lock"),
                    StandardOpenOption.CREATE, StandardOpenOption.WRITE);
                 var lock = channel.lock()) {
                Properties state = new Properties();
                if (Files.exists(data)) {
                    try (var input = Files.newInputStream(data)) {
                        state.load(input);
                    }
                }
                if (!change.test(state)) return false;
                Path temp = Files.createTempFile(dir, "election", ".tmp");
                try {
                    try (var out = Files.newOutputStream(temp)) {
                        state.store(out, "Local mock election");
                    }
                    Files.move(temp, data, StandardCopyOption.ATOMIC_MOVE,
                               StandardCopyOption.REPLACE_EXISTING);
                } finally {
                    Files.deleteIfExists(temp);
                }
                return true;
            }
        } catch (IOException ex) {
            throw new IllegalStateException("Could not read or save the local election in " + dir, ex);
        }
    }
}
