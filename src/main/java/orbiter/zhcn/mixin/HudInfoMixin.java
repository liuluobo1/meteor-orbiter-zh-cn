package orbiter.zhcn.mixin;

import orbiter.zhcn.ZhText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** 20 个重写了 getInfoString() 的 Orbiter 模块；只改写它们自己的 HUD 状态文本。 */
@Mixin(targets = {
    "orbiter.modules.PingSpoof",
    "orbiter.modules.combat.AimAssistPlus",
    "orbiter.modules.combat.AutoTotemPlus",
    "orbiter.modules.combat.BowAssist",
    "orbiter.modules.combat.CrossbowAssist",
    "orbiter.modules.combat.OutOfReach",
    "orbiter.modules.combat.ShieldAssist",
    "orbiter.modules.combat.SpearAssist",
    "orbiter.modules.combat.TridentAssist",
    "orbiter.modules.misc.AutoFind",
    "orbiter.modules.misc.AutoLogin",
    "orbiter.modules.misc.ClientSideThings",
    "orbiter.modules.misc.EnchCracker",
    "orbiter.modules.movement.Noclip",
    "orbiter.modules.movement.SlimeJump",
    "orbiter.modules.render.BlockSpoof",
    "orbiter.modules.render.ViewBlocks",
    "orbiter.modules.world.BedDefender",
    "orbiter.modules.world.DeathOverride",
    "orbiter.modules.world.EntitySpammer"
})
public abstract class HudInfoMixin {
    @Inject(method = "getInfoString", at = @At("RETURN"), cancellable = true)
    private void zh$infoString(CallbackInfoReturnable<String> cir) {
        String translated = ZhText.moduleInfo(cir.getReturnValue());
        if (translated != null) cir.setReturnValue(translated);
    }
}
