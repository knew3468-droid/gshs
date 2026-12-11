package Dev.lyricszymu.render;

import Dev.lyricszymu.config.LZConfig;
import Dev.lyricszymu.gui.Ui;
import Dev.lyricszymu.gui.theme.DimensionUiFrames;
import Dev.lyricszymu.gui.theme.ThemeRenderer;
import Dev.lyricszymu.gui.theme.UiTheme;
import Dev.lyricszymu.streambridge.StreamSoundLibrary;
import Dev.lyricszymu.streambridge.pipeline.StreamFollowEvent;
import Dev.lyricszymu.streambridge.pipeline.StreamPlatform;
import Dev.lyricszymu.util.Anim;
import Dev.lyricszymu.util.Col;
import java.util.ArrayDeque;
import net.minecraft.class_332;

public final class FollowerToastHud {
   private static final int MAX_PENDING = 48;
   private static final long DISPLAY_TTL_MS = 3500L;
   private static final long DROP_IN_MS = 340L;
   private static final long FADE_OUT_MS = 550L;
   private static final ArrayDeque<StreamFollowEvent> QUEUE = new ArrayDeque(48);
   private static StreamFollowEvent activeEvent;
   private static long activeStartedMs;
   private static String cachedText = "";
   private static String cachedMeasureFont = "";
   private static float cachedMeasureFs = -1.0F;
   private static float cachedTextW = 0.0F;

   private FollowerToastHud() {
   }

   public static void enqueue(StreamFollowEvent var0) {
      if (var0 != null) {
         if (QUEUE.size() >= 48) {
            QUEUE.pollFirst();
         }

         QUEUE.addLast(var0);
      }
   }

   public static boolean hasActiveOrQueued() {
      if (activeEvent != null && System.currentTimeMillis() - activeStartedMs < 3500L) {
         return true;
      } else {
         return !QUEUE.isEmpty();
      }
   }

