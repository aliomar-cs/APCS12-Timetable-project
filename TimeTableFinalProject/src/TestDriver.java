import java.io.*;
import java.util.*;

public class TestDriver {
	
	private static final int LAST_ID = 1869;

	public static void main(String[] args) throws IOException {
		
		int[] studentsWithNCourses = new int[8];
		
		SystemManager sm = new SystemManager();
		sm.initializeStudentTables();
		sm.getTimetable().check50Percent();
		//sm.printTable();
		/*
		for (int i = 8; i >= 1; i--) {
			studentsWithNCourses[8 - i] = sm.printStudentTables(i);
		}
		*/
		
		//sm.printStudentOne();
		
		System.out.println("Requested courses placed: " + sm.percentCoursesSatisfied() + "%");
		System.out.println("8/8: " + sm.percentStudentsSatisfied(8) + "%");
		System.out.println("7/8 or above: " + sm.percentStudentsSatisfied(7) + "%");
		System.out.println("6/8 or above: " + sm.percentStudentsSatisfied(6) + "%");
		System.out.println("5/8 or above: " + sm.percentStudentsSatisfied(5) + "%");
		System.out.println("4/8 or above: " + sm.percentStudentsSatisfied(4) + "%");
		System.out.println("3/8 or above: " + sm.percentStudentsSatisfied(3) + "%");
		System.out.println("2/8 or above: " + sm.percentStudentsSatisfied(2) + "%");
		System.out.println("1/8 or above: " + sm.percentStudentsSatisfied(1) + "%");
		System.out.println("0/8 or above: " + sm.percentStudentsSatisfied(0) + "%");
		
		/*
		for (int i = 8; i >= 1; i--) {
			System.out.println("Students with " + i + " courses according to Jayden's method: " + studentsWithNCourses[8 - i]);
		}
		*/
		//sm.printStudentTables(8);
		
		sm.printTable();
		
		//sm.printOneStudentTable(8);
		
		sm.printMilestone2();
		
	} // main
 
} // SchoolTimetable