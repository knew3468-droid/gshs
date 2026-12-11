package Dev.lyricszymu.render;

import Dev.lyricszymu.config.ConfigManager;
import Dev.lyricszymu.config.LZConfig;
import Dev.lyricszymu.gui.theme.ThemeRenderer;
import Dev.lyricszymu.streambridge.StreamBridgeManager;
import Dev.lyricszymu.streambridge.pipeline.IncomingChatMessage;
import Dev.lyricszymu.streambridge.pipeline.PlatformRoleKind;
import Dev.lyricszymu.streambridge.pipeline.StreamPlatform;
import Dev.lyricszymu.util.Anim;
import Dev.lyricszymu.util.Col;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5250;
import net.minecraft.class_239.class_240;
import net.minecraft.class_327.class_6415;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public final class FloatingChat3dRenderer {
   private static final int MAX_BUBBLES = 12;
   private static final long BUBBLE_TTL_MS = 6000L;
   private static final long FADE_IN_MS = 300L;
   private static final long FADE_OUT_MS = 1250L;
   private static final int FULL_LIGHT = 15728880;
   private static final ChatBubble[] BUBBLES = new ChatBubble[12];
   private static final Quaternionf BILLBOARD_Q = new Quaternionf();
   private static final Matrix4f BUBBLE_MAT = new Matrix4f();
   private static final Matrix4f LINE_MAT = new Matrix4f();
   private static int spawnSeq = 0;

   private FloatingChat3dRenderer() {
   }

   public static void onIncomingChat(IncomingChatMessage var0, long var1) {
      if (var0 != null) {
         LZConfig var3 = ConfigManager.get();
         if (var3 != null && var3.enabled && var3.streamBridgeEnabled && var3.streamFloatingChat3dEnabled) {
            if (StreamBridgeManager.get().isActivated()) {
               class_310 var4 = class_310.method_1551();
               if (var4 != null && var4.field_1687 != null && var4.field_1724 != null) {
                  int var5 = -1;
                  long var6 = Long.MAX_VALUE;

                  for(int var8 = 0; var8 < 12; ++var8) {
                     if (!BUBBLES[var8].active) {
                        var5 = var8;
                        break;
                     }

                     if (BUBBLES[var8].createdAtMs < var6) {
                        var6 = BUBBLES[var8].createdAtMs;
                        var5 = var8;
                     }
                  }

                  if (var5 < 0) {
                     var5 = 0;
                  }

                  class_243 var46 = var4.field_1724.method_30950(1.0F);
                  double var9 = var46 != null ? var46.field_1352 : Proj.cx;
                  double var11 = var46 != null ? var46.field_1351 : Proj.cy;
                  double var13 = var11 - 1.62;
                  double var15 = var46 != null ? var46.field_1350 : Proj.cz;
                  int var17 = ++spawnSeq;
                  long var18 = var1 * 31L + (long)var17 * 7919L;
                  float var20 = Anim.hash01(var18 + 11L);
                  float var21 = Anim.hash01(var18 + 29L);
                  float var22 = Anim.hash01(var18 + 53L);
                  float var23 = Anim.hash01(var18 + 71L);
                  double var24 = 2.2 + (double)var21 * 2.3;
                  double var26 = var13 + (double)0.5F + (double)var22 * 1.9;
                  double var28;
                  if (var23 < 0.5F) {
                     var28 = (double)34.0F + (double)var20 * (double)116.0F;
                  } else {
                     var28 = -((double)34.0F + (double)var20 * (double)116.0F);
                  }

                  double var30 = Math.toRadians((double)Proj.yaw + var28);
                  double var32 = -Math.sin(var30);
                  double var34 = Math.cos(var30);
                  double var36 = rayClearance(var4, var9, var26, var15, var32, var34, var24 + 0.45);
                  if (var36 < var24 + 0.2) {
                     var24 = Math.max(1.65, var36 - 0.4);
                  }

                  double var38 = var9 + var32 * var24;
                  double var40 = var15 + var34 * var24;
                  String var42 = var0.displayName != null && !var0.displayName.isEmpty() ? var0.displayName : var0.username;
                  String var43 = var42 != null && !var42.isEmpty() ? var42.trim() : "Viewer";
                  String var44 = var0.filteredMessage != null && !var0.filteredMessage.isEmpty() ? var0.filteredMessage : var0.rawMessage;
                  String var45 = var44 == null ? "" : var44.replace('\n', ' ').replace('\r', ' ').trim();
                  if (!var45.isEmpty()) {
                     BUBBLES[var5].fill(var0.platform, var0.role, var43, var45, var0.amountLabel, var38, var26, var40, var1, var17);
                  }
               }
            }
         }
      }
   }

   public static void renderWorld3D(class_4587 var0, class_4597 var1) {
      LZConfig var2 = ConfigManager.get();
      if (var2 != null && var2.enabled && var2.streamBridgeEnabled && var2.streamFloatingChat3dEnabled && !Hud.hideForScreenshot) {
         if (StreamBridgeManager.get().isActivated()) {
            StreamHudRenderer.tickPipeline();
            class_310 var3 = class_310.method_1551();
            if (var3 != null && var3.field_1687 != null && var3.field_1724 != null && var3.field_1772 != null && var3.field_1773 != null) {
               long var4 = System.currentTimeMillis();
               boolean var6 = false;

               for(int var7 = 0; var7 < 12; ++var7) {
                  ChatBubble var8 = BUBBLES[var7];
                  if (var8.active) {
                     if (var4 - var8.createdAtMs >= 6000L) {
                        var8.active = false;
                     } else {
                        var6 = true;
                     }
                  }
               }

               if (var6) {
                  if (var1 == null) {
                     var1 = var3.method_22940().method_23000();
                  }

                  class_4184 var58 = var3.field_1773.method_19418();
                  class_243 var59 = var58.method_71156();
                  class_327 var9 = var3.field_1772;
                  Matrix4f var10 = var0.method_23760().method_23761();
                  float var11 = Math.max(0.5F, Math.min(2.0F, var2.streamFloatingChat3dScale));
                  float var12 = Math.max(0.25F, Math.min(1.0F, var2.streamHudOpacity));
                  int var13 = ThemeRenderer.getPanelBg() & 16777215;
                  int var14 = ThemeRenderer.getAccent() & 16777215;
                  int var15 = ThemeRenderer.getTextPrimary() & 16777215;
                  int var16 = ThemeRenderer.getAccentSecondary() & 16777215;

                  for(int var17 = 0; var17 < 12; ++var17) {
                     ChatBubble var18 = BUBBLES[var17];
                     if (var18.active) {
                        long var19 = Math.max(0L, var4 - var18.createdAtMs);
                        if (var19 >= 6000L) {
                           var18.active = false;
                        } else {
                           float var21 = 1.0F;
                           float var22 = 1.0F;
                           if (var19 < 300L) {
                              float var23 = (float)var19 / 300.0F;
                              var21 = Anim.easeOutCubic(var23);
                              var22 = 0.78F + 0.22F * Anim.easeOutBack(var23);
                           } else if (var19 > 4750L) {
                              float var62 = 1.0F - (float)(var19 - 4750L) / 1250.0F;
                              var21 = Math.max(0.0F, Anim.easeOutCubic(var62));
                           }

                           var21 *= var12;
                           int var63 = Math.max(0, Math.min(255, (int)(var21 * 255.0F)));
                           int var24 = Math.max(0, Math.min(210, (int)(var21 * 175.0F)));
                           if (var63 >= 22) {
                              float var25 = (float)var19 * 0.001F;
                              double var26 = (double)var25 * 0.24;
                              double var28 = Math.sin((double)var25 * 1.4 + (double)var18.seedOffset) * 0.035;
                              double var30 = var18.baseX + var28;
                              double var32 = var18.baseY + var26;
                              double var34 = var18.baseZ;
                              double var36 = var59.field_1352 - var30;
                              double var38 = var59.field_1351 - var32;
                              double var40 = var59.field_1350 - var34;
                              double var42 = Math.sqrt(var36 * var36 + var40 * var40);
                              float var44 = var42 < 1.0E-4 ? (float)Math.toRadians((double)(Proj.yaw + 180.0F)) : (float)Math.atan2(var36, var40);
                              float var45 = var42 < 1.0E-4 ? 0.0F : Math.max(-0.72F, Math.min(0.72F, (float)Math.atan2(-var38, var42)));
                              BILLBOARD_Q.rotationYXZ(var44, var45, 0.0F);
                              BUBBLE_MAT.set(var10);
                              BUBBLE_MAT.translate((float)(var30 - var59.field_1352), (float)(var32 - var59.field_1351), (float)(var34 - var59.field_1350));
                              BUBBLE_MAT.rotate(BILLBOARD_Q);
                              float var46 = 0.015F * var11 * var22;
                              LINE_MAT.set(BUBBLE_MAT);
                              LINE_MAT.scale(var46, -var46, var46);
                              int var47 = var24 << 24 | var13;
                              float var48 = var18.platComp != null ? (float)var9.method_1727(var18.platStr) : 0.0F;
                              float var49 = var18.userComp != null ? (float)var9.method_1727(var18.userStr) : 0.0F;
                              float var50 = var18.line1Comp != null ? (float)var9.method_1727(var18.line1Str) : 0.0F;
                              float var51 = var18.line2Comp != null ? (float)var9.method_1727(var18.line2Str) : 0.0F;
                              float var52 = var48 + var49;
                              float var53 = -var52 * 0.5F;
                              int var54 = var63 << 24 | var18.platformColor & 16777215;
                              int var55 = var18.isPaid ? -680437 : (var18.role == PlatformRoleKind.VIEWER ? var16 : var18.roleColor & 16777215);
                              int var56 = var63 << 24 | var55;
                              if (var18.platComp != null) {
                                 var9.method_27522(var18.platComp, var53, -10.0F, var54, false, LINE_MAT, (class_4597)var1, class_6415.field_33993, var47, 15728880);
                              }

                              if (var18.userComp != null) {
                                 var9.method_27522(var18.userComp, var53 + var48, -10.0F, var56, false, LINE_MAT, (class_4597)var1, class_6415.field_33993, var47, 15728880);
                              }

                              int var57 = var63 << 24 | (var18.isPaid ? Col.lerp(var15, var14, 0.25F) & 16777215 : var15);
                              if (var18.line1Comp != null) {
                                 var9.method_27522(var18.line1Comp, -var50 * 0.5F, 1.0F, var57, false, LINE_MAT, (class_4597)var1, class_6415.field_33993, var47, 15728880);
                              }

                              if (var18.line2Comp != null) {
                                 var9.method_27522(var18.line2Comp, -var51 * 0.5F, 11.5F, var57, false, LINE_MAT, (class_4597)var1, class_6415.field_33993, var47, 15728880);
                              }
                           }
                        }
                     }
                  }

                  if (var1 instanceof class_4597.class_4598) {
                     class_4597.class_4598 var60 = (class_4597.class_4598)var1;
                     var60.method_22993();
                  }

               }
            }
         }
      }
   }

   public static void clear() {
      for(int var0 = 0; var0 < 12; ++var0) {
         BUBBLES[var0].active = false;
      }

   }

   private static double rayClearance(class_310 var0, double var1, double var3, double var5, double var7, double var9, double var11) {
      try {
         class_243 var13 = new class_243(var1, var3, var5);
         class_243 var14 = new class_243(var1 + var7 * var11, var3, var5 + var9 * var11);
         class_3965 var15 = var0.field_1687.method_17742(new class_3959(var13, var14, class_3960.field_23142, class_242.field_1348, var0.field_1724));
         if (var15 != null && var15.method_17783() == class_240.field_1332) {
            return var15.method_17784().method_1022(var13);
         }
      } catch (Throwable var16) {
      }

      return var11;
   }

   static {
      for(int var0 = 0; var0 < 12; ++var0) {
         BUBBLES[var0] = new ChatBubble();
      }

   }

   private static final class ChatBubble {
      boolean active;
      double baseX;
      double baseY;
      double baseZ;
      long createdAtMs;
      float seedOffset;
      int platformColor = -13058568;
      PlatformRoleKind role;
      int roleColor;
      boolean isPaid;
      String platStr;
      String userStr;
      String line1Str;
      String line2Str;
      class_5250 platComp;
      class_5250 userComp;
      class_5250 line1Comp;
      class_5250 line2Comp;

      private ChatBubble() {
         this.role = PlatformRoleKind.VIEWER;
         this.roleColor = -1906448;
         this.platStr = "";
         this.userStr = "";
         this.line1Str = "";
         this.line2Str = "";
      }

      void fill(StreamPlatform var1, PlatformRoleKind var2, String var3, String var4, String var5, double var6, double var8, double var10, long var12, int var14) {
         this.active = true;
         StreamPlatform var15 = var1 != null ? var1 : StreamPlatform.YOUTUBE;
         this.role = var2 != null ? var2 : PlatformRoleKind.VIEWER;
         this.platformColor = var15.accentColor;
         this.roleColor = this.role.colorArgb;
         this.isPaid = this.role == PlatformRoleKind.DONOR || var5 != null && !var5.isEmpty();
         this.baseX = var6;
         this.baseY = var8;
         this.baseZ = var10;
         this.createdAtMs = var12;
         this.seedOffset = (float)(var14 % 360) * 0.65F;
         String var16 = var3.startsWith("@") ? var3 : "@" + var3;
         if (var16.length() > 20) {
            var16 = var16.substring(0, 19) + "…";
         }

         this.platStr = "[" + var15.shortTag + "] ";
         this.userStr = var5 != null && !var5.isEmpty() ? var16 + " (" + var5 + ")" : var16;
         this.platComp = class_2561.method_43470(this.platStr);
         this.userComp = class_2561.method_43470(this.userStr);
         String var17 = var4.length() > 64 ? var4.substring(0, 63) + "…" : var4;
         if (var17.length() <= 30) {
            this.line1Str = var17;
            this.line2Str = "";
            this.line1Comp = class_2561.method_43470(this.line1Str);
            this.line2Comp = null;
         } else {
            int var18 = var17.lastIndexOf(32, 30);
            if (var18 < 10) {
               var18 = 30;
            }

            this.line1Str = var17.substring(0, var18).trim();
            String var19 = var17.substring(var18).trim();
            if (var19.length() > 32) {
               var19 = var19.substring(0, 31) + "…";
            }

            this.line2Str = var19;
            this.line1Comp = class_2561.method_43470(this.line1Str);
            this.line2Comp = var19.isEmpty() ? null : class_2561.method_43470(var19);
         }

      }
   }
}
