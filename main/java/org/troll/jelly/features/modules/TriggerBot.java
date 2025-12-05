package org.troll.jelly.features.modules;

import org.troll.jelly.JellyV1;
import org.troll.jelly.features.Module;

public class TriggerBot extends Module { // 모듈 상속받기 (따까리클래스 복사)
    public TriggerBot() {
        // 초기화를 위해 super(따까리 주인님 클래스) 호출
        // super를 쓸 때 주의점: super() 메소드는 첫 줄에서 실행해야한다.
        // 예를 들어:
        /*

        addSettings(keySetting);
        super(...초가화 메소드);
        이지랄하면 안됨

        맞는 순서:
        super(...초가화 메소드);
        addSettings(keySetting);

        */
        super("TriggerBot", "Automatically attacks target", Module.Category.COMBAT);
    }

    // 이제 onTick이 자동완성으로 댐 (Module클래스에서 상속 받았으니까)
    // @Override는 상속받은 클래스거를 받아와서 쓴다고 보면 됨
    // Module 원본에서 기능추가시 모든 모듈에서 똑같은 기능이 실행되기 때문에 @Override로 받아서 자기자신 모듈코드만 사용
    // 근데 이건 누가 자동으로 실행하냐? 바로 이벤트 핸들러임

    @Override
    public void onTick() {
        super.onTick();
        if (JellyV1.getMC() == null) return;
        if (JellyV1.getMC().player == null) return;




    }
}
