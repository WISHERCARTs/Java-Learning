package Fitness;

import java.util.Objects;

public class Member {
	public String name;
	public String memberId;
	
	public Member(String name, String memberId) {
		this.name = name;
		this.memberId = memberId;
		
	}
	public String getName() {
		return name;
	}
	
	public String getMemberId() {
		return memberId;
	}
	
	@Override
	public String toString() {
		return "Member: Name=" + name + ", ID=" + memberId;
	}
	
	// จำเป็นสำหรับการใช้ Member เป็น key ใน Map
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Member)) return false;
        Member member = (Member) o;
        return memberId.equals(member.memberId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(memberId);
    }
}
