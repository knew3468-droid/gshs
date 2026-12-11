package Dev.lyricszymu.render;

import Dev.lyricszymu.LyricsZymu;
import Dev.lyricszymu.config.ConfigManager;
import Dev.lyricszymu.config.LZConfig;
import Dev.lyricszymu.streambridge.StreamBridgeLicenseManager;
import Dev.lyricszymu.streambridge.ZymuKeyValidator;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.class_10055;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1060;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;

public final class DanteWingsCosmetic {
   private static final int TEX_SIZE = 128;
   private static final int PIXEL_SCALE = 2;
   private static final int OBSIDIAN_GRID_W = 16;
   private static final class_2960 BASE_TEX_ID = LyricsZymu.id("dynamic/dante_wings_base");
   private static final class_2960 EMISSIVE_TEX_ID = LyricsZymu.id("dynamic/dante_wings_emissive");
   private static class_1043 baseTexture;
   private static class_1043 emissiveTexture;
   private static boolean texturesReady;
   private static int emberTickCounter;
   private static boolean commandRegistered;

   private DanteWingsCosmetic() {
   }

   public static boolean canUseDanteWings() {
      LZConfig var0 = ConfigManager.get();
      if (var0 != null && var0.enabled && var0.wingsEnabled) {
         return StreamBridgeLicenseManager.isActivated() && ZymuKeyValidator.isValidForCurrentConfig();
      } else {
         return false;
      }
   }

   public static boolean isLocalPlayerState(class_10055 var0) {
      if (var0 != null && !var0.field_53333 && !var0.field_53542) {
         class_310 var1 = class_310.method_1551();
         return var1 != null && var1.field_1724 != null && var0.field_53528 == var1.field_1724.method_5628();
      } else {
         return false;
      }
   }

   public static boolean canRenderForState(class_10055 var0) {
      return isLocalPlayerState(var0) && canUseDanteWings();
   }

   public static void registerCommand() {
      if (!commandRegistered) {
         commandRegistered = true;
         ClientCommandRegistrationCallback.EVENT.register((ClientCommandRegistrationCallback)(var0, var1) -> var0.register((LiteralArgumentBuilder)ClientCommandManager.literal("zymu").then(ClientCommandManager.literal("wings").executes((var0x) -> handleWingsCommand((FabricClientCommandSource)var0x.getSource())))));
      }
   }

   private static int handleWingsCommand(FabricClientCommandSource var0) {
      boolean var1 = StreamBridgeLicenseManager.isActivated() && ZymuKeyValidator.isValidForCurrentConfig();
      if (!var1) {
         var0.sendError(class_2561.method_43470("§c[LyricsZymu] Sayap Dante Sin Devil Trigger eksklusif untuk pengguna Zymu Key yang valid dan terikat pada akun aktif saat ini."));
         return 0;
      } else {
         LZConfig var2 = ConfigManager.get();
         if (var2 == null) {
            return 0;
         } else {
            var2.wingsEnabled = !var2.wingsEnabled;
            ConfigManager.save();
            if (var2.wingsEnabled) {
               var0.sendFeedback(class_2561.method_43470("§6[LyricsZymu] §eSayap Dante Sin Devil Trigger: §aAKTIF §7(menggantikan Elytra saat dipakai)."));
            } else {
               var0.sendFeedback(class_2561.method_43470("§6[LyricsZymu] §eSayap Dante Sin Devil Trigger: §cNONAKTIF §7(Elytra vanilla kembali normal)."));
            }

            return 1;
         }
      }
   }

   public static void initTextures() {
      ensureTextures();
   }

   public static class_2960 baseTextureId() {
      ensureTextures();
      return BASE_TEX_ID;
   }

   public static class_2960 emissiveTextureId() {
      ensureTextures();
      return EMISSIVE_TEX_ID;
   }

