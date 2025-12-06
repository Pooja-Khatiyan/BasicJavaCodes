package programForInterview;

import java.util.ArrayList;
import java.util.List;

public class Methods {

	public List<String> getEmployee() {
		String em1 = "Pooja";
		String em2 = "Anshul";
		List<String> empList = new ArrayList<>();
		empList.add(em2);
		empList.add(em1);
		return empList;
	}

	public void getEmployees() {
		String em1 = "Pooja";
		String em2 = "Anshul";
		List<String> empList = new ArrayList<>();
		empList.add(em2);
		empList.add(em1);
		System.out.println(empList);
	}

	public static void main(String[] args) {
		Methods obj = new Methods();
		List<String> el = obj.getEmployee();
		el.add("Hello");
		el.add(null);
		System.out.println(el);

		obj.getEmployees();
	}

}
