package library;

/*
101/최수빈/자바의정석/20260110/20260117/A
102/한지호/스프링입문/20260201/20260208/B
103/오세라/파이썬기초/20260301/20260308/C

 */


import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

interface Ipo {
	void input();
	void process();
	void output();
}

// Data class
class Lib {
	// 입력 Field
	// 회원번호(num), 이름(nmae), 도서명(book), 
	// 대출일(loan), 반납예정일(dueD), 회원구분(member)
	private String num;
	private String name;
	private String book;
	private int    loan;
	private int    dueD;
	private String member;
	//출력 : 대출일수(numLoan), 대출등급(rank), 회원구분명(memName)
	private int    numLoan;
	private String rank;
	private String memName;
	
	// Constructor, 생성자
	public Lib(String num, String name, String book, int loan, int dueD, String member) {
		this.num = num;
		this.name = name;
		this.book = book;
		this.loan = loan;
		this.dueD = dueD;
		this.member = member;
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
	public String getBook() {
		return book;
	}
	public void setBook(String book) {
		this.book = book;
	}
	public int getLoan() {
		return loan;
	}
	public void setLoan(int loan) {
		this.loan = loan;
	}
	public int getDueD() {
		return dueD;
	}
	public void setDueD(int dueD) {
		this.dueD = dueD;
	}
	public String getMember() {
		return member;
	}
	public void setMember(String member) {
		this.member = member;
	}
	public int getNumLoan() {
		return numLoan;
	}
	public void setNumLoan(int numLoan) {
		this.numLoan = numLoan;
	}
	public String getRank() {
		return rank;
	}
	public void setRank(String rank) {
		this.rank = rank;
	}
	public String getMemName() {
		return memName;
	}
	public void setMemName(String memName) {
		this.memName = memName;
	}

	// toString
	@Override
	public String toString() {
		return "Lib [num=" + num + ", name=" + name + ", book=" + book + ", loan=" + loan + ", dueD=" + dueD
				+ ", member=" + member + "]";
	}
	
	
}

// Process class
class LibR implements Ipo{

	private Lib lib;
	
	@Override
	public void input() {
		Scanner in = new Scanner(System.in);
		System.out.println("입력:회원번호/이름/도서명/대출일/반납예정일/회원구분\n공백은 '/' 로 구분해주세요.");
		
		String    line    = in.nextLine();
		String [] li      = line.trim().split("/");
		String    num     = li[0].trim();
		String    name    = li[1].trim();
		String    book    = li[2].trim();
		int       loan    = Integer.parseInt(li[3].trim());
		int       dueD    = Integer.parseInt(li[4].trim());
		String    member  = li[5].trim();
		
		lib = new Lib(num, name, book, loan, dueD, member);
		System.out.println(lib);
	}

	@Override
	public void process() {
		// 대출일수 - 현재날짜 기준으로 대출일로부터 지난 일수
		String loanStr = String.valueOf(lib.getLoan());
	    java.time.LocalDate loanDate = java.time.LocalDate.parse(loanStr, 
	                java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd"));
	    
	    // 현재 날짜 가져오기
	    java.time.LocalDate today = java.time.LocalDate.now();

	    // (현재날짜 - 대출일)
	    long diffDays = java.time.temporal.ChronoUnit.DAYS.between(loanDate, today);
	    lib.setNumLoan((int) diffDays);
		
		// 대출등급 = 7일 이하 정상, 8~14일 주의, 15일 이상 연체
		int days = lib.getNumLoan();
	    if (days <= 7) {
	        lib.setRank("정상");
	    } else if (days <= 14) {
	        lib.setRank("주의");
	    } else {
	        lib.setRank("연체");
	    }
	    
		// 회원구분명 = A:일반회원, B:우수회원, C:특별회원
	    Map<String, String> map = new HashMap<>();
		map.put("A", "일반회원");
		map.put("B", "우수회원");
		map.put("C", "특별회원");
		
		String lname = map.getOrDefault(lib.getMember(), "없음");
		lib.setMemName(lname);
	}

	@Override
	public void output() {
		System.out.println("[회원 번호] [이  름] [  도서명  ] [대출일수] [대출등급] [회원구분명]");
		String fmt =       "[   %s   ] [%s] [%s] [  %d일  ] [  %s  ] [ %s ]";
		System.out.printf(fmt, 
				lib.getNum(),
				lib.getName(),
				lib.getBook(),
				lib.getNumLoan(),
				lib.getRank(),
				lib.getMemName());
	}
	
}


public class Library {

	public static void main(String[] args) {
		LibR libR = new LibR();
		libR.input();
		libR.process();
		libR.output();
	}

}
