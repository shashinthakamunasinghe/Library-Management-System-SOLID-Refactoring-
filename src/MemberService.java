import java.util.List;

public class MemberService {

    private List<Member> members;

    public MemberService(List<Member> members) {

        this.members = members;
    }

    // Register Member
    public void registerMember(Member member) {

        members.add(member);

        System.out.println(
                "Member registered: " + member.getName());
    }

    public List<Member> getMembers() {
        return members;
    }
}