import java.io.BufferedReader;
import java.io.FileReader;

public class ListAll {

	public static void main(String[] args) throws Exception {

		String filePath = "C:\\Users\\katak\\OneDrive\\Desktop\\new.txt";

		BufferedReader obj = new BufferedReader(new FileReader(filePath));

		String line;

		while ((line = obj.readLine()) != null) {

			System.out.println(line);
		}

		obj.close();
		
		
		
		
		
		
		

	}

}
