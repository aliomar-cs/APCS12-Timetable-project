import java.io.*;
import java.util.*;

public class TestDriver {
	
	private static final int LAST_ID = 1869;

	public static void main(String[] args) throws IOException {
		
		int[] studentsWithNCourses = new int[8];
		
		SystemManager sm = new SystemManager();
		sm.initializeStudentTables();
		//sm.printTable();
		/*
		for (int i = 8; i >= 1; i--) {
			studentsWithNCourses[8 - i] = sm.printStudentTables(i);
		}
		*/
		
		//sm.printStudentOne();
		
		System.out.println("Requested courses placed: " + sm.percentCoursesSatisfied() + "%");
		for (int i = 8; i >= 1; i--) {
			System.out.println(i + "/8: " + sm.percentStudentsSatisfied(i, false) + "%");
		}
		System.out.println("8/8 Including Alternates: " + sm.percentStudentsSatisfied(8, true) + "%");
		
		/*
		for (int i = 8; i >= 1; i--) {
			System.out.println("Students with " + i + " courses according to Jayden's method: " + studentsWithNCourses[8 - i]);
		}
		*/
		//sm.printStudentTables(8);
		
		sm.printTable();
		
		sm.printOneStudentTable(1499);
		
	} // main
 
} // SchoolTimetable