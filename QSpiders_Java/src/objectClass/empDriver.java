package objectClass;

class emp {
	int eid;
	String name;

	emp(int eid, String name) {
		this.eid = eid;
		this.name = name;
	}

	// @override the toString method of Object class
	public String toString() {
		return "Employee ID : " + eid + ", Employee Name : " + name;
	}

	// @override the equals method of Object class
	public boolean equals(Object o) {
		emp e = (emp) o;
		return this.eid == e.eid;
	}
}

public class empDriver {
	public static void main(String[] args) {
		emp e = new emp(1, "Dingaaa");
		System.out.println(e);
		emp e1 = new emp(2, "Dingann");
		System.out.println(e1);
		System.out.println(e.equals(e1));
		System.out.println(e.hashCode());
		System.out.println(e1.hashCode());
	}
}
