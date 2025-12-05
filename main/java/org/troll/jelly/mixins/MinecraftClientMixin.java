package org.troll.jelly.mixins;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.troll.jelly.JellyV1;
import org.troll.jelly.features.Module;
import org.troll.jelly.features.ModuleManager;
import org.troll.jelly.features.gui.ClickGui;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin {

    // 매우 간단한 직접 호출형 이벤트 핸들러
    @Inject(method = "tick", at = @At("HEAD"))
    private void onTick(CallbackInfo ci) {
        if (JellyV1.nullCheck()) return;// null 체크 필수
        if (ClickGui.INSTANCE == null) {
            ClickGui.INSTANCE = new ClickGui();
            JellyV1.getEventBus().subscribe(ClickGui.INSTANCE);

        }
        for (Module module : ModuleManager.getModules()) { // 모든 등록된 모듈을 반복문으로 돌면서 하나씩 onTick() 실행
            if (module == null) continue; // 혹시 모르니 모듈이 null이면 스킵후 반복문 재개
            if (!module.isEnabled()) continue;
            module.onTick(); // 이제 모든 등록된 모듈 onTick이 매 틱마다 실행됨
        }
    }
}
