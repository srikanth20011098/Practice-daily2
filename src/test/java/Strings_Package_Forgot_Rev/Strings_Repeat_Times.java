package Strings_Package_Forgot_Rev;

public class Strings_Repeat_Times {
	public static void main(String[] args) {

		String str1 = "Khabib_Nurmagomedov";
		str1 = str1.toUpperCase();

		char[] chars = str1.toCharArray();
		boolean visited[] = new boolean[chars.length];

		for (int i = 0; i < chars.length; i++) {
			
			int count = 1;
			
			if (visited[i]) {
				continue;
			}
			
			for(int j= i+1; j<chars.length; j++) {
				if(chars[i] == chars[j]) {
					count++;
					visited[j] = true;
				}
			}
			
			if(count > 1) {
				System.out.println(chars[i]+ " - " + count + " Times");
			}
		}

	}

}
