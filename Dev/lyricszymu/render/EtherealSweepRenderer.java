package Dev.lyricszymu.render;

import Dev.lyricszymu.config.ConfigManager;
import Dev.lyricszymu.gui.theme.ThemeRenderer;
import Dev.lyricszymu.gui.theme.UiTheme;
import Dev.lyricszymu.lyrics.EtherealLyricSync;
import Dev.lyricszymu.lyrics.Lyrics;
import Dev.lyricszymu.util.Anim;
import Dev.lyricszymu.util.Col;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4597;
import net.minecraft.class_5250;
import net.minecraft.class_327.class_6415;
import org.joml.Matrix4f;

public final class EtherealSweepRenderer {
   private static final int LIGHT = 15728880;
   private static final float[] EMPTY_PROGRESS = new float[0];
   private static final class_5250 DOT_GLYPH = Fonts.text("•", "minecraft");
   private static final Map<String, List<String>> TOKEN_CACHE = Collections.synchronizedMap(new LinkedHashMap<String, List<String>>(64, 0.75F, true) {
      protected boolean removeEldestEntry(Map.Entry<String, List<String>> var1) {
         return this.size() > 128;
      }
   });
   private static final Map<String, List<AlignedRow>> WRAP_CACHE = Collections.synchronizedMap(new LinkedHashMap<String, List<AlignedRow>>(64, 0.75F, true) {
      protected boolean removeEldestEntry(Map.Entry<String, List<AlignedRow>> var1) {
         return this.size() > 128;
      }
   });

   private EtherealSweepRenderer() {
   }

   public static SweepPalette resolvePalette() {
      return resolvePalette(false);
   }

   public static SweepPalette resolveWorldPalette(Themes.Theme var0) {
      UiTheme var1 = ThemeRenderer.getTheme();
      if (var1 == UiTheme.FOX_GLASS) {
         return new SweepPalette(-30147, -137590, Col.alpha(-460036, 0.44F), 16739098, -38118, Col.alpha(-3418655, 0.36F));
      } else if (var1 == UiTheme.RE_GLASS) {
         int var4 = ThemeRenderer.getAccent();
         int var5 = ThemeRenderer.getAccentSecondary();
         return new SweepPalette(Col.lerp(var4, -1, 0.24F), Col.lerp(var5, -1, 0.35F), Col.alpha(-1906448, 0.44F), var4 & 16777215, var4, Col.alpha(-3418655, 0.36F));
      } else if (var1 == UiTheme.OBSIDIAN_GOLD) {
         return new SweepPalette(-278748, -68665, Col.alpha(-2699326, 0.42F), 16096779, -680437, Col.alpha(-5726319, 0.36F));
      } else if (var1 == UiTheme.TERMINAL) {
         return new SweepPalette(-14483576, -14494738, Col.alpha(-15293622, 0.46F), 2293640, -14483576, Col.alpha(-15309516, 0.42F));
      } else {
         int var2 = var0 != null ? var0.main() : -13058568;
         int var3 = var0 != null ? var0.a() : var2;
         return new SweepPalette(Col.lerp(var2, -1, 0.35F), -1, Col.alpha(-3089688, 0.44F), var3 & 16777215, var2, Col.alpha(-3089688, 0.36F));
      }
   }

   public static SweepPalette resolvePalette(boolean var0) {
      UiTheme var1 = ThemeRenderer.getTheme();
      boolean var2 = !var0 && ThemeRenderer.isGlassTheme() && ThemeRenderer.isReGlassLight();
      if (var1 == UiTheme.FOX_GLASS) {
         int var10 = var2 ? -1419252 : -30147;
         int var12 = var2 ? -429290 : -278748;
         int var13 = var2 ? Col.alpha(-12102295, 0.48F) : Col.alpha(-1906448, 0.38F);
         int var14 = var2 ? Col.alpha(-10193781, 0.38F) : Col.alpha(-7035976, 0.34F);
         return new SweepPalette(var10, var12, var13, 16739098, -38118, var14);
      } else if (var1 == UiTheme.RE_GLASS) {
         int var9 = ThemeRenderer.getAccent();
         int var11 = ThemeRenderer.getAccentSecondary();
         int var5 = var2 ? Col.darken(var9, 0.08F) : Col.lerp(var9, -1, 0.25F);
         int var6 = var2 ? var9 : Col.lerp(var11, -1, 0.38F);
         int var7 = var2 ? Col.alpha(-12102295, 0.46F) : Col.alpha(-1906448, 0.38F);
         int var8 = var2 ? Col.alpha(-10193781, 0.36F) : Col.alpha(-7035976, 0.34F);
         return new SweepPalette(var5, var6, var7, var9 & 16777215, var9, var8);
      } else if (var1 == UiTheme.OBSIDIAN_GOLD) {
         return new SweepPalette(-278748, -68665, Col.alpha(-3884891, 0.4F), 16096779, -680437, Col.alpha(-7043213, 0.36F));
      } else if (var1 == UiTheme.TERMINAL) {
         return new SweepPalette(-14483576, -14494738, Col.alpha(-15293622, 0.45F), 2293640, -14483576, Col.alpha(-15309516, 0.4F));
      } else {
         Themes.Theme var3 = Themes.current();
         int var4 = ThemeRenderer.getAccent();
         return new SweepPalette(Col.lerp(var4, -1, 0.28F), -1, Col.alpha(-3089688, 0.42F), (var3 != null ? var3.a() : var4) & 16777215, var4, Col.alpha(-7035976, 0.36F));
      }
   }

