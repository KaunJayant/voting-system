# Voting System

Java coursework prototype by Jayant Munde and Shreyas Manchanda. It outlines a Swing interface and a command-line flow for registering voters and recording votes, with a draft MySQL schema for both records.

This private copy preserves the source and Windows launcher from the [original team repository](https://github.com/ShreyasManchanda/VotingSystem/tree/a326ce1). The root `src/` directory is the layout used by the launcher. The `app project/` directory contains another source snapshot.

## Build status

The upstream `User.java`, `Registration.java`, and `VotingSystem.java` files are empty. Both the GUI and CLI reference those classes, so a clean checkout cannot compile until those implementations are restored or written. The root `Main.java` also places its package declaration after imports, which Java rejects.

The original launcher expects MySQL Connector/J 9.0.0 beside the batch file. The two bundled copies of the connector and the editor lock files were excluded from this copy.
