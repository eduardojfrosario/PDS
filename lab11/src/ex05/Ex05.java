package ex05;

import java.io.IOException;
import java.nio.file.*;
import java.util.concurrent.atomic.AtomicLong;

public class Ex05 {
    public static void main(String[] args) {
        boolean recursive = false;
        Path dir;

        if (args.length == 0) {
            System.err.println("Uso: java Ex05 [-r] <diretório>");
            System.exit(1);
        }

        int idx = 0;
        if ("-r".equals(args[0])) {
            recursive = true;
            idx++;
            if (args.length < 2) {
                System.err.println("Uso: java Ex05 [-r] <diretório>");
                System.exit(1);
            }
        }

        dir = Path.of(args[idx]);
        if (!Files.isDirectory(dir)) {
            System.err.println("Erro: '" + dir + "' não é um diretório válido.");
            System.exit(1);
        }

        System.out.println("Diretório: " + dir);
        long totalSize = size(dir, recursive);
        System.out.println("Tamanho: " + totalSize + " bytes");
    }

    public static long size(Path path, boolean recursive) {
        if (recursive) {
            Visitor visitor = new Visitor();
            try {
                Files.walkFileTree(path, visitor);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return visitor.getSize();
        } else {
            AtomicLong size = new AtomicLong();
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(path)) {
                for (Path entry : stream) {
                    try {
                        if (Files.isRegularFile(entry, LinkOption.NOFOLLOW_LINKS)) {
                            size.addAndGet(Files.size(entry));
                        }
                    } catch (IOException e) {
                        System.err.println("Ignorado: " + entry + " — " + e.getMessage());
                    }
                }
            } catch (IOException e) {
                System.err.println("Não foi possível listar o diretório: " + path + " — " + e.getMessage());
            }
            return size.get();
        }
    }
}
