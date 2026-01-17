import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Fetch {
	public static int digitCount(int num) {
		int count = 0;
		while (num != 0) {
			count += 1;
			num = num / 10;
		}
		return count;
	}
	public static void main(String[] args) throws Exception {
		if (args.length != 1) return;
		String fileName = args[0];
		List<String> dirs = Files.lines(Path.of("/etc/fetch")).toList();
		Search search = new Search(dirs);
		List<String> paths = search.search(fileName);
		if (paths == null) {
			System.out.printf("File '%s' not found.\n", fileName);
			return;
		}
		int code = 0;
		if (paths.size() > 1) {
			int count = 0;
			int size = paths.size();
			int digitCount = digitCount(size);
			var fmt = new StringBuilder("%");
			fmt.append(digitCount).append("d: %s%n");
			for (String path: paths)
				System.out.printf(fmt.toString(), count++, path);
			System.out.print("Which one? ");
			try (var scanner = new Scanner(System.in)) {
				String word = scanner.next();
				try {
					code = Integer.valueOf(word);
				} catch (NumberFormatException e) {
					System.out.printf("%c\n", 128544);
					System.exit(0);
				}
			}
			if (code < 0 || code >= paths.size()) {
				System.out.printf("%c\n", 128544);
				System.exit(0);
			}
		}
		try {
			var builder = new ProcessBuilder("subl", paths.get(code));
			Process process = builder.start();
			process.waitFor();
		} catch (Exception e) {
			System.out.println("Fatal error....");
		}
	}
}
