public class Member {
    private String memberId;
    private String name;
    private String type; // Student / Staff

    public Member(String memberId, String name, String type) {
        this.memberId = memberId;
        this.name = name;
        this.type = type;
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getType() { return type; }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s)", memberId, name, type);
    }
}
