package movie;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/*
T1001/유지호/A1/2/12000.0/M
T1002/한예린/R1/3/14000.0/D
T1003/송민준/H1/1/15000.0/N
*/
 
interface Ipo {
	void input();
	void process();
	void output();
}

// data class
class Theater{
	// Field
	// 입력 : 예매번호num,이름name,영화코드code,
	// 관람인원numOv,기본요금fare,시간대코드timeCode 
	private String num;
	private String name;
	private String code;
	private double numOv;
	private double fare;
	private String timeCode;
	// 출력 : 영화명mov,총요금tot,할증액sur,
	// 최종결제금액payTot,시간대명timeNmae
	private String mov;
	private double tot;
	private double sur;
	private double payTot;
	private String timeName;
	
	// Constructor
	public Theater(String num, String name, String code, double numOv, double fare, String timeCode) {
		this.num = num;
		this.name = name;
		this.code = code;
		this.numOv = numOv;
		this.fare = fare;
		this.timeCode = timeCode;
	}

	// Getter, Setter
	public String getNum() {
		return num;
	}
	public void setNum(String num) {
		this.num = num;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public double getNumOv() {
		return numOv;
	}
	public void setNumOv(double numOv) {
		this.numOv = numOv;
	}
	public double getFare() {
		return fare;
	}
	public void setFare(double fare) {
		this.fare = fare;
	}
	public String getTimeCode() {
		return timeCode;
	}
	public void setTimeCode(String timeCode) {
		this.timeCode = timeCode;
	}
	public String getMov() {
		return mov;
	}
	public void setMov(String mov) {
		this.mov = mov;
	}
	public double getTot() {
		return tot;
	}
	public void setTot(double tot) {
		this.tot = tot;
	}
	public double getSur() {
		return sur;
	}
	public void setSur(double sur) {
		this.sur = sur;
	}
	public double getPayTot() {
		return payTot;
	}
	public void setPayTot(double payTot) {
		this.payTot = payTot;
	}
	public String getTimeName() {
		return timeName;
	}
	public void setTimeName(String timeName) {
		this.timeName = timeName;
	}

	// toString
	@Override
	public String toString() {
		return "Theater [num=" + num + ", name=" + name + ", code=" + code + ", numOv=" + numOv + ", fare=" + fare
				+ ", timeCode=" + timeCode + ", mov=" + mov + ", tot=" + tot + ", sur=" + sur + ", payTot=" + payTot
				+ ", timeName=" + timeName + "]";
	} 
}

// process class
class TheaterPro implements Ipo {
	// Arrays.sort(vo.setPayTot, Collections.reverseOrder());
	List<Theater> theaList = new ArrayList<>();
	
	@Override
	public void input() {
		Scanner in = new Scanner (System.in);
		System.out.println("입력:예매번호/이름/영화코드/관람인원/기본요금/시간대코드\n공백은 '/' 로 구분한 다음, 엔터를 두 번 눌러주세요.");
		
		// 입력 : 예매번호num,이름name,영화코드code,
		// 관람인원numOv,기본요금fare,시간대코드timeCode 
		while (true) {
			String line      = in.nextLine();
			if (line.isEmpty())
			break;
			
		String [] li    = line.trim().split("/");
		String num      = li[0].trim();
		String name     = li[1].trim();
		String code     = li[2].trim();
		double numOv    = Double.parseDouble(li[3].trim());
		double fare     = Double.parseDouble(li[4].trim());
		String timeCode = li[5].trim();
		
		Theater theater = new Theater(num, name, code, numOv, fare, timeCode);
		theaList.add(theater);
		}
	}

	@Override
	public void process() {
	// 출력 : 영화명mov,총요금tot,할증액sur,
	// 최종결제금액payTot,시간대명timeNmae
		for (Theater vo : theaList) {
			// 총요금       = 기본요금 * 관람인원
			vo.setTot(vo.getFare() * vo.getNumOv());
			// 최종결제금액 = 총요금 + 할증액
			vo.setPayTot(vo.getTot() + vo.getSur());
			// 시간대명     = M:조조, D:일반, N:심야
			//               M:조조 0%, D:일반 5%, N:심야 10%
			// 할증액       = 시간대코드에 따라 총요금의 비율 적용
			double rate = 0;
			String timeName = "";
			switch (vo.getTimeCode().toUpperCase()) {
				case "M": timeName = "조조"; rate = 0.0; break;
				case "D": timeName = "일반"; rate = 0.05; break;
				case "N": timeName = "심야"; rate = 0.10; break;
			}
			vo.setTimeName(timeName);
			vo.setSur(vo.getTot() * rate);
			
			// 영화명       = A1:액션대작, R1:로맨스극장, C1:코미디쇼, H1:공포특집
			String mov = "";
			switch (vo.getCode().toUpperCase()) {
			case "A1" : mov = "액션대작"; break;
			case "R1" : mov = "로맨스극장"; break;
			case "C1" : mov = "코미디쇼"; break;
			case "H1" : mov = "공포특집"; break;
			}
			vo.setMov(mov);
		}
		Collections.sort(theaList, (a, b) -> Double.compare(b.getPayTot(), a.getPayTot()));
		
	}

	@Override
	public void output() {
		System.out.println("[예매번호] [이름] [영화명] [총요금] [할증액] [최종결제금액] [시간대명]");
		String fmt =             "[%s] [%s] [%s] [%.2f원] [%.2f원] [%.2f원] [%s]\n";
		for (Theater theater : theaList) {
			System.out.printf(fmt, 
					theater.getNum(),
					theater.getName(),
					theater.getMov(),
					theater.getTot(),
					theater.getSur(),
					theater.getPayTot(),
					theater.getTimeName());
		}
	}
}


public class Movie {

	public static void main(String[] args) {
		TheaterPro pro = new TheaterPro();
		pro.input();
		pro.process();
		pro.output();
	}


}
