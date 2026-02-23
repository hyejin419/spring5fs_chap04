package spring;

import org.springframework.beans.factory.annotation.Autowired;

public class ChangePasswordService {

    // AppCtx 클래스의 @Bean 설정 메서드에서 의존 주입하는 코드 삭제 (확인!)
    @Autowired
    private MemberDao memberDao;

    public void changePassword(String email, String oldPwd, String newPwd) {
        Member member = memberDao.selectByEmail(email);
        if (member == null)
            throw new MemberNotFoundException();

        member.changePassword(oldPwd, newPwd);

        memberDao.update(member);
    }

    public void setMemberDao(MemberDao memberDao) {
        this.memberDao = memberDao;
    }
}