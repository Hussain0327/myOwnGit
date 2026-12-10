package tests.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import repository.GitRepository;

class GitRepositoryTest {

  @TempDir Path tempDir;

  @Test
  void createsRepository() throws IOException {
    GitRepository repo = GitRepository.create(tempDir);

    assertTrue(Files.isDirectory(repo.getGitDir()));
  }

  @Test
  void createsRequiredDirectories() throws IOException {
    GitRepository repo = GitRepository.create(tempDir);
    Path gitDir = repo.getGitDir();

    assertTrue(Files.isDirectory(gitDir.resolve("objects")));
    assertTrue(Files.isDirectory(gitDir.resolve("refs/heads")));
    assertTrue(Files.isDirectory(gitDir.resolve("refs/tags")));
  }

  @Test
  void initializesHead() throws IOException {
    GitRepository repo = GitRepository.create(tempDir);

    assertEquals("ref: refs/heads/main\n", Files.readString(repo.getGitDir().resolve("HEAD")));
  }

  @Test
  void opensExistingRepository() throws IOException {
    GitRepository.create(tempDir);

    GitRepository repo = GitRepository.open(tempDir);

    assertEquals(tempDir, repo.getWorkTree());
  }

  @Test
  void rejectsMissingRepository() {
    assertThrows(IllegalArgumentException.class, () -> GitRepository.open(tempDir));
  }

  @Test
  void rejectsDuplicateRepository() throws IOException {
    GitRepository.create(tempDir);

    assertThrows(IOException.class, () -> GitRepository.create(tempDir));
  }

  @Test
  void rejectsRegularFile() throws IOException {
    Path file = Files.createFile(tempDir.resolve("file.txt"));

    assertThrows(IOException.class, () -> GitRepository.create(file));
  }

  @Test
  void rejectsNullPath() {
    assertThrows(NullPointerException.class, () -> GitRepository.create(null));
  }
}
