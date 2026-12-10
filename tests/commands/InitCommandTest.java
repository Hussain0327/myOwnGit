package tests.commands;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import commands.Command;
import commands.InitCommand;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class InitCommandTest {

  @TempDir Path tempDir;

  @Test
  void initializesSpecifiedDirectory() throws IOException {
    Command command = new InitCommand();

    command.execute(new String[] {tempDir.toString()});

    assertTrue(Files.isDirectory(tempDir.resolve(".git")));
  }

  @Test
  void rejectsTooManyArguments() {
    Command command = new InitCommand();

    assertThrows(IllegalArgumentException.class, () -> command.execute(new String[] {"a", "b"}));
  }

  @Test
  void rejectsExistingRepository() throws IOException {
    Command command = new InitCommand();
    String[] args = {tempDir.toString()};

    command.execute(args);

    assertThrows(IOException.class, () -> command.execute(args));
  }
}
