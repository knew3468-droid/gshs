package Dev.lyricszymu.gui;

import Dev.lyricszymu.config.ConfigManager;
import Dev.lyricszymu.config.LZConfig;
import Dev.lyricszymu.gui.theme.ThemeRenderer;
import Dev.lyricszymu.render.Gfx;
import Dev.lyricszymu.streambridge.StreamBridgeLicenseManager;
import Dev.lyricszymu.streambridge.ZymuKeyValidator;
import Dev.lyricszymu.util.Anim;
import Dev.lyricszymu.util.Col;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_332;

public final class ZymuExclusiveCosmeticSection {
   private ZymuExclusiveCosmeticSection() {
   }

   public static void appendTo(List<Ui.Widget> var0) {
      if (var0 != null) {
         var0.add(new ExclusiveSectionHeader("lyricszymu.section.zymu_cosmetics"));
         var0.add((new Ui.Card()).add(new DanteWingsRow()));
      }
   }

   public static boolean isLicenseUnlocked() {
      return StreamBridgeLicenseManager.isActivated() && ZymuKeyValidator.isValidForCurrentConfig();
   }

   private static void drawWingPreviewThumbnail(class_332 var0, float var1, float var2, float var3, boolean var4, boolean var5, float var6) {
      float var7 = ThemeRenderer.radius(7.0F, 2.5F);
      float var8 = var4 ? (var5 ? 1.0F : 0.82F) : 0.52F;
      if (var4 && var5) {
         Gfx.glow(var0, var1, var2, var3, var3, var7, 3.0F, Col.alpha(-43759, var6 * 0.28F));
      }

      Gfx.roundGradient(var0, var1, var2, var3, var3, var7, Col.alpha(var4 ? -15071220 : ThemeRenderer.getSurfaceBg(), var6 * 0.92F), Col.alpha(var4 ? -16119794 : ThemeRenderer.getSubPanelBg(), var6 * 0.92F));
      int var9 = var4 && var5 ? -37350 : (var4 ? -8774636 : ThemeRenderer.getBorder());
      Gfx.roundOutline(var0, var1, var2, var3, var3, var7, var4 && var5 ? 1.15F : 0.7F, Col.alpha(var9, var6 * (var4 ? 0.85F : 0.55F)));
      float var10 = var3 / 16.0F;
      float var11 = var1 + var3 * 0.5F;
      float var12 = var2 + var3 * 0.5F;
      int var13 = Col.alpha(-16054002, var6 * var8);
      int var14 = Col.alpha(-14147786, var6 * var8);
      int var15 = Col.alpha(-8779511, var6 * var8);
      int var16 = Col.alpha(-44032, var6 * var8);
      int var17 = Col.alpha(-12198, var6 * var8);

      for(int var18 = -1; var18 <= 1; var18 += 2) {
         vox(var0, var11, var12, var10, (float)var18 * 1.5F, -3.5F, 3.8F, 3.2F, var15);
         vox(var0, var11, var12, var10, (float)var18 * 3.0F, -4.4F, 3.2F, 2.6F, var16);
         vox(var0, var11, var12, var10, (float)var18 * 4.5F, -3.6F, 2.4F, 2.4F, var17);
         vox(var0, var11, var12, var10, (float)var18 * 2.2F, -1.6F, 3.6F, 1.8F, var16);
         vox(var0, var11, var12, var10, (float)var18 * 0.8F, -4.6F, 1.4F, 2.2F, var13);
         vox(var0, var11, var12, var10, (float)var18 * 1.6F, -5.6F, 1.4F, 1.4F, var14);
         vox(var0, var11, var12, var10, (float)var18 * 2.8F, -5.0F, 3.0F, 1.1F, var13);
         vox(var0, var11, var12, var10, (float)var18 * 5.2F, -5.8F, 1.6F, 1.1F, var13);
         vox(var0, var11, var12, var10, (float)var18 * 6.0F, -4.4F, 1.1F, 2.0F, var13);
         vox(var0, var11, var12, var10, (float)var18 * 1.6F, 1.4F, 2.4F, 2.6F, var15);
         vox(var0, var11, var12, var10, (float)var18 * 2.8F, 2.6F, 2.0F, 2.2F, var16);
         vox(var0, var11, var12, var10, (float)var18 * 1.1F, 1.8F, 1.0F, 2.6F, var13);
         vox(var0, var11, var12, var10, (float)var18 * 3.2F, 4.2F, 1.1F, 1.6F, var13);
      }

      Gfx.rect(var0, var11 - var10 * 0.9F, var12 - var10 * 2.4F, var10 * 1.8F, var10 * 4.8F, var14);
      Gfx.rect(var0, var11 - var10 * 0.45F, var12 - var10 * 1.1F, var10 * 0.9F, var10 * 2.2F, var17);
      if (!var4) {
         float var21 = 13.0F;
         float var19 = var1 + var3 - var21 - 2.0F;
         float var20 = var2 + var3 - var21 - 2.0F;
         Gfx.round(var0, var19, var20, var21, var21, 3.5F, Col.alpha(-15788246, var6 * 0.92F));
         Gfx.roundOutline(var0, var19, var20, var21, var21, 3.5F, 0.6F, Col.alpha(-10193781, var6 * 0.8F));
         drawLockIcon(var0, var19 + var21 * 0.5F, var20 + var21 * 0.5F, 7.2F, Col.alpha(-1906448, var6 * 0.92F));
      }

   }