   private static synchronized void ensureTextures() {
      if (!texturesReady) {
         class_310 var0 = class_310.method_1551();
         if (var0 != null) {
            class_1060 var1 = var0.method_1531();
            if (var1 != null) {
               try {
                  class_1011 var2 = new class_1011(128, 128, false);
                  class_1011 var3 = new class_1011(128, 128, false);
                  paintProceduralTextures(var2, var3);
                  class_1043 var4 = new class_1043(() -> "lyricszymu_dante_wings_base", var2);
                  class_1043 var5 = new class_1043(() -> "lyricszymu_dante_wings_emissive", var3);
                  var1.method_4616(BASE_TEX_ID, var4);
                  var1.method_4616(EMISSIVE_TEX_ID, var5);
                  var4.method_4524();
                  var5.method_4524();
                  baseTexture = var4;
                  emissiveTexture = var5;
                  texturesReady = true;
               } catch (Throwable var6) {
                  LyricsZymu.LOG.warn("[LyricsZymu] Failed to build procedural Dante wings textures: {}", var6.toString());
               }

            }
         }
      }
   }

   public static synchronized void dispose() {
      texturesReady = false;

      try {
         class_310 var0 = class_310.method_1551();
         class_1060 var1 = var0 != null ? var0.method_1531() : null;
         if (var1 != null) {
            destroyId(var1, BASE_TEX_ID);
            destroyId(var1, EMISSIVE_TEX_ID);
         }
      } catch (Throwable var2) {
      }

      closeTex(baseTexture);
      baseTexture = null;
      closeTex(emissiveTexture);
      emissiveTexture = null;
   }

   private static void destroyId(class_1060 var0, class_2960 var1) {
      try {
         var0.method_4615(var1);
      } catch (Throwable var3) {
      }

   }