   public static List<String> cachedTokens(String var0, EtherealLyricSync.WordTimeline var1, int var2) {
      if (var0 != null && !var0.isEmpty()) {
         int var3 = var1 != null ? System.identityHashCode(var1) : 0;
         String var4 = var3 + "\u0000" + var2 + "\u0000" + var0;
         List var5 = (List)TOKEN_CACHE.get(var4);
         if (var5 != null) {
            return var5;
         } else {
            List var6 = Collections.unmodifiableList(EtherealLyricSync.splitSyncTokens(var0, var1, var2));
            TOKEN_CACHE.put(var4, var6);
            return var6;
         }
      } else {
         return List.of();
      }
   }

   public static List<AlignedRow> wrapAlignedRows(String var0, String var1, float var2, float var3) {
      if (var0 != null && !var0.isEmpty()) {
         boolean var4 = ConfigManager.get() != null && ConfigManager.get().allCaps;
         String var5 = var0 + "\u0000" + var1 + "\u0000" + Math.round(var2 * 10.0F) + "\u0000" + Math.round(var3 * 2.0F) + "\u0000" + var4;
         List var6 = (List)WRAP_CACHE.get(var5);
         if (var6 != null) {
            return var6;
         } else {
            ArrayList var7 = new ArrayList(2);
            int var8 = var0.length();

            int var9;
            for(var9 = 0; var9 < var8 && Character.isWhitespace(var0.charAt(var9)); ++var9) {
            }

            while(var9 < var8) {
               if (Gfx.textWidth(Lyrics.show(var0.substring(var9)), var1, var2) <= var3) {
                  String var14 = var0.substring(var9).stripTrailing();
                  if (!var14.isEmpty()) {
                     var7.add(new AlignedRow(var14, var9));
                  }
                  break;
               }

               int var10 = var9 + 1;

               int var11;
               for(var11 = -1; var10 <= var8; ++var10) {
                  String var12 = var0.substring(var9, var10);
                  if (Gfx.textWidth(Lyrics.show(var12), var1, var2) > var3) {
                     break;
                  }

                  if (var10 < var8 && Character.isWhitespace(var0.charAt(var10))) {
                     var11 = var10;
                  }
               }

               int var16;
               if (var11 > var9) {
                  var16 = var11;
               } else {
                  var16 = Math.max(var9 + 1, var10 - 1);
               }

               String var13 = var0.substring(var9, var16).stripTrailing();
               if (!var13.isEmpty()) {
                  var7.add(new AlignedRow(var13, var9));
               }

               for(var9 = var16; var9 < var8 && Character.isWhitespace(var0.charAt(var9)); ++var9) {
               }
            }

            if (var7.isEmpty()) {
               var7.add(new AlignedRow(var0, 0));
            }

            List var15 = Collections.unmodifiableList(var7);
            WRAP_CACHE.put(var5, var15);
            return var15;
         }
      } else {
         return List.of();
      }
   }

   public static void drawSweptRowCentered2D(class_332 var0, String var1, EtherealLyricSync.WordTimeline var2, int var3, int var4, long var5, String var7, float var8, float var9, float var10, SweepPalette var11, float var12, boolean var13, boolean var14) {
      if (var1 != null && !var1.isEmpty() && !(var12 <= 0.01F)) {
         float var15 = Gfx.textWidth(Lyrics.show(var1), var7, var10);
         boolean var16 = var2 != null && Fonts.isRtl(var2.text);
         drawSweptRow2D(var0, var1, var2, var3, var4, var5, var7, var8 - var15 * 0.5F, var9, var10, var11, var12, var13, var14, var16);
      }
   }