   private static void vox(class_332 var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      float var9 = var4 >= 0.0F ? var1 + var4 * var3 : var1 + var4 * var3 - var6 * var3;
      float var10 = var2 + var5 * var3;
      Gfx.rect(var0, var9, var10, var6 * var3, var7 * var3, var8);
   }

   private static void drawLockIcon(class_332 var0, float var1, float var2, float var3, int var4) {
      float var5 = var3 * 0.82F;
      float var6 = var3 * 0.58F;
      float var7 = var1 - var5 * 0.5F;
      float var8 = var2 - var6 * 0.12F;
      float var9 = var5 * 0.64F;
      float var10 = var3 * 0.48F;
      Gfx.roundOutline(var0, var1 - var9 * 0.5F, var8 - var10 * 0.72F, var9, var10, var9 * 0.48F, Math.max(0.75F, var3 * 0.13F), var4);
      Gfx.round(var0, var7, var8, var5, var6, Math.max(1.0F, var3 * 0.16F), var4);
   }

   public static final class ExclusiveSectionHeader extends Ui.Widget {
      private final String key;
      private String cachedTitle;

      public ExclusiveSectionHeader(String var1) {
         this.key = var1;
      }

      protected float measure(float var1) {
         return 22.0F;
      }

      public void render(class_332 var1, float var2, float var3, double var4, double var6, float var8) {
         if (this.cachedTitle == null) {
            this.cachedTitle = Ui.tr(this.key).toUpperCase(Locale.ROOT);
         }

         boolean var9 = ZymuExclusiveCosmeticSection.isLicenseUnlocked();
         float var10 = var2 + this.x + 2.0F;
         float var11 = var3 + this.y + 10.0F;
         Gfx.text(var1, this.cachedTitle, Ui.FB, var10, var11, 6.4F, Col.alpha(ThemeRenderer.getTextMuted(), var8));
         float var12 = Gfx.textWidth(this.cachedTitle, Ui.FB, 6.4F);
         String var13 = "ZYMU KEY";
         float var14 = Gfx.textWidth(var13, Ui.FB, 5.4F) + 10.0F;
         float var15 = var10 + var12 + 6.0F;
         if (var15 + var14 <= var2 + this.x + this.w) {
            float var16 = var11 - 2.0F;
            float var17 = 10.5F;
            int var18 = var9 ? -34280 : -7035976;
            Gfx.round(var1, var15, var16, var14, var17, ThemeRenderer.radius(4.5F, 2.0F), Col.alpha(var18, var8 * (var9 ? 0.22F : 0.14F)));
            Gfx.roundOutline(var1, var15, var16, var14, var17, ThemeRenderer.radius(4.5F, 2.0F), 0.6F, Col.alpha(var18, var8 * (var9 ? 0.68F : 0.35F)));
            Gfx.textCentered(var1, var13, Ui.FB, var15 + var14 * 0.5F, var16 + 2.4F, 5.4F, Col.alpha(var9 ? -19372 : ThemeRenderer.getTextMuted(), var8));
         }

      }
   }

