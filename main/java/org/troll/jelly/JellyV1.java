package org.troll.jelly;

import meteordevelopment.orbit.EventBus;
import meteordevelopment.orbit.IEventBus;
import net.fabricmc.api.ModInitializer;
import net.minecraft.client.MinecraftClient;
import org.troll.jelly.features.gui.ClickGui;

import java.lang.invoke.MethodHandles;

public class JellyV1 implements ModInitializer {
    private static final IEventBus EVENTBUS = new EventBus();

    @Override
    public void onInitialize() {
        // 마크 창 시작 지점에서 실행될 메소드임
        // 여기서 모듈, GUI 등 초기화 후 로딩 끝나는거

        // this (자기자신)를 메인 클래스 인스턴스 변수에 대입
        INSTANCE = this;
        MC = MinecraftClient.getInstance();
        EVENTBUS.registerLambdaFactory("org.troll.jelly", (lookupInMethod, klass) -> (MethodHandles.Lookup) lookupInMethod.invoke(null, klass, MethodHandles.lookup()));


        System.out.println("\n██████   ██████ ███████████    █████               ███████████\n" +
                "▒▒██████ ██████ ▒█▒▒▒███▒▒▒█  ███▒▒▒███            ▒▒███▒▒▒▒▒▒█\n" +
                " ▒███▒█████▒███ ▒   ▒███  ▒  ███   ▒▒███            ▒███   █ ▒ \n" +
                " ▒███▒▒███ ▒███     ▒███    ▒███    ▒███ ██████████ ▒███████   \n" +
                " ▒███ ▒▒▒  ▒███     ▒███    ▒███    ▒███▒▒▒▒▒▒▒▒▒▒  ▒███▒▒▒█   \n" +
                " ▒███      ▒███     ▒███    ▒▒███   ███             ▒███  ▒    \n" +
                " █████     █████    █████    ▒▒▒█████▒              █████      \n" +
                "▒▒▒▒▒     ▒▒▒▒▒    ▒▒▒▒▒       ▒▒▒▒▒▒              ▒▒▒▒▒       \n" +
                "                                                               \n" +
                "                                                               \n" +
                "                                                               ");

        }


    // private로 선언한 이유: final 변수처럼 값이 바뀌면 안 되는데
    // 위 onInitialize 메소드에서 마크 실행시 한 번만 대입 후 바뀌면 안 되는 싱글톤 인스턴스기 때문
    // 즉 private로 외부에서 해당 변수 재대입을 사전 차단
    private static JellyV1 INSTANCE;
    private static MinecraftClient MC; // 마찬가지로 MC도 덮어쓰기 하면 안 되니까 private 선언 후 public static 메소드로 참조하게 하기

    // 인스턴스 참조로 얻는 메소드
    // 이 메소드 존재 이유가 위 private 정적 인스턴스를 얻기 위함
    // private -> 외부클래스에서 못 건듬
    // 변수 재대입은 막아야 하지만 외부에서 참조는 해야 하기 때문에
    // public static 메소드로 직접 private 인스턴스에 대입은 막되, 메소드의 반환값으로 인스턴스를 얻을 수 있다
    public static JellyV1 getInstance() {
        return INSTANCE;
    }

    // Jelly INSTANCE와 마찬가지로 mc도 덮어씌우면 안 되니까 똑같이 public static 메소드로 얻기만 가능하게 함
    public static MinecraftClient getMC() {
        return MC;
    }
    public static boolean nullCheck() {
        return getMC().player == null || getMC().world == null;
    }
    public static IEventBus getEventBus() {
        return EVENTBUS;
    }

}