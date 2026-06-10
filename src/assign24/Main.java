package assign24;

import java.io.File;
import java.io.IOException;

public class Main {
	public static void main(String[] args) {
		File fileObj = new File("/home/mingyu/바탕화면/example01.txt");
		try {
			boolean success = fileObj.createNewFile();
			if(success) {
				System.out.println("파일 생성 성공");
			}
			else {
				System.out.println("파일 생성 실패");
			}
		}
		catch(IOException e) {
			System.out.println(e);
		}
	}

}