   public static final class DanteWingsRow extends Ui.Row {
      private float knob = -1.0F;

      public DanteWingsRow() {
         super("lyricszymu.cosmetic.dante_wings", (String)null);
      }

      protected float measure(float var1) {
         return 54.0F;
      }

      protected boolean interactive() {
         return ZymuExclusiveCosmeticSection.isLicenseUnlocked();
      }

      public void render(class_332 var1, float var2, float var3, double var4, double var6, float var8) {
         boolean var9 = ZymuExclusiveCosmeticSection.isLicenseUnlocked();
         LZConfig var10 = ConfigManager.get();
         boolean var11 = var9 && var10 != null && var10.wingsEnabled;
         if (var9) {
            this.drawHover(var1, var2, var3, var4, var6, var8);
         } else {
            this.hover = 0.0F;
            this.wasHovered = false;
            this.pressT = 0.0F;
         }

         float var12 = 40.0F;
         float var13 = var2 + this.x + 2.0F;
         float var14 = var3 + this.y + (this.h - var12) * 0.5F;
         ZymuExclusiveCosmeticSection.drawWingPreviewThumbnail(var1, var13, var14, var12, var9, var11, var8);
         float var15 = var9 ? 58.0F : 68.0F;
         float var16 = var13 + var12 + 10.0F;
         float var17 = Math.max(40.0F, this.w - var12 - 16.0F - var15);
         float var18 = var9 ? var8 : var8 * 0.68F;
         String var19 = Gfx.ellipsize(Ui.tr("lyricszymu.cosmetic.dante_wings"), Ui.FB, 8.4F, var17);
         Gfx.text(var1, var19, Ui.FB, var16, var3 + this.y + 9.0F, 8.4F, Col.alpha(ThemeRenderer.getTextPrimary(), var18));
         String var20 = var9 ? "lyricszymu.cosmetic.dante_wings.unlocked_desc" : "lyricszymu.cosmetic.dante_wings.locked_desc";
         List var21 = Ui.wrap(Ui.tr(var20), Ui.F, 6.7F, var17);
         int var22 = Math.min(2, var21.size());

         for(int var23 = 0; var23 < var22; ++var23) {
            String var24 = (String)var21.get(var23);
            if (var23 == var22 - 1 && var21.size() > var22) {
               var24 = Gfx.ellipsize(var24 + "...", Ui.F, 6.7F, var17);
            }

            Gfx.text(var1, var24, Ui.F, var16, var3 + this.y + 21.0F + (float)var23 * 9.5F, 6.7F, Col.alpha(ThemeRenderer.getTextMuted(), var18));
         }

         if (var9) {
            this.drawToggleControl(var1, var2, var3, var11, var8);
         } else {
            this.drawLockedControl(var1, var2, var3, var8);
         }

      }