   public static void drawSweptRow2D(class_332 var0, String var1, EtherealLyricSync.WordTimeline var2, int var3, int var4, long var5, String var7, float var8, float var9, float var10, SweepPalette var11, float var12, boolean var13, boolean var14, boolean var15) {
      if (var0 != null && var1 != null && !var1.isEmpty() && !(var12 <= 0.01F)) {
         List var16 = cachedTokens(var1, var2, var3);
         if (!var16.isEmpty()) {
            int var17 = Math.max(1, var4);
            float[] var18 = EtherealLyricSync.computeSequentialProgress(var16, var2, var3, var17, var5);
            if (var15) {
               float var27 = Gfx.textWidth(Lyrics.show(var1), var7, var10);
               float var28 = var8 + var27;

               for(int var29 = 0; var29 < var16.size(); ++var29) {
                  String var30 = (String)var16.get(var29);
                  String var31 = Lyrics.show(var30);
                  float var32 = Gfx.textWidth(var31, var7, var10);
                  var28 -= var32;
                  if (!var30.isBlank()) {
                     float var25 = var18[var29];
                     if (var25 <= 0.002F) {
                        Gfx.text(var0, var31, var7, var28, var9, var10, Col.alpha(var11.unsungArgb(), var12));
                     } else if (var25 >= 0.995F) {
                        if (var13 && !Gfx.isUltraPerf()) {
                           Gfx.text(var0, var31, var7, var28 + 0.5F, var9 + 0.5F, var10, Col.alpha(var11.glowRgb(), var12 * 0.28F));
                        }

                        Gfx.text(var0, var31, var7, var28, var9, var10, Col.alpha(var11.activeArgb(), var12));
                     } else {
                        int var26 = Col.lerp(var11.unsungArgb(), var11.activeArgb(), EtherealLyricSync.clamp01(var25));
                        Gfx.text(var0, var31, var7, var28, var9, var10, Col.alpha(var26, var12));
                     }
                  }
               }

            } else {
               float var19 = var8;

               for(int var20 = 0; var20 < var16.size(); ++var20) {
                  String var21 = (String)var16.get(var20);
                  String var22 = Lyrics.show(var21);
                  float var23 = Gfx.textWidth(var22, var7, var10);
                  if (!var21.isBlank() && !(var23 <= 0.01F)) {
                     float var24 = var18[var20];
                     if (var24 <= 0.002F) {
                        Gfx.text(var0, var22, var7, var19, var9, var10, Col.alpha(var11.unsungArgb(), var12));
                     } else if (var24 >= 0.995F) {
                        if (var13 && !Gfx.isUltraPerf()) {
                           Gfx.text(var0, var22, var7, var19 + 0.55F, var9 + 0.55F, var10, Col.alpha(var11.glowRgb(), var12 * 0.28F));
                        }

                        Gfx.text(var0, var22, var7, var19, var9, var10, Col.alpha(var11.activeArgb(), var12));
                     } else {
                        drawPartialToken2D(var0, var22, var7, var19, var9, var23, var10, var24, var11, var12, var13, var14);
                     }

                     var19 += var23;
                  } else {
                     var19 += var23;
                  }
               }

            }
         }
      }
   }

   private static void drawPartialToken2D(class_332 var0, String var1, String var2, float var3, float var4, float var5, float var6, float var7, SweepPalette var8, float var9, boolean var10, boolean var11) {
      float var12 = EtherealLyricSync.clamp01(var7);
      int var13 = Col.lerp(var8.activeArgb(), var8.sweepLeadArgb(), 0.45F);
      if (var11) {
         Gfx.text(var0, var1, var2, var3, var4, var6, Col.alpha(var8.unsungArgb(), var9));
         int var26 = (int)Math.floor((double)(var3 - 1.0F));
         int var27 = Math.round(var3 + var5 * var12);
         int var29 = (int)Math.floor((double)(var4 - 2.0F));
         int var30 = (int)Math.ceil((double)(var4 + var6 + 3.0F));
         if (var27 > var26 && var30 > var29) {
            var0.method_44379(var26, var29, var27, var30);

            try {
               if (var10 && !Gfx.isUltraPerf()) {
                  Gfx.text(var0, var1, var2, var3 + 0.55F, var4 + 0.55F, var6, Col.alpha(var8.glowRgb(), var9 * 0.34F));
               }

               Gfx.text(var0, var1, var2, var3, var4, var6, Col.alpha(var13, var9));
            } finally {
               var0.method_44380();
            }
         }

      } else {
         int var14 = var1.length();
         int var15 = var1.codePointCount(0, var14);
         if (var15 <= 1) {
            int var28 = Col.lerp(var8.unsungArgb(), var13, var12);
            Gfx.text(var0, var1, var2, var3, var4, var6, Col.alpha(var28, var9));
         } else {
            int var16 = 0;

            int var19;
            for(int var17 = 0; var17 < var14; var17 = var19) {
               int var18 = var1.codePointAt(var17);
               var19 = var17 + Character.charCount(var18);
               String var20 = var1.substring(var17, var19);
               float var21 = var17 == 0 ? 0.0F : Gfx.textWidth(var1.substring(0, var17), var2, var6);
               float var22 = EtherealLyricSync.clamp01(var12 * (float)var15 - (float)var16);
               int var23 = Col.lerp(var8.unsungArgb(), var13, var22);
               if (var10 && !Gfx.isUltraPerf() && var22 > 0.35F) {
                  Gfx.text(var0, var20, var2, var3 + var21 + 0.45F, var4 + 0.45F, var6, Col.alpha(var8.glowRgb(), var9 * 0.25F * var22));
               }

               Gfx.text(var0, var20, var2, var3 + var21, var4, var6, Col.alpha(var23, var9));
               ++var16;
            }

         }
      }
   }

