package repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

public final class GitRepository {
  private static final String GIT_DIRECTORY = ".git";

  private final Path workTree;
  private final Path gitDir;

  private GitRepository(Path workTree) {
    this.workTree =
        Objects.requireNonNull(workTree, "Work tree cannot be null").toAbsolutePath().normalize();

    this.gitDir = this.workTree.resolve(GIT_DIRECTORY);
  }

  public static GitRepository open(Path path) {
    GitRepository repo = new GitRepository(path);

    if (!Files.isDirectory(repo.gitDir)) {
      throw new IllegalArgumentException("Not a Git repository");
    }

    return repo;
  }

  public static GitRepository create(Path path) throws IOException {
    GitRepository repo = new GitRepository(path);

    if (Files.exists(repo.workTree) && !Files.isDirectory(repo.workTree)) {
      throw new IOException("Working tree is not a directory");
    }

    Files.createDirectories(repo.workTree);

    if (Files.exists(repo.gitDir)) {
      throw new IOException("Repository already exists");
    }

    Files.createDirectory(repo.gitDir);
    Files.createDirectories(repo.gitDir.resolve("objects"));
    Files.createDirectories(repo.gitDir.resolve("refs/heads"));
    Files.createDirectories(repo.gitDir.resolve("refs/tags"));

    Files.writeString(repo.gitDir.resolve("HEAD"), "ref: refs/heads/main\n");

    Files.writeString(repo.gitDir.resolve("description"), "Unnamed repository\n");

    Files.writeString(
        repo.gitDir.resolve("config"),
        """
        [core]
            repositoryformatversion = 0
            bare = false
        """);

    return repo;
  }

  public Path getWorkTree() {
    return workTree;
  }

  public Path getGitDir() {
    return gitDir;
  }
}
