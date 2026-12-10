import commands.Command;
import commands.InitCommand;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;

public final class Main {
  private static final Map<String, Command> COMMANDS = Map.of("init", new InitCommand());

  public static void main(String[] args) {
    if (args.length == 0) {
      System.err.println("Usage: git <command> [args]");
      System.exit(1);
    }

    Command command = COMMANDS.get(args[0]);

    if (command == null) {
      System.err.println("Unknown command: " + args[0]);
      System.exit(1);
    }

    try {
      command.execute(Arrays.copyOfRange(args, 1, args.length));
    } catch (IOException | IllegalArgumentException e) {
      System.err.println("fatal: " + e.getMessage());
      System.exit(1);
    }
  }
}
