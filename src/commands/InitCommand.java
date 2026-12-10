package commands;

import java.io.IOException;
import java.nio.file.Path;
import repository.GitRepository;

public final class InitCommand implements Command {

  @Override
  public void execute(String[] args) throws IOException {
    if (args.length > 1) {
      throw new IllegalArgumentException("Usage: git init [directory]");
    }

    Path path = Path.of((args.length == 0) ? "." : args[0]);

    GitRepository repo = GitRepository.create(path);

    System.out.println("Initialized empty Git repository in " + repo.getGitDir());
  }
}
