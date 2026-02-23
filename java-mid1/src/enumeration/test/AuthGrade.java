package enumeration.test;

public enum AuthGrade {
    GUEST(1, "손님"),
    LOGIN(2, "로그인 회원"),
    ADMIN(3, "관리자");

    private final int level;
    private final String decription;

    AuthGrade(int level, String decription) {
        this.level = level;
        this.decription = decription;
    }

    public String getDecription() {
        return decription;
    }

    public int getLevel() {
        return level;
    }
}
