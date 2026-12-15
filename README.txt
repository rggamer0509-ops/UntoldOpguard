UnToldOpGuard - console-only /op

What it does:
- Blocks players from using /op in chat, including namespaced forms such as /minecraft:op.
- Allows the server console to use: op PlayerName
- Does not block /deop, /ban, /kick, or other commands.
- Logs blocked player attempts to the server console.

Build the plugin (requires Java 21 and Maven):
1. Open this folder in a terminal.
2. Run: mvn package
3. The plugin JAR will be created at: target/untold-op-guard-1.0.0.jar

Install:
1. Stop the Paper server.
2. Upload target/untold-op-guard-1.0.0.jar into the server's plugins folder.
3. Start the server and check /plugins for UnToldOpGuard.
4. Test as a player: /op YourTestAccount (should be blocked).
5. Test in server console: op YourTestAccount (should work).

Notes:
- This blocks in-game player chat command attempts. Console, including server console, remains allowed.
- It does not prevent another trusted plugin from programmatically granting operator status.
- Back up your server and test with a non-owner account first.
