package apartment;
/*
101-1201/김도윤/250/18/50000/A
102-1502/이하린/310/22/65000/B
103-1803/박서아/420/30/80000/C
*/

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

interface Ipo{
	void input();
	void process();
	void output();
}

// data class
class Apt {
	// Field
	// 동호수num, 세대주명name, 전기사용량elec, 수도사용량water
	// 기본관리비cost, 평형코드 code 
	private String num; 
	private String name;
	private int    elec;
	private int    water;
	private int    cost;
	private String code;
	// 출력
	// 전기요금elecPay, 수도요굼waterPay
	// 총관리비costTot, 평형명codeName
	private int    elecPay;
	private int    waterPay;
	private int    costTot;
	private String codeName;
	
	// Constructor
	public Apt(String num, String name, int elec, int water, int cost, String code) {
		this.num = num;
		this.name = name;
		this.elec = elec;
		this.water = water;
		this.cost = cost;
		this.code = code;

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
	public int getElec() {
		return elec;
	}
	public void setElec(int elec) {
		this.elec = elec;
	}
	public int getWater() {
		return water;
	}
	public void setWater(int water) {
		this.water = water;
	}
	public int getCost() {
		return cost;
	}
	public void setCost(int cost) {
		this.cost = cost;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public int getElecPay() {
		return elecPay;
	}
	public void setElecPay(int elecPay) {
		this.elecPay = elecPay;
	}
	public int getWaterPay() {
		return waterPay;
	}
	public void setWaterPay(int waterPay) {
		this.waterPay = waterPay;
	}
	public int getCostTot() {
		return costTot;
	}
	public void setCostTot(int costTot) {
		this.costTot = costTot;
	}
	public String getCodeName() {
		return codeName;
	}
	public void setCodeName(String codeName) {
		this.codeName = codeName;
	}

	// toString
	@Override
	public String toString() {
		return "Apt [num=" + num + ", name=" + name + ", elec=" + elec + ", water=" + water + ", cost=" + cost
				+ ", code=" + code + ", elecPay=" + elecPay + ", waterPay=" + waterPay + ", costTot=" + costTot
				+ ", codeName=" + codeName + "]";
	}
}

// process class
class AptT implements Ipo {

	List<Apt> aptList = new ArrayList<>();
	
	@Override
	public void input() {
		Scanner in = new Scanner(System.in);
		System.out.println("입력:동호수/세대주명/전기사용량/수도사용량/기본관리비/평형코드\n공백은 '/' 로 구분한 다음, 엔터를 두 번 눌러주세요.");
		
		while (true) {
		String line      = in.nextLine();
		if (line.isEmpty())
			break;
		String[] li      = line.trim().split("/");
		String num       = li[0].trim();
		String name      = li[1].trim();
		int    elec      = Integer.parseInt(li[2].trim());
		int    water     = Integer.parseInt(li[3].trim());
		int    cost      = Integer.parseInt(li[4].trim());
		String code      = li[5].trim();
		
		Apt apt = new Apt(num, name, elec, water, cost, code);
		aptList.add(apt);
		}
		
	}

	@Override
	public void process() {
		// 동호수num, 세대주명name, 전기사용량elec, 수도사용량water
		// 기본관리비cost, 평형코드 code 
		// 전기요금elecPay, 수도요굼waterPay
		// 총관리비costTot, 평형명codeName
		for (Apt vo : aptList) {
			// 전기요금 = 전기사용량 * 120
			vo.setElecPay(vo.getElec() * 120);
			// 수도요금 = 수도사용랑 * 900
			vo.setWaterPay(vo.getWater() * 900);
			// 총관리비 = 기본관리비 + 전기요금 + 수도요금
			vo.setCostTot(vo.getCost() + vo.getWaterPay() + vo.getElecPay());
			// 평형명   = A:20평형, B:30평형, C:40평형, D:50평형
			String code = vo.getCode().toUpperCase();
			String codeName = "";
			switch(code) {
				case "A": codeName = "20평형"; break;
				case "B": codeName = "30평형"; break;
				case "C": codeName = "40평형"; break;
				case "D": codeName = "50평형"; break;
				default:  codeName = "기타";
			
			}
			vo.setCodeName(codeName);
		}
		
		
		
	}

	@Override
	public void output() {
		System.out.println("[동호수] [세대주명] [전기요금] [수도요금] [총관리비] [평형명]");
		String fmt = "[%s] [%s] [%,d원] [%,d원] [%,d원] [%s]\n";
		for (Apt apt : aptList) {
			System.out.printf(fmt,
					apt.getNum(),
					apt.getName(),
					apt.getElecPay(),
					apt.getWaterPay(),
					apt.getCostTot(),
					apt.getCodeName());
		
		}
	}
}	

public class Apartment {

	public static void main(String[] args) {
		AptT apt = new AptT();
		apt.input();
		apt.process();
		apt.output();
		
		}

	}

