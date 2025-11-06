package h3;

public class H3_main {
	public static void main(String[] args) {
		int max = 50;
		int fix = 40;
		int wartend = 10;
		boolean istVoll = false;
		if (max - fix > wartend) {
			fix = fix + wartend;
			wartend = 0;
		}
		if (max > fix && max - fix < wartend) {
			wartend = wartend - (max - fix);
			fix = max;
		}
		istVoll = max <= fix;
		System.out.println(fix);
		System.out.println(wartend);
	}
}