   public static void drawWaitDots2D(class_332 var0, float var1, float var2, float var3, float var4, float var5, float var6, SweepPalette var7, boolean var8) {
      if (var0 != null && !(var6 <= 0.01F)) {
         float var9 = EtherealLyricSync.clamp01(var5);
         double var10 = Anim.seconds();
         float var12 = var1 - var4;

         for(int var13 = 0; var13 < 3; ++var13) {
            float var14 = EtherealLyricSync.clamp01(var9 * 3.0F - (float)var13);
            float var15 = 1.0F - (1.0F - var14) * (1.0F - var14);
            float var16 = (float)((double)0.5F + (double)0.5F * Math.sin(var10 * 4.2 - (double)var13 * 0.95));
            float var17 = var15 > 0.02F && var15 < 0.98F ? 0.16F * var16 : 0.0F;
            float var18 = var3 * (0.78F + 0.3F * var15 + var17);
            float var19 = var12 + (float)var13 * var4;
            int var20 = var7.dotIdleArgb();
            int var21 = Col.lerp(var7.dotActiveArgb(), var7.sweepLeadArgb(), 0.25F * var16);
            int var22 = Col.lerp(var20, var21, Math.max(var15, 0.14F * var16));
            if (var8 && !Gfx.isUltraPerf() && var15 > 0.08F) {
               Gfx.blob(var0, var19, var2, var18 * 2.5F, Col.alpha(var7.glowRgb(), var6 * 0.28F * var15));
            }

            Gfx.circle(var0, var19, var2, var18, Col.alpha(var22, var6));
         }

      }
   }

   public static void drawWaitDots3D(class_4597 var0, class_327 var1, Matrix4f var2, float var3, float var4, float var5, SweepPalette var6, boolean var7) {
      if (var0 != null && var1 != null && var2 != null && !(var5 <= 0.02F)) {
         float var8 = EtherealLyricSync.clamp01(var4);
         double var9 = Anim.seconds();
         float var11 = var3 * 10.5F;
         Matrix4f var12 = new Matrix4f();

         for(int var13 = 0; var13 < 3; ++var13) {
            float var14 = EtherealLyricSync.clamp01(var8 * 3.0F - (float)var13);
            float var15 = 1.0F - (1.0F - var14) * (1.0F - var14);
            float var16 = (float)((double)0.5F + (double)0.5F * Math.sin(var9 * 4.2 - (double)var13 * 0.95));
            float var17 = (float)Math.sin(var9 * 3.4 - (double)var13 * 0.85) * var3 * 1.4F;
            float var18 = var3 * (0.95F + 0.36F * var15 + (var15 > 0.02F && var15 < 0.98F ? 0.16F * var16 : 0.0F));
            float var19 = (float)(var13 - 1) * var11;
            int var20 = Col.lerp(var6.dotIdleArgb(), var6.dotActiveArgb(), Math.max(var15, 0.16F * var16));
            int var21 = Col.alpha(var20, var5 * (0.48F + 0.52F * var15));
            if (var21 >>> 24 >= 18) {
               if (var7 && !Gfx.isUltraPerf() && var15 > 0.1F) {
                  int var22 = Col.alpha(var6.glowRgb(), var5 * 0.34F * var15);
                  if (var22 >>> 24 >= 18) {
                     var12.set(var2);
                     var12.translate(var19, var17, -0.05F);
                     var12.scale(var18 * 1.32F, -var18 * 1.32F, var18 * 1.32F);
                     var1.method_27522(DOT_GLYPH, -1.5F, -4.0F, var22, false, var12, var0, class_6415.field_33993, 0, 15728880);
                  }
               }

               var12.set(var2);
               var12.translate(var19, var17, 0.0F);
               var12.scale(var18, -var18, var18);
               var1.method_27522(DOT_GLYPH, -1.5F, -4.0F, var21, false, var12, var0, class_6415.field_33993, 0, 15728880);
            }
         }

      }
   }