   public static void render(class_332 var0, LZConfig var1, UiTheme var2, String var3, int var4, int var5, long var6, float var8, boolean var9) {
      if (var1 != null && (var1.streamFollowerToastEnabled || var9)) {
         if (activeEvent != null && var6 - activeStartedMs >= 3500L) {
            activeEvent = null;
         }

         if (activeEvent == null && !QUEUE.isEmpty()) {
            activeEvent = (StreamFollowEvent)QUEUE.pollFirst();
            activeStartedMs = var6;
            if (activeEvent != null) {
               String var10 = activeEvent.preferredName();
               String var11 = var10.startsWith("@") ? var10.substring(1) : var10;
               cachedText = "[+] " + var11 + " mulai mengikuti!";
               cachedMeasureFs = -1.0F;
               if (ThemeRenderer.isFoxGlass()) {
                  TopBar.triggerFoxEventGlow();
               }

               StreamSoundLibrary.playChatNotifSound();
            }
         }

         boolean var36 = activeEvent == null && var9;
         if (activeEvent == null && !var36) {
            StreamHudRenderer.clearBox(3);
         } else {
            float var37 = Math.max(0.5F, Math.min(2.0F, var1.streamFollowerScale));
            float var12 = 7.0F * var37;
            String var13 = var36 ? "[+] @alya_mc mulai mengikuti!" : cachedText;
            String var14 = var36 ? "TT" : (activeEvent.platform != null ? activeEvent.platform.shortTag : "TT");
            int var15 = var36 ? StreamPlatform.TIKTOK.accentColor : (activeEvent.platform != null ? activeEvent.platform.accentColor : ThemeRenderer.getAccent());
            if (!var13.equals(cachedMeasureFont + "|" + cachedText) || Math.abs(var12 - cachedMeasureFs) > 1.0E-4F) {
               cachedMeasureFont = var3 + "|" + var13;
               cachedMeasureFs = var12;
               cachedTextW = Gfx.textWidth(var13, Ui.FB, var12);
            }

            float var16 = Gfx.textWidth(var14, Ui.FB, 5.4F * var37) + 7.0F * var37;
            float var17 = Math.min((float)var4 * 0.68F, 240.0F * var37);
            float var18 = Math.max(122.0F * var37, Math.min(var17, var16 + cachedTextW + 20.0F * var37));
            float var19 = 19.5F * var37;
            float var20 = StreamHudRenderer.place(var1.streamFollowerX, ((float)var4 - var18) * 0.5F, var18, (float)var4);
            float var21 = StreamHudRenderer.place(var1.streamFollowerY, 44.0F, var19, (float)var5);
            StreamHudRenderer.BOX[3][0] = var20;
            StreamHudRenderer.BOX[3][1] = var21;
            StreamHudRenderer.BOX[3][2] = var18;
            StreamHudRenderer.BOX[3][3] = var19;
            float var22 = 1.0F;
            float var23 = 0.0F;
            float var24 = 0.35F;
            if (!var36) {
               long var25 = Math.max(0L, var6 - activeStartedMs);
               if (var25 < 340L) {
                  float var27 = (float)var25 / 340.0F;
                  float var28 = Anim.easeOutBack(var27);
                  var22 = Anim.easeOutCubic(var27);
                  var23 = (1.0F - var28) * -14.0F * var37;
                  var24 = 0.85F;
               } else if (var25 < 1100L) {
                  float var39 = (float)(var25 - 340L) / 760.0F;
                  var24 = 0.85F - 0.5F * var39;
               } else if (var25 > 2950L) {
                  float var40 = Math.max(0.0F, 1.0F - (float)(var25 - 2950L) / 550.0F);
                  var22 = Anim.easeOutCubic(var40);
                  var23 = (1.0F - var22) * -5.0F * var37;
                  var24 = 0.25F * var22;
               }
            }

            float var38 = var8 * var22;
            if (!(var38 < 0.02F)) {
               int var26 = DimensionUiFrames.isThemed(var1.streamFrame()) ? DimensionUiFrames.accentColor(var1.streamFrame()) : Col.lerp(ThemeRenderer.getAccent(), var15, 0.45F);
               float var41 = var21 + var23;
               float var42 = ThemeRenderer.radius(var19 * 0.5F, 3.0F);
               if (!Gfx.isUltraPerf()) {
                  Gfx.glow(var0, var20, var41, var18, var19, var42, 4.5F * var37, Col.alpha(var26, var38 * var24 * 0.55F));
               }

               StreamHudRenderer.drawThemedBox(var0, var1, var2, var20, var41, var18, var19, var42, var38, var26);
               float var29 = var19 - 6.0F * var37;
               Gfx.round(var0, var20 + 2.5F * var37, var41 + 3.0F * var37, 2.0F * var37, var29, ThemeRenderer.radius(1.0F * var37, 0.5F), Col.alpha(var26, var38));
               float var30 = 10.0F * var37;
               float var31 = var20 + 7.5F * var37;
               float var32 = var41 + (var19 - var30) * 0.5F;
               Gfx.round(var0, var31, var32, var16, var30, ThemeRenderer.radius(var30 * 0.5F, 1.5F), Col.alpha(var15, var38 * 0.26F));
               Gfx.roundOutline(var0, var31, var32, var16, var30, ThemeRenderer.radius(var30 * 0.5F, 1.5F), 0.55F, Col.alpha(var15, var38 * 0.8F));
               Gfx.textCentered(var0, var14, Ui.FB, var31 + var16 * 0.5F, var32 + (var30 - 5.4F * var37) * 0.5F - 0.1F, 5.4F * var37, Col.alpha(var15, var38));
               float var33 = var31 + var16 + 5.0F * var37;
               float var34 = Math.max(24.0F, var20 + var18 - 7.0F * var37 - var33);
               String var35 = Gfx.ellipsize(var13, Ui.FB, var12, var34);
               Gfx.text(var0, var35, Ui.FB, var33, var41 + (var19 - var12) * 0.5F - 0.2F, var12, Col.alpha(ThemeRenderer.getTextPrimary(), var38));
            }
         }
      } else {
         StreamHudRenderer.clearBox(3);
      }
   }

   public static void clear() {
      QUEUE.clear();
      activeEvent = null;
      activeStartedMs = 0L;
      StreamHudRenderer.clearBox(3);
   }
}
