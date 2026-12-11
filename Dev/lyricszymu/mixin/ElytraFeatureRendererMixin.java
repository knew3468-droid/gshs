package Dev.lyricszymu.mixin;

import Dev.lyricszymu.render.DanteWingsCosmetic;
import net.minecraft.class_10034;
import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_979;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_979.class})
public abstract class ElytraFeatureRendererMixin {
   @Inject(
      method = {"method_17161"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private void lyricszymu$replaceVanillaElytra(class_4587 var1, class_11659 var2, int var3, class_10034 var4, float var5, float var6, CallbackInfo var7) {
      if (var4 instanceof class_10055 var8) {
         class_310 var9 = class_310.method_1551();
         if (var9 != null && var9.field_1724 != null) {
            if (var8.field_53528 == var9.field_1724.method_5628() && DanteWingsCosmetic.canUseDanteWings()) {
               var7.cancel();
            }

         }
      }
   }
}
