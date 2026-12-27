# Voting System

A Java 17+ mock election with a Swing desktop interface and a console interface. Both use the same local election file, so a voter registered in the console can vote in the desktop app.

## Run

On Windows, put a JDK on your PATH and run `run_voting_system.bat`. Choose **G** for the desktop app or **C** for the console.

For macOS or Linux, run these commands from the project root.

```sh
mkdir -p build
javac -encoding UTF-8 -d build src/voting/*.java
java -cp build voting.Main
```

## Try a ballot

1. Register a fictional voter aged 18 or older with ID `DEMO-01`.
2. Cast a vote using the same ID. In the console, type the party name as shown.
3. Open **Totals** or press **T**. Restart the app and try voting with the same ID. The count stays at one.

The app treats IDs as case-insensitive. It stores registrations, participation flags and aggregate counts in `.voting-demo/election.properties` under the current user's home folder. To start a separate election, run `java -Dvoting.dir=another-demo -cp build voting.Main`.

## Verify the ballot rules

Run these commands from the project root. The test creates a temporary election and checks duplicate registrations, invalid choices, and two simultaneous votes from one voter.

```sh
javac -encoding UTF-8 -d build src/voting/*.java tests/BallotTest.java
java -cp build voting.BallotTest
```

## Design and scope

A file lock serializes updates across app instances. Each successful operation writes a replacement snapshot before committing the change. Ballots increment party totals without storing a party alongside a voter ID.

This classroom demo trusts anyone with a registered ID. Use fictional details. Anyone with filesystem access can inspect or change the local data.

The active implementation lives in `src/voting`. Both Windows launchers use this directory. The original SQL schema, connector and coursework files under `app project` are retained for reference.

Original coursework by Jayant Munde and Shreyas Manchanda.