   private static void closeTex(class_1043 var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (Throwable var2) {
         }
      }

   }

   private static void paintProceduralTextures(class_1011 var0, class_1011 var1) {
      byte var2 = 64;
      byte var3 = 64;
      int var4 = var2 - 16;
      int[] var5 = new int[var4];

      for(int var6 = 0; var6 < var4; ++var6) {
         float var7 = (float)var6 / (float)(var4 - 1);
         var5[var6] = computeJaggedCutoffRow(var6, var7, var3);
      }

      for(int var15 = 0; var15 < var3; ++var15) {
         float var16 = (float)var15 / (float)(var3 - 1);

         for(int var8 = 0; var8 < var2; ++var8) {
            int var9;
            int var10;
            if (var8 < 16) {
               float var11 = (float)var8 / 15.0F;
               var9 = sampleObsidianVoxel(var8, var15, var11, var16);
               var10 = 0;
            } else {
               int var17 = var8 - 16;
               float var12 = (float)var17 / (float)(var4 - 1);
               int var13 = var5[var17];
               int[] var14 = sampleMagmaVoxel(var17, var15, var12, var16, var13, var3);
               var9 = var14[0];
               var10 = var14[1];
            }

            for(int var18 = 0; var18 < 2; ++var18) {
               for(int var19 = 0; var19 < 2; ++var19) {
                  int var20 = var8 * 2 + var19;
                  int var21 = var15 * 2 + var18;
                  var0.method_61941(var20, var21, var9);
                  var1.method_61941(var20, var21, var10);
               }
            }
         }
      }

   }

   private static int computeJaggedCutoffRow(int var0, float var1, int var2) {
      int var3 = var0 / 2;
      float var4 = hash2(var3 * 13 + 5, 31);
      float var5 = hash2(var3 * 7 + 19, 67);
      double var6 = Math.abs(Math.sin((double)var1 * Math.PI * (double)2.5F)) * (double)6.5F + Math.abs(Math.sin((double)var1 * Math.PI * (double)5.0F + 0.7)) * (double)4.5F;
      int var8 = Math.round((float)var6 + var4 * 6.0F + var5 * 4.0F);
      float var9 = clamp01(Math.min(var1, 1.0F - var1) * 5.0F);
      int var10 = var2 - 2;
      int var11 = var10 - Math.round((float)var8 * (0.35F + 0.65F * var9));
      return Math.max(var2 / 2, Math.min(var2 - 2, var11));
   }

   private static int sampleObsidianVoxel(int var0, int var1, float var2, float var3) {
      float var4 = hash2(var0, var1);
      float var5 = hash2(var0 / 2, var1 / 2);
      float var6 = Math.min(Math.min(var2, 1.0F - var2), Math.min(var3, 1.0F - var3));
      boolean var7 = var6 < 0.08F || (var0 + var1 * 2) % 6 == 0 && var5 > 0.58F;
      int var8 = clampByte(7.0F + var4 * 4.0F + var5 * 6.0F + (var7 ? 6.0F : 0.0F));
      int var9 = clampByte(6.0F + var4 * 3.0F + var5 * 5.0F + (var7 ? 5.0F : 0.0F));
      int var10 = clampByte(9.0F + var4 * 5.0F + var5 * 8.0F + (var7 ? 8.0F : 0.0F));
      return packArgb(255, var8, var9, var10);
   }

   private static int[] sampleMagmaVoxel(int var0, int var1, float var2, float var3, int var4, int var5) {
      if (var1 > var4) {
         return new int[]{0, 0};
      } else {
         float var6 = Math.min(var2, 1.0F - var2);
         float var8 = (float)(var4 - var1) / (float)var5;
         float var9 = Math.min(var6 * 1.15F, Math.min(var3 * 1.25F, var8 * 1.55F));
         float var10 = smoothstep(0.03F, 0.24F, var9);
         float var11 = voronoiCrack(var2 * 4.6F + 0.9F, var3 * 5.6F + 0.4F);
         float var12 = voronoiCrack(var2 * 8.8F - 1.7F, var3 * 9.8F + 2.3F);
         float var13 = (hash2(var0, var1) - 0.5F) * 0.08F;
         float var14 = clamp01(1.0F - var11 / 0.19F);
         float var15 = clamp01(1.0F - var12 / 0.13F) * 0.55F;
         float var16 = clamp01(Math.max(var14, var15));
         float var17 = clamp01(var10 * 0.68F + var16 * var10 * 0.46F + var13);
         float var18;
         float var19;
         float var20;
         if (var17 < 0.38F) {
            float var21 = var17 / 0.38F;
            var18 = lerp(59.0F, 122.0F, var21);
            var19 = lerp(4.0F, 9.0F, var21);
            var20 = lerp(4.0F, 9.0F, var21);
         } else {
            float var30 = (var17 - 0.38F) / 0.62F;
            var18 = lerp(122.0F, 217.0F, var30);
            var19 = lerp(9.0F, 43.0F, var30);
            var20 = lerp(9.0F, 4.0F, var30);
         }

         int var31 = packArgb(255, clampByte(var18), clampByte(var19), clampByte(var20));
         float var22 = smoothstep(0.07F, 0.21F, var6) * smoothstep(0.05F, 0.17F, var3) * smoothstep(0.02F, 0.11F, var8);
         float var23 = clamp01((var16 - 0.26F) / 0.74F) * var22;
         if (var23 <= 0.06F) {
            return new int[]{var31, 0};
         } else {
            float var24 = smoothstep(0.32F, 0.92F, var23);
            float var25 = 255.0F * var23;
            float var26 = lerp(106.0F, 210.0F, var24) * var23;
            float var27 = lerp(0.0F, 63.0F, var24) * var23;
            int var28 = clampByte(var23 * 255.0F);
            int var29 = packArgb(var28, clampByte(var25), clampByte(var26), clampByte(var27));
            return new int[]{var31, var29};
         }
      }
   }

   private static float voronoiCrack(float var0, float var1) {
      int var2 = (int)Math.floor((double)var0);
      int var3 = (int)Math.floor((double)var1);
      float var4 = var0 - (float)var2;
      float var5 = var1 - (float)var3;
      float var6 = 99.0F;
      float var7 = 99.0F;

      for(int var8 = -1; var8 <= 1; ++var8) {
         for(int var9 = -1; var9 <= 1; ++var9) {
            int var10 = var2 + var9;
            int var11 = var3 + var8;
            float var12 = (float)var9 + 0.18F + 0.64F * hash2(var10 * 31 + 7, var11 * 17 + 13);
            float var13 = (float)var8 + 0.18F + 0.64F * hash2(var10 * 19 + 29, var11 * 41 + 3);
            float var14 = var12 - var4;
            float var15 = var13 - var5;
            float var16 = (float)Math.sqrt((double)(var14 * var14 + var15 * var15));
            if (var16 < var6) {
               var7 = var6;
               var6 = var16;
            } else if (var16 < var7) {
               var7 = var16;
            }
         }
      }

      return var7 - var6;
   }

   public static void tick(class_310 var0) {
      if (var0 != null && var0.field_1724 != null && var0.field_1687 != null && !var0.method_1569()) {
         if (canUseDanteWings()) {
            class_746 var1 = var0.field_1724;
            class_638 var2 = var0.field_1687;
            class_243 var3 = var1.method_18798();
            double var4 = var3 != null ? var3.field_1352 * var3.field_1352 + var3.field_1351 * var3.field_1351 + var3.field_1350 * var3.field_1350 : (double)0.0F;
            boolean var6 = var1.method_6128();
            boolean var7 = var6 || var1.method_5624() || var4 > 0.0022;
            ++emberTickCounter;
            int var8 = var6 ? 2 : (var7 ? 4 : 5);
            if (emberTickCounter % var8 == 0) {
               double var9 = Math.toRadians((double)var1.method_36454());
               double var11 = -Math.sin(var9);
               double var13 = Math.cos(var9);
               double var15 = Math.cos(var9);
               double var17 = Math.sin(var9);
               double var19 = var1.method_23317();
               double var21 = var1.method_23318() + (var6 ? 0.72 : 1.15);
               double var23 = var1.method_23321();
               int var25 = var6 ? 2 + (emberTickCounter / 2 & 1) : 1 + (emberTickCounter & 1);

               for(int var26 = 0; var26 < var25; ++var26) {
                  double var27 = (double)hash2(emberTickCounter + var26 * 17, emberTickCounter * 3 + var26 * 5) * (double)2.0F - (double)1.0F;
                  double var29 = (double)hash2(emberTickCounter * 7 + var26 * 23, emberTickCounter + 41) * (double)2.0F - (double)1.0F;
                  double var31 = (double)hash2(emberTickCounter * 11 + 3, var26 * 37 + emberTickCounter);
                  double var33 = (var26 % 2 == 0 ? (double)1.0F : (double)-1.0F) * (0.42 + Math.abs(var27) * (double)1.75F);
                  double var35 = -0.35 + var31 * 1.45;
                  double var37 = 0.38 + Math.abs(var29) * 0.52;
                  double var39 = var19 - var11 * var37 + var15 * var33;
                  double var41 = var21 + var35;
                  double var43 = var23 - var13 * var37 + var17 * var33;
                  double var45 = var6 ? 0.022 : 0.009;
                  double var47 = -var11 * var45 + var27 * 0.007;
                  double var49 = var6 ? 0.006 + var31 * 0.01 : 0.014 + var31 * 0.014;
                  double var51 = -var13 * var45 + var29 * 0.007;
                  if ((emberTickCounter + var26 * 3) % 7 == 0) {
                     var2.method_8466(class_2398.field_11240, false, false, var39, var41, var43, var47, var49, var51);
                  } else {
                     var2.method_8466(class_2398.field_27783, false, false, var39, var41, var43, var47, var49, var51);
                  }
               }

            }
         }
      }
   }

   private static float hash2(int var0, int var1) {
      int var2 = var0 * 374761393 + var1 * 668265263;
      var2 = (var2 ^ var2 >>> 13) * 1274126177;
      var2 ^= var2 >>> 16;
      return (float)(var2 & '\uffff') / 65535.0F;
   }

   private static float smoothstep(float var0, float var1, float var2) {
      float var3 = clamp01((var2 - var0) / (var1 - var0));
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static float clamp01(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   private static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   private static int clampByte(float var0) {
      int var1 = Math.round(var0);
      return var1 < 0 ? 0 : Math.min(var1, 255);
   }

   private static int packArgb(int var0, int var1, int var2, int var3) {
      return (var0 & 255) << 24 | (var1 & 255) << 16 | (var2 & 255) << 8 | var3 & 255;
   }
}