   public static float[] computeLineTokenProgress(Lyrics var0, int var1, long var2) {
      if (var0 != null && var1 >= 0 && var1 < var0.lines.size()) {
         EtherealLyricSync.WordTimeline var4 = var0.timelineAt(var1);
         if (var4 != null && !var4.text.isEmpty()) {
            List var5 = cachedTokens(var4.text, var4, 0);
            return var5.isEmpty() ? EMPTY_PROGRESS : EtherealLyricSync.computeSequentialProgress(var5, var4, 0, Math.max(1, var4.text.length()), var2);
         } else {
            return EMPTY_PROGRESS;
         }
      } else {
         return EMPTY_PROGRESS;
      }
   }

   public static float progressForWordIndex(float[] var0, List<String> var1, int var2) {
      if (var0 != null && var1 != null && var2 >= 0) {
         int var3 = 0;
         int var4 = Math.min(var0.length, var1.size());

         for(int var5 = 0; var5 < var4; ++var5) {
            String var6 = (String)var1.get(var5);
            if (var6 != null && !var6.isBlank()) {
               if (var3 == var2) {
                  return var0[var5];
               }

               ++var3;
            }
         }

         return 0.0F;
      } else {
         return 0.0F;
      }
   }

   public static float[] progressPerLineWord(Lyrics var0, Lyrics.Line var1, long var2) {
      if (var0 != null && var1 != null && var1.words != null && !var1.words.isEmpty()) {
         int var4 = var1.words.size();
         float[] var5 = new float[var4];
         EtherealLyricSync.WordTimeline var6 = var0.timelineAt(var1.index);
         if (var6 != null && !var6.text.isEmpty()) {
            List var23 = cachedTokens(var6.text, var6, 0);
            float[] var24 = EtherealLyricSync.computeSequentialProgress(var23, var6, 0, Math.max(1, var6.text.length()), var2);
            int var9 = 0;

            for(int var10 = 0; var10 < var4; ++var10) {
               String var11 = ((Lyrics.Word)var1.words.get(var10)).text;
               String var12 = var11 == null ? "" : var11.trim().replaceAll("\\s+", " ");
               if (var12.isEmpty()) {
                  var5[var10] = var10 > 0 ? var5[var10 - 1] : 0.0F;
               } else {
                  int var13 = var6.text.indexOf(var12, var9);
                  int var14 = var13 >= 0 ? var13 : var9;
                  int var15 = var13 >= 0 ? var13 + var12.length() : Math.min(var6.text.length(), var14 + var12.length());
                  var9 = var15;
                  float var16 = 0.0F;
                  int var17 = 0;
                  int var18 = 0;

                  for(int var19 = 0; var19 < var23.size(); ++var19) {
                     String var20 = (String)var23.get(var19);
                     int var21 = var18;
                     int var22 = var18 + var20.length();
                     var18 = var22;
                     if (!var20.isBlank() && var22 > var14 && var21 < var15) {
                        var16 += var24[var19];
                        ++var17;
                     }
                  }

                  var5[var10] = var17 > 0 ? var16 / (float)var17 : EtherealLyricSync.tokenProgress(var6, var10, var14, var12.length(), var6.text.length(), var2, 0.0F);
               }
            }

            return var5;
         } else {
            for(int var7 = 0; var7 < var4; ++var7) {
               Lyrics.Word var8 = (Lyrics.Word)var1.words.get(var7);
               if (var2 >= var8.end) {
                  var5[var7] = 1.0F;
               } else if (var2 > var8.start) {
                  var5[var7] = EtherealLyricSync.clamp01((float)(var2 - var8.start) / (float)Math.max(40L, var8.end - var8.start));
               }
            }

            return var5;
         }
      } else {
         return EMPTY_PROGRESS;
      }
   }

   public static record SweepPalette(int activeArgb, int sweepLeadArgb, int unsungArgb, int glowRgb, int dotActiveArgb, int dotIdleArgb) {
   }

   public static record AlignedRow(String text, int offset) {
   }
}
