import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class Search {

	private Map<String, List<String>> filePaths = new HashMap<>();

	public Search(List<String> dirs) {
		for (String dir: dirs) {
			File root = new File(dir);
			walk(root);
		}
	}

	public List<String> search(String fileName) {
		return filePaths.get(fileName);
	}

	public void walk(final File root) {
		var queue = new LinkedList<File>();
		queue.offer(root);
		while (queue.isEmpty() == false) {
			File file = queue.poll();
			if (file.isDirectory()) {
				for (File elem: file.listFiles())
					queue.offer(elem);
			} else {
				String fileName = file.getName();
				String filePath = file.getAbsolutePath();
				if (filePaths.containsKey(fileName))
					filePaths.get(fileName).add(filePath);	
				else {
					List<String> paths = new ArrayList<>();
					paths.add(filePath);
					filePaths.put(fileName, paths);
				}
			}
		}
	}
}