      private void drawToggleControl(class_332 var1, float var2, float var3, boolean var4, float var5) {
         if (this.knob < 0.0F) {
            this.knob = var4 ? 1.0F : 0.0F;
         }

         this.knob = Anim.approach(this.knob, var4 ? 1.0F : 0.0F, 16.0F);
         float var6 = 24.0F;
         float var7 = 13.0F;
         float var8 = var2 + this.x + this.w - var6 - 2.0F;
         float var9 = var3 + this.y + (this.h - var7) * 0.5F;
         String var10 = var4 ? Ui.tr("lyricszymu.toggle.on").toUpperCase(Locale.ROOT) : Ui.tr("lyricszymu.toggle.off").toUpperCase(Locale.ROOT);
         float var11 = Gfx.textWidth(var10, Ui.FB, 6.0F);
         Gfx.text(var1, var10, Ui.FB, var8 - var11 - 6.0F, var9 + 3.4F, 6.0F, Col.alpha(var4 ? ThemeRenderer.getAccent() : ThemeRenderer.getTextMuted(), var5));
         boolean var12 = ThemeRenderer.isTerminal();
         float var13 = var12 ? 2.5F : var7 * 0.5F;
         int var14 = Col.lerp(var12 ? -16116717 : (ThemeRenderer.isGlassTheme() ? ThemeRenderer.getTrackBg() : -12961216), ThemeRenderer.getAccent(), this.knob);
         if (this.knob > 0.5F) {
            Gfx.glow(var1, var8, var9, var6, var7, var13, 3.0F, Col.alpha(ThemeRenderer.getAccent(), var5 * 0.35F * this.knob));
         }

         Gfx.round(var1, var8, var9, var6, var7, var13, Col.alpha(var14, var5));
         if (var12) {
            Gfx.roundOutline(var1, var8, var9, var6, var7, var13, 0.6F, Col.alpha(this.knob > 0.5F ? ThemeRenderer.getAccent() : ThemeRenderer.getBorder(), var5));
         }

         float var15 = 1.0F + this.pressT * 0.25F;
         float var16 = var7 - 3.4F;
         float var17 = var16 * var15;
         float var18 = var8 + 1.7F + (var6 - 3.4F - var17) * Anim.easeInOut(this.knob);
         float var19 = var12 ? 1.8F : var16 * 0.5F;
         Gfx.shadow(var1, var18, var9 + 1.7F, var17, var16, var19, 1.5F, Col.alpha(-16777216, var5 * 0.4F));
         Gfx.round(var1, var18, var9 + 1.7F, var17, var16, var19, Col.alpha(var12 && this.knob > 0.5F ? -16575462 : -1, var5));
      }

      private void drawLockedControl(class_332 var1, float var2, float var3, float var4) {
         String var5 = Ui.tr("lyricszymu.cosmetic.locked_badge").toUpperCase(Locale.ROOT);
         float var6 = Gfx.textWidth(var5, Ui.FB, 5.8F);
         float var7 = var6 + 18.0F;
         float var8 = 14.0F;
         float var9 = var2 + this.x + this.w - var7 - 2.0F;
         float var10 = var3 + this.y + (this.h - var8) * 0.5F;
         float var11 = ThemeRenderer.radius(6.0F, 2.5F);
         Gfx.round(var1, var9, var10, var7, var8, var11, Col.alpha(ThemeRenderer.getSurfaceBg(), var4 * 0.85F));
         Gfx.roundOutline(var1, var9, var10, var7, var8, var11, 0.65F, Col.alpha(ThemeRenderer.getBorder(), var4 * 0.7F));
         ZymuExclusiveCosmeticSection.drawLockIcon(var1, var9 + 7.5F, var10 + var8 * 0.5F, 6.2F, Col.alpha(ThemeRenderer.getTextMuted(), var4 * 0.9F));
         Gfx.text(var1, var5, Ui.FB, var9 + 13.5F, var10 + 4.0F, 5.8F, Col.alpha(ThemeRenderer.getTextMuted(), var4 * 0.9F));
      }

      public boolean click(double var1, double var3, float var5, float var6) {
         if (!ZymuExclusiveCosmeticSection.isLicenseUnlocked()) {
            return false;
         } else if (!this.hit(var1, var3, var5, var6)) {
            return false;
         } else {
            LZConfig var7 = ConfigManager.get();
            if (var7 == null) {
               return false;
            } else {
               boolean var8 = !var7.wingsEnabled;
               var7.wingsEnabled = var8;
               Ui.save();
               UiSounds.play(var8 ? UiSounds.TOGGLE_ON : UiSounds.TOGGLE_OFF, 1.0F);
               this.ripple(var1, var3);
               return true;
            }
         }
      }
   }
}
