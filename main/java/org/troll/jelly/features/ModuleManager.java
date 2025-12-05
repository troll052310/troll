package org.troll.jelly.features;

import meteordevelopment.orbit.EventHandler;
import org.troll.jelly.event.impl.KeyEvent;
import org.troll.jelly.features.gui.ClickGui;
import org.troll.jelly.features.modules.GuiModule;
import org.troll.jelly.features.modules.TriggerBot;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {

    // 모듈 관리를 위한 리스트인데, 마찬가지로 private static 써서 바뀌지 않고 정적으로 선언
    // 이 리스트가 먼저 생성돼야 addModules()가 null 없이 작동함
    private static final List<Module> modules = new ArrayList<>();
    // final 선언 했는데 어떻게 모듈을 넣냐? 라고 할 수 있는데
    // 이 변수는 리스트 객체이기 때문에 리스트 객체 자체(= new ArrayList<>();) 처럼 객체를 덮어씌우진 못 함
    // 근데 모듈은 modules 참조 후 modules.add(모듈) 이런 식으로 리스트 안의 값이라 바꿀 수 있다

    static {
        // static 블록은 클래스 로딩될 때 단 한 번 실행됨
        // 즉 마크 켜지면 자동으로 모듈이 추가된다
        addModules();

        // 자동이 싫으면 addModules()를 public로 바꾸고 메인클래스 onInitialize 메소드에서 addModules(); 를 실행하면 됨
        // JellyV1에서 onInitialize() 안에 ModuleManager.addModules(); 를 실행하면 같은 효과임
    }


    public static List<Module> getModules() {
        return modules;
    }


    private static void addModules() {


        modules.add(new TriggerBot());
        modules.add(new GuiModule());

    }
    @EventHandler
    private void onKey(KeyEvent event) {

    }
}
