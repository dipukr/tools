import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class Clean {
	public static void main(String[] args) {
		File dir = new File(".");
		for (File file: dir.listFiles()) {
			String fileName = file.getName();
			if (fileName.endsWith(".class") || 
				fileName.endsWith(".out") ||
				fileName.endsWith(".jar") ||
				fileName.endsWith(".o")) {
				file.delete();
			}
			if (file.isFile() && file.canExecute()) {
				String filePath = file.getAbsolutePath();
				try (Stream<String> stream = Files.lines(Path.of(filePath))) {
					var first = stream.findFirst();
					if (first.isPresent() && first.get().startsWith("#!"));
					else file.delete();
				} catch (Exception e) {
					file.delete();
				}
			}
		}
	}
}