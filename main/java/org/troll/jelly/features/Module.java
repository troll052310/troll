package org.troll.jelly.features;

public class Module {

    // 모듈을 추가할 때 필수적인 것들 부터 필드 생성
    // extends Module를 쓰면, 해당 클래스는 Module의 따까리 클래스, 즉 Module의 복제본이 됨
    // 그러니 지금 이 클래스는 틀만 잡는 용도고, 진짜 모듈 구현은 모듈클래스가 하니까
    // 밑에처럼 모듈 정보들을 만들면 된다

    // 얘네는 !!!절대!!! static으로 하면 안 되는 이유
    // static 필드는 모듈클래스가 복사해도 똑같이 남음
    // 즉 static으로 이름을 지으면 이 클라이언트 모든 모듈 이름이 똑같아지는 개병신짓이 됨
    private String name = "", description = ""; // 혹시 모르니 ""로 초기화 (null방지)
    private Category category = null;
    //                          ^^^ 이걸 null로 한 이유: 카테고리가 없으면 당연히 제대로 동작을 안 할테니
    //                          null초가화로 실수시 어디가 원인인지 로그에서 뜨도록 null 대입.

    // 모듈 상태 변수들
    private boolean enabled = false;// 모듈 켜져 있는지 상태 확인용(false로 초기화. 모듈들은 처음에 꺼져있으니까
        public int bind = -1;

    // 모듈 켜기/끄기 메소드들
    // public인 이유? 모듈은 외부에서도 껐다 켰다 해야함 (Config 로드시 등등)
    public boolean isEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    // 간단한 이벤트 핸들러용 메소드
    public void onTick() {} // 마찬가지로 얜 따까리모듈에서 실행해야 하니 일단 틀만 잡고 내부 본문은 비워놓기.

    // 카테고리 생성 private하면 안 됨
    // protected는, extends로 따까리가 된 클래스는 참조가 되는데 그 외 외부에선 private처럼 참조 불가
    // public은 어디서나 됨. 이건 public이 적절할 듯
    public enum Category {
        CYSTAL ("Cystal"),
        COMBAT("Combat"),
        MOVEMENT("Movement"),
        VISUAL("Visual"),
        CLIENT("Client"); // 마지막은 ;


        // 아래는 카테고리 enum 기본 세팅 몰라도됨
        // 마찬가지로 바꾸면 안 되니 private로 선언 후 아래 public 접근 getCategoryName로 이름 "얻기"만 가능하게
        // 하지만 Self destruct할때 모듈 이름을 지우고 싶다면: setter메소드를 쓰면 됨 (setCategoryName)
        private String categoryName = "";

        public String getCategoryName() {
            return this.categoryName;
        }

        // setter 메소드                   VVV 바꿀 이름 매개변수로 받기
        public void setCategoryName(String name) { // 이건 단순히 이름을 바꾸는 것이기에 void 선언(반환값 없음)
            this.categoryName = name;
        }

        Category(String name) {
            this.categoryName = name;
        }
    }

    // 모듈 생성자에서 정보 변수들 초기화 및 등록
    public Module(String name, String description, Category category) {
        this.name = name;
        this.description = description;
        this.category = category;

        // 여기서 this를 쓴 이유
        // 보면 매개변수와, 상단에 초기화용으로 선언된 변수들이 이름이 같음
        // 즉, 컴퓨터는 정확히 같은 이름의 변수들 중 어떤 변수에 어떤 변수를 넣을지 혼자서 판단을 못 하니
        // this(자기자신)에 있는 "초기화 대상 변수" 에다가 매개변수(괄호안에 있는거)를 대입
        // 즉 this.name = name;는, 자기 이름을 괄호안에서 받아온 새 이름으로 대입 한다는 뜻을 정확히 컴퓨터에게 알려줌
        // 하지만 괄호 이름이 newName 등 기존 변수 이름과 다르면 굳이 this를 직접 쓸 필요는 없음(컴파일러가 컴파일된 jar에서 알아서 바꿔줌)
    }

    public void onEnable() {} // 모듈 켤 때 실행할 코드들 (대표적으로 이벤트 핸들러 등록)
    public void onDisable() {} // 모듈 끌 때 실행할 코드들 (대표적으로 이벤트 핸들러 해제)
}
