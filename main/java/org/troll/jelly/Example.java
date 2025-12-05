package org.troll.jelly;

public class Example {

    // ========공부용으로 막아둠========

    /*
    private void onUpdate() { // UpdateEvent 있다고 가정
        // Null 체크
        if (JellyV1.getInstance() == null) return; // 이렇게 인스턴스를 얻을 순 있지만
        JellyV1.INSTANCE = new JellyV1(); // 실수로 Jelly 인스턴스(메인클래스)를 덮어씌울 일이 없음 <- !!!중요!!!
        // 핑크색에 마우스 올리면 private라 접근 못 한다고 뜨지?
        // getInstance()는 단순히 인스턴스를 얻기만 할수 있지만
        // 내부필드 INSTANCE에 변수를 대입(= new JellyV1();)은 차단됨
    }
     */
}
