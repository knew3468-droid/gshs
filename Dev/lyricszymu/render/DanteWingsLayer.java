package Dev.lyricszymu.render;

import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3883;
import net.minecraft.class_3887;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_746;
import org.joml.Quaternionf;

public final class DanteWingsLayer extends class_3887<class_10055, class_591> {
   private static final int FULLBRIGHT = 15728880;
   private static float smoothGlide;
   private static float smoothMove;
   private static float smoothAir;
   private static float smoothSneak;
   private static long lastFrameNs;

   public DanteWingsLayer(class_3883<class_10055, class_591> var1) {
      super(var1);
   }

   public void method_4199(class_4587 var1, class_11659 var2, int var3, class_10055 var4, float var5, float var6) {
      if (DanteWingsCosmetic.canRenderForState(var4)) {
         renderElytraReplacement(var1, var2, var3, var4, (class_591)this.method_17165());
      }
   }

   public static void renderElytraReplacement(class_4587 var0, class_11659 var1, int var2, class_10055 var3, class_591 var4) {
      if (var0 != null && var1 != null && var3 != null && !var3.field_53333 && !var3.field_53542) {
         if (DanteWingsCosmetic.canUseDanteWings()) {
            class_630 var5 = var4 != null ? var4.field_3391 : null;
            long var6 = System.nanoTime();
            float var8 = lastFrameNs == 0L ? 0.016F : Math.min(0.08F, Math.max(0.001F, (float)(var6 - lastFrameNs) / 1.0E9F));
            lastFrameNs = var6;
            double var9 = (double)var6 / (double)1.0E9F % (double)3600.0F;
            boolean var11 = var3.field_53418 != null && !var3.field_53418.method_7960();
            boolean var12 = var3.field_53411;
            boolean var13 = var3.field_53410 || var3.field_53334;
            float var14 = class_3532.method_15363(var3.field_53451, 0.0F, 1.4F);
            boolean var15 = false;
            boolean var16 = false;
            float var17 = 0.0F;
            class_310 var18 = class_310.method_1551();
            if (var18 != null && var18.field_1724 != null && var3.field_53528 == var18.field_1724.method_5628()) {
               class_746 var19 = var18.field_1724;
               var15 = !var19.method_24828() && !var12;
               var16 = var19.method_5624();
               class_243 var20 = var19.method_18798();
               if (var20 != null) {
                  var17 = (float)var20.field_1351;
               }
            }

            float var37 = 1.0F - (float)Math.exp((double)(-var8 * 9.5F));
            smoothGlide += ((var12 ? 1.0F : 0.0F) - smoothGlide) * var37;
            smoothMove += ((var16 ? 1.0F : Math.min(1.0F, var14 * 1.1F)) - smoothMove) * var37;
            smoothAir += ((var15 ? 1.0F : 0.0F) - smoothAir) * var37;
            smoothSneak += ((var13 ? 1.0F : 0.0F) - smoothSneak) * var37;
            float var38 = Math.max(smoothGlide, var3.method_64259());
            float var21 = 0.78F + 0.22F * (float)Math.sin(var9 * (!var12 && !var16 ? (double)3.0F : 5.6));
            byte var22 = -1;
            int var23 = Math.max(175, Math.min(255, Math.round((195.0F + 58.0F * var21) * (0.9F + 0.1F * Math.max(var38, smoothMove)))));
            int var24 = (var23 & 255) << 24 | (var23 & 255) << 16 | (var23 & 255) << 8 | var23 & 255;
            DanteWingsCosmetic.initTextures();
            class_2960 var25 = DanteWingsCosmetic.baseTextureId();
            class_2960 var26 = DanteWingsCosmetic.emissiveTextureId();
            class_1921 var27 = class_12249.method_75994(var25);
            class_1921 var28 = class_12249.method_76000(var26);
            float var29 = var11 ? 0.182F : 0.152F;
            float var30 = class_3532.method_15363(var3.field_53448 / 55.0F, -1.0F, 1.0F);
            float var31 = (float)Math.toDegrees((double)(var3.field_53415 - 0.2617994F));
            float var32 = (float)Math.toDegrees((double)var3.field_53416);
            float var33 = (float)Math.toDegrees((double)(-(var3.field_53417 + 0.2617994F)));
            var0.method_22903();

            try {
               if (var5 != null && var5.field_3665) {
                  var5.method_22703(var0);
               }

               if (!var12) {
                  var0.method_46416(0.0F, -0.01F, 0.01F);
               }

               renderDorsalSpine(var0, var1, var27, var2, var22, var29);
               renderWingSide(var0, var1, var27, var28, var2, var22, var24, -1, var29, var9, var38, smoothMove, smoothAir, smoothSneak, var30, var17, var31, var32, var33);
               renderWingSide(var0, var1, var27, var28, var2, var22, var24, 1, var29, var9, var38, smoothMove, smoothAir, smoothSneak, var30, var17, var31, var32, var33);
            } finally {
               var0.method_22909();
            }

         }
      }
   }

   private static void renderDorsalSpine(class_4587 var0, class_11659 var1, class_1921 var2, int var3, int var4, float var5) {
      var0.method_22903();

      try {
         var0.method_46416(0.0F, 0.23F, var5);
         var1.method_73483(var0, var2, (var2x, var3x) -> {
            drawVoxelBoneChain(var3x, var2x, var3, var4, 0.0F, -0.08F, 0.01F, 0.0F, 0.34F, 0.04F, 0.056F, 0.024F, 5);
            drawVoxelBoneChain(var3x, var2x, var3, var4, 0.0F, 0.34F, 0.04F, 0.0F, 0.48F, 0.06F, 0.024F, 0.008F, 3);

            for(int var4x = -1; var4x <= 1; var4x += 2) {
               float var5 = (float)var4x;
               drawVoxelBoneChain(var3x, var2x, var3, var4, var5 * 0.03F, -0.02F, 0.015F, var5 * 0.16F, -0.11F, 0.025F, 0.044F, 0.04F, 3);
               drawVoxelBoneChain(var3x, var2x, var3, var4, var5 * 0.02F, 0.05F, 0.02F, var5 * 0.135F, 0.04F, 0.025F, 0.038F, 0.034F, 3);
               drawCurvedVoxelRib(var3x, var2x, var3, var4, var5 * 0.03F, 0.1F, 0.03F, var5 * 0.11F, 0.09F, 0.05F, var5 * 0.17F, 0.14F, 0.06F, 0.022F, 0.008F, 3);
               drawCurvedVoxelRib(var3x, var2x, var3, var4, var5 * 0.025F, 0.2F, 0.035F, var5 * 0.09F, 0.19F, 0.055F, var5 * 0.14F, 0.25F, 0.065F, 0.019F, 0.007F, 3);
               drawCurvedVoxelRib(var3x, var2x, var3, var4, var5 * 0.02F, 0.3F, 0.04F, var5 * 0.07F, 0.3F, 0.06F, var5 * 0.1F, 0.35F, 0.07F, 0.016F, 0.006F, 2);
            }

         });
      } finally {
         var0.method_22909();
      }

   }

   private static void renderWingSide(class_4587 var0, class_11659 var1, class_1921 var2, class_1921 var3, int var4, int var5, int var6, int var7, float var8, double var9, float var11, float var12, float var13, float var14, float var15, float var16, float var17, float var18, float var19) {
      float var20 = (float)var7;
      float var21 = (float)Math.sin(var9 * (double)2.0F + (double)var7 * 0.2);
      float var22 = (float)Math.sin(var9 * 7.6 + (double)var7 * 0.3);
      float var23 = (float)Math.sin(var9 * 8.2 + (double)var7 * 0.18);
      float var24 = 30.0F + var12 * 6.0F - var13 * 5.0F - var11 * (14.0F - var15 * 7.0F) + var14 * 6.0F - class_3532.method_15363(var18 * 0.55F + var19 * 0.18F, -14.0F, 18.0F);
      float var25 = -5.0F - var12 * 3.0F - var13 * 7.0F - var11 * (6.0F - var15 * 10.0F) + var14 * 5.0F + class_3532.method_15363(var17 * 0.45F, -20.0F, 26.0F);
      float var26 = 2.0F + var12 * 5.0F + var13 * 12.0F + var11 * 10.0F + class_3532.method_15363(var19 * 0.65F, -18.0F, 34.0F) + var21 * 2.2F * (1.0F - var11) + var22 * 6.2F * var12 * (1.0F - var11) + var23 * 9.0F * var11 + class_3532.method_15363(-var16 * 16.0F, -10.0F, 14.0F) * var13;
      var0.method_22903();

      try {
         var0.method_46416(var20 * 0.155F, 0.115F + var14 * 0.03F, var8 + 0.025F);
         var0.method_22907((new Quaternionf()).rotationY((float)Math.toRadians((double)(var20 * -var24))));
         var0.method_22907((new Quaternionf()).rotationX((float)Math.toRadians((double)var25)));
         var0.method_22907((new Quaternionf()).rotationZ((float)Math.toRadians((double)(var20 * -var26))));
         renderPrimaryWingGeometry(var0, var1, var2, var3, var4, var5, var6, var20, var11, var12, var9);
      } finally {
         var0.method_22909();
      }

      float var27 = (float)Math.sin(var9 * (double)2.0F - 0.8 + (double)var7 * 0.2);
      float var28 = (float)Math.sin(var9 * 7.6 - 0.9 + (double)var7 * 0.3);
      float var29 = 36.0F + var12 * 5.0F - var13 * 4.0F - var11 * (14.0F - var15 * 6.0F) + var14 * 5.0F - class_3532.method_15363(var18 * 0.4F + var19 * 0.14F, -12.0F, 14.0F);
      float var30 = 9.0F + var14 * 5.0F - var11 * 7.0F + class_3532.method_15363(var17 * 0.38F, -16.0F, 22.0F);
      float var31 = -5.0F - var12 * 4.0F - var13 * 7.0F - var11 * 6.0F + class_3532.method_15363(var19 * 0.42F, -14.0F, 24.0F) + var27 * 1.8F * (1.0F - var11) + var28 * 5.0F * var12 * (1.0F - var11) + var23 * 6.0F * var11;
      var0.method_22903();

      try {
         var0.method_46416(var20 * 0.125F, 0.27F + var14 * 0.035F, var8 + 0.018F);
         var0.method_22907((new Quaternionf()).rotationY((float)Math.toRadians((double)(var20 * -var29))));
         var0.method_22907((new Quaternionf()).rotationX((float)Math.toRadians((double)var30)));
         var0.method_22907((new Quaternionf()).rotationZ((float)Math.toRadians((double)(var20 * -var31))));
         renderSecondaryWingGeometry(var0, var1, var2, var3, var4, var5, var6, var20, var11);
      } finally {
         var0.method_22909();
      }

   }

   private static void renderPrimaryWingGeometry(class_4587 var0, class_11659 var1, class_1921 var2, class_1921 var3, int var4, int var5, int var6, float var7, float var8, float var9, double var10) {
      float var12 = 1.0F + var8 * 0.18F + var9 * 0.04F;
      float var13 = (float)Math.sin(var10 * (double)4.0F) * 0.022F * (0.3F + var8);
      float var14 = 0.0F;
      float var15 = 0.0F;
      float var16 = 0.0F;
      float var17 = var7 * 0.28F * var12;
      float var18 = -0.26F;
      float var19 = 0.05F;
      float var20 = var7 * 0.47F * var12;
      float var21 = -0.56F;
      float var22 = 0.06F;
      float var23 = var7 * 0.64F * var12;
      float var24 = -0.84F - 0.04F * var8 + var13;
      float var25 = 0.05F;
      float var26 = var7 * 1.26F * var12;
      float var27 = -0.8F + var13;
      float var28 = 0.09F;
      float var29 = var7 * 1.84F * var12;
      float var30 = -0.71F + var13;
      float var31 = 0.14F;
      float var32 = var7 * 2.4F * var12;
      float var33 = -0.54F + var13 * 1.25F;
      float var34 = 0.21F;
      float var35 = var23 - var7 * 0.08F;
      float var36 = var24 - 0.21F;
      float var37 = var25 - 0.01F;
      float var38 = var23 - var7 * 0.3F;
      float var39 = var24 - 0.19F;
      float var40 = var25 - 0.05F;
      float var41 = var23 + var7 * 0.06F;
      float var42 = var24 - 0.14F;
      float var43 = var25 + 0.03F;
      float var44 = var23 + var7 * 0.12F;
      float var45 = var24 - 0.23F;
      float var46 = var25 + 0.05F;
      float var47 = var17 - var7 * 0.09F;
      float var48 = var18 - 0.16F;
      float var49 = var19 - 0.02F;
      float var50 = var20 - var7 * 0.09F;
      float var51 = var21 - 0.15F;
      float var52 = var22 - 0.01F;
      float var53 = var7 * 1.9F * var12;
      float var54 = -0.26F;
      float var55 = 0.19F;
      float var56 = var7 * 1.86F * var12;
      float var57 = 0.18F + var13;
      float var58 = 0.23F;
      float var59 = var7 * 1.44F * var12;
      float var60 = -0.18F;
      float var61 = 0.16F;
      float var62 = var7 * 1.46F * var12;
      float var63 = 0.52F;
      float var64 = 0.22F;
      float var65 = var7 * 0.92F * var12;
      float var66 = -0.06F;
      float var67 = 0.12F;
      float var68 = var7 * 1.04F * var12;
      float var69 = 0.76F;
      float var70 = 0.18F;
      float var71 = var7 * 0.48F * var12;
      float var72 = 0.14F;
      float var73 = 0.09F;
      float var74 = var7 * 0.58F * var12;
      float var75 = 0.62F;
      float var76 = 0.13F;
      float var77 = var7 * 2.24F * var12;
      float var78 = -0.42F + var13;
      float var79 = 0.19F;
      float var80 = var7 * 1.76F * var12;
      float var81 = 0.06F + var13;
      float var82 = 0.21F;
      float var83 = var7 * 1.38F * var12;
      float var84 = 0.38F;
      float var85 = 0.2F;
      float var86 = var7 * 0.96F * var12;
      float var87 = 0.6F;
      float var88 = 0.17F;
      float var89 = var7 * 0.52F * var12;
      float var90 = 0.48F;
      float var91 = 0.12F;
      float var92 = var7 * 0.05F;
      float var93 = 0.15F;
      float var94 = 0.04F;
      float var95 = var17 + var7 * 0.04F;
      float var96 = var18 + 0.3F;
      float var97 = var19 + 0.06F;
      var1.method_73483(var0, var2, (var87x, var88x) -> {
         drawVoxelBoneChain(var88x, var87x, var4, var5, var14, var15, var16, var17, var18, var19, 0.064F, 0.054F, 4);
         drawVoxelBoneChain(var88x, var87x, var4, var5, var17, var18, var19, var20, var21, var22, 0.058F, 0.05F, 4);
         drawVoxelBoneChain(var88x, var87x, var4, var5, var20, var21, var22, var23, var24, var25, 0.054F, 0.046F, 4);
         drawVoxelBoneChain(var88x, var87x, var4, var5, var23, var24, var25, var26, var27, var28, 0.05F, 0.04F, 6);
         drawVoxelBoneChain(var88x, var87x, var4, var5, var26, var27, var28, var29, var30, var31, 0.04F, 0.028F, 6);
         drawVoxelBoneChain(var88x, var87x, var4, var5, var29, var30, var31, var32, var33, var34, 0.028F, 0.01F, 6);
         drawDorsalVoxelSpike(var88x, var87x, var4, var5, var26, var27, var28, var7 * 0.05F, 0.11F);
         drawDorsalVoxelSpike(var88x, var87x, var4, var5, (var26 + var29) * 0.5F, (var27 + var30) * 0.5F, (var28 + var31) * 0.5F, var7 * 0.05F, 0.09F);
         drawDorsalVoxelSpike(var88x, var87x, var4, var5, var29, var30, var31, var7 * 0.04F, 0.08F);
         drawCurvedVoxelRib(var88x, var87x, var4, var5, var23, var24, var25, var35, var36, var37, var38, var39, var40, 0.038F, 0.008F, 4);
         drawCurvedVoxelRib(var88x, var87x, var4, var5, var23, var24, var25, var41, var42, var43, var44, var45, var46, 0.03F, 0.007F, 3);
         drawVoxelBoneChain(var88x, var87x, var4, var5, var17, var18, var19, var47, var48, var49, 0.026F, 0.007F, 3);
         drawVoxelBoneChain(var88x, var87x, var4, var5, var20, var21, var22, var50, var51, var52, 0.026F, 0.007F, 3);
         drawCurvedVoxelRib(var88x, var87x, var4, var5, var29, var30, var31, var53, var54, var55, var56, var57, var58, 0.028F, 0.008F, 6);
         drawCurvedVoxelRib(var88x, var87x, var4, var5, var26, var27, var28, var59, var60, var61, var62, var63, var64, 0.032F, 0.008F, 7);
         drawCurvedVoxelRib(var88x, var87x, var4, var5, var23, var24, var25, var65, var66, var67, var68, var69, var70, 0.034F, 0.009F, 7);
         drawCurvedVoxelRib(var88x, var87x, var4, var5, var17, var18, var19, var71, var72, var73, var74, var75, var76, 0.028F, 0.008F, 5);
         emitFoldedMembraneBay(var88x, var87x, var4, var5, var29, var30, var31, var32, var33, var34, var77, var78, var79, var80, var81, var82, 0.26F, 0.99F, 0.02F, 0.99F, 0.035F);
         emitFoldedMembraneBay(var88x, var87x, var4, var5, var26, var27, var28, var29, var30, var31, var80, var81, var82, var83, var84, var85, 0.99F, 0.26F, 0.02F, 0.99F, 0.045F);
         emitFoldedMembraneBay(var88x, var87x, var4, var5, var23, var24, var25, var26, var27, var28, var83, var84, var85, var86, var87, var88, 0.26F, 0.99F, 0.02F, 0.99F, 0.05F);
         emitFoldedMembraneBay(var88x, var87x, var4, var5, var17, var18, var19, var23, var24, var25, var86, var87, var88, var89, var90, var91, 0.99F, 0.26F, 0.02F, 0.99F, 0.04F);
         emitFoldedMembraneBay(var88x, var87x, var4, var5, var14, var15, var16, var17, var18, var19, var95, var96, var97, var92, var93, var94, 0.28F, 0.96F, 0.02F, 0.94F, 0.025F);
      });
      var1.method_73483(var0, var3, (var40x, var41x) -> {
         emitFoldedMembraneBay(var41x, var40x, 15728880, var6, var29, var30, var31, var32, var33, var34, var77, var78, var79, var80, var81, var82, 0.26F, 0.99F, 0.02F, 0.99F, 0.035F);
         emitFoldedMembraneBay(var41x, var40x, 15728880, var6, var26, var27, var28, var29, var30, var31, var80, var81, var82, var83, var84, var85, 0.99F, 0.26F, 0.02F, 0.99F, 0.045F);
         emitFoldedMembraneBay(var41x, var40x, 15728880, var6, var23, var24, var25, var26, var27, var28, var83, var84, var85, var86, var87, var88, 0.26F, 0.99F, 0.02F, 0.99F, 0.05F);
         emitFoldedMembraneBay(var41x, var40x, 15728880, var6, var17, var18, var19, var23, var24, var25, var86, var87, var88, var89, var90, var91, 0.99F, 0.26F, 0.02F, 0.99F, 0.04F);
         emitFoldedMembraneBay(var41x, var40x, 15728880, var6, var14, var15, var16, var17, var18, var19, var95, var96, var97, var92, var93, var94, 0.28F, 0.96F, 0.02F, 0.94F, 0.025F);
      });
   }

   private static void renderSecondaryWingGeometry(class_4587 var0, class_11659 var1, class_1921 var2, class_1921 var3, int var4, int var5, int var6, float var7, float var8) {
      float var9 = 1.0F + var8 * 0.16F;
      float var10 = 0.0F;
      float var11 = 0.0F;
      float var12 = 0.0F;
      float var13 = var7 * 0.42F * var9;
      float var14 = -0.02F;
      float var15 = 0.05F;
      float var16 = var7 * 0.92F * var9;
      float var17 = 0.26F - 0.04F * var8;
      float var18 = 0.12F;
      float var19 = var7 * 1.44F * var9;
      float var20 = 0.72F - 0.08F * var8;
      float var21 = 0.2F;
      float var22 = var13 - var7 * 0.04F;
      float var23 = var14 - 0.14F;
      float var24 = var15 - 0.01F;
      float var25 = var13 - var7 * 0.15F;
      float var26 = var14 - 0.16F;
      float var27 = var15 - 0.03F;
      float var28 = var13 + var7 * 0.08F;
      float var29 = var14 - 0.15F;
      float var30 = var15 + 0.04F;
      float var31 = var7 * 1.04F * var9;
      float var32 = 0.64F;
      float var33 = 0.17F;
      float var34 = var7 * 1.12F * var9;
      float var35 = 1.02F;
      float var36 = 0.22F;
      float var37 = var7 * 0.66F * var9;
      float var38 = 0.56F;
      float var39 = 0.13F;
      float var40 = var7 * 0.76F * var9;
      float var41 = 1.06F;
      float var42 = 0.18F;
      float var43 = var7 * 0.3F * var9;
      float var44 = 0.46F;
      float var45 = 0.09F;
      float var46 = var7 * 0.4F * var9;
      float var47 = 0.86F;
      float var48 = 0.13F;
      float var49 = var7 * 1.32F * var9;
      float var50 = 0.68F;
      float var51 = 0.19F;
      float var52 = var7 * 1.04F * var9;
      float var53 = 0.88F;
      float var54 = 0.2F;
      float var55 = var7 * 0.7F * var9;
      float var56 = 0.9F;
      float var57 = 0.17F;
      float var58 = var7 * 0.34F * var9;
      float var59 = 0.72F;
      float var60 = 0.12F;
      float var61 = var7 * 0.06F;
      float var62 = 0.2F;
      float var63 = 0.04F;
      var1.method_73483(var0, var2, (var57x, var58x) -> {
         drawVoxelBoneChain(var58x, var57x, var4, var5, var10, var11, var12, var13, var14, var15, 0.048F, 0.038F, 4);
         drawVoxelBoneChain(var58x, var57x, var4, var5, var13, var14, var15, var16, var17, var18, 0.04F, 0.028F, 5);
         drawVoxelBoneChain(var58x, var57x, var4, var5, var16, var17, var18, var19, var20, var21, 0.028F, 0.008F, 5);
         drawCurvedVoxelRib(var58x, var57x, var4, var5, var13, var14, var15, var22, var23, var24, var25, var26, var27, 0.026F, 0.006F, 3);
         drawVoxelBoneChain(var58x, var57x, var4, var5, var13, var14, var15, var28, var29, var30, 0.022F, 0.006F, 3);
         drawCurvedVoxelRib(var58x, var57x, var4, var5, var16, var17, var18, var31, var32, var33, var34, var35, var36, 0.024F, 0.006F, 4);
         drawCurvedVoxelRib(var58x, var57x, var4, var5, var13, var14, var15, var37, var38, var39, var40, var41, var42, 0.026F, 0.007F, 5);
         drawCurvedVoxelRib(var58x, var57x, var4, var5, var10, var11, var12, var43, var44, var45, var46, var47, var48, 0.022F, 0.006F, 4);
         emitFoldedMembraneBay(var58x, var57x, var4, var5, var16, var17, var18, var19, var20, var21, var49, var50, var51, var52, var53, var54, 0.28F, 0.98F, 0.02F, 0.99F, 0.03F);
         emitFoldedMembraneBay(var58x, var57x, var4, var5, var13, var14, var15, var16, var17, var18, var52, var53, var54, var55, var56, var57, 0.98F, 0.28F, 0.02F, 0.99F, 0.035F);
         emitFoldedMembraneBay(var58x, var57x, var4, var5, var10, var11, var12, var13, var14, var15, var55, var56, var57, var58, var59, var60, 0.28F, 0.98F, 0.02F, 0.99F, 0.03F);
         emitFoldedMembraneBay(var58x, var57x, var4, var5, var61, var62, var63, var10, var11, var12, var58, var59, var60, var61 + var7 * 0.14F, var62 + 0.18F, var63 + 0.04F, 0.28F, 0.95F, 0.02F, 0.92F, 0.02F);
      });
      var1.method_73483(var0, var3, (var29x, var30x) -> {
         emitFoldedMembraneBay(var30x, var29x, 15728880, var6, var16, var17, var18, var19, var20, var21, var49, var50, var51, var52, var53, var54, 0.28F, 0.98F, 0.02F, 0.99F, 0.03F);
         emitFoldedMembraneBay(var30x, var29x, 15728880, var6, var13, var14, var15, var16, var17, var18, var52, var53, var54, var55, var56, var57, 0.98F, 0.28F, 0.02F, 0.99F, 0.035F);
         emitFoldedMembraneBay(var30x, var29x, 15728880, var6, var10, var11, var12, var13, var14, var15, var55, var56, var57, var58, var59, var60, 0.28F, 0.98F, 0.02F, 0.99F, 0.03F);
         emitFoldedMembraneBay(var30x, var29x, 15728880, var6, var61, var62, var63, var10, var11, var12, var58, var59, var60, var61 + var7 * 0.14F, var62 + 0.18F, var63 + 0.04F, 0.28F, 0.95F, 0.02F, 0.92F, 0.02F);
      });
   }

   private static void drawVoxelBoneChain(class_4588 var0, class_4587.class_4665 var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, int var12) {
      for(int var13 = 0; var13 < var12; ++var13) {
         float var14 = var12 == 1 ? 0.5F : ((float)var13 + 0.5F) / (float)var12;
         float var15 = var4 + (var7 - var4) * var14;
         float var16 = var5 + (var8 - var5) * var14;
         float var17 = var6 + (var9 - var6) * var14;
         float var18 = Math.abs(var7 - var4) / (float)var12;
         float var19 = Math.abs(var8 - var5) / (float)var12;
         float var20 = Math.abs(var9 - var6) / (float)var12;
         float var21 = var10 + (var11 - var10) * var14;
         float var22 = var13 % 2 == 0 ? 1.08F : 0.94F;
         float var23 = Math.max(var21 * var22, var18 * 0.68F);
         float var24 = Math.max(var21 * var22, var19 * 0.68F);
         float var25 = Math.max(var21 * var22 * 0.95F, var20 * 0.68F);
         drawAxisVoxelBox(var0, var1, var2, var3, var15, var16, var17, var23, var24, var25);
      }

   }

   private static void drawCurvedVoxelRib(class_4588 var0, class_4587.class_4665 var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, float var12, float var13, float var14, int var15) {
      float var16 = var4;
      float var17 = var5;
      float var18 = var6;

      for(int var19 = 1; var19 <= var15; ++var19) {
         float var20 = (float)var19 / (float)var15;
         float var21 = 1.0F - var20;
         float var22 = var21 * var21 * var4 + 2.0F * var21 * var20 * var7 + var20 * var20 * var10;
         float var23 = var21 * var21 * var5 + 2.0F * var21 * var20 * var8 + var20 * var20 * var11;
         float var24 = var21 * var21 * var6 + 2.0F * var21 * var20 * var9 + var20 * var20 * var12;
         float var25 = (var16 + var22) * 0.5F;
         float var26 = (var17 + var23) * 0.5F;
         float var27 = (var18 + var24) * 0.5F;
         float var28 = Math.abs(var22 - var16);
         float var29 = Math.abs(var23 - var17);
         float var30 = Math.abs(var24 - var18);
         float var31 = ((float)var19 - 0.5F) / (float)var15;
         float var32 = var13 + (var14 - var13) * var31;
         float var33 = var19 % 2 == 0 ? 0.94F : 1.06F;
         float var34 = Math.max(var32 * var33, var28 * 0.66F);
         float var35 = Math.max(var32 * var33, var29 * 0.66F);
         float var36 = Math.max(var32 * var33 * 0.92F, var30 * 0.66F);
         drawAxisVoxelBox(var0, var1, var2, var3, var25, var26, var27, var34, var35, var36);
         var16 = var22;
         var17 = var23;
         var18 = var24;
      }

   }

   private static void drawDorsalVoxelSpike(class_4588 var0, class_4587.class_4665 var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8) {
      drawAxisVoxelBox(var0, var1, var2, var3, var4 - var7 * 0.35F, var5 - var8 * 0.35F, var6, 0.022F, var8 * 0.4F, 0.02F);
      drawAxisVoxelBox(var0, var1, var2, var3, var4 - var7 * 0.85F, var5 - var8 * 0.8F, var6 + 0.008F, 0.011F, var8 * 0.28F, 0.011F);
   }

   private static void drawAxisVoxelBox(class_4588 var0, class_4587.class_4665 var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      float var10 = var4 - var7;
      float var11 = var4 + var7;
      float var12 = var5 - var8;
      float var13 = var5 + var8;
      float var14 = var6 - var9;
      float var15 = var6 + var9;
      float var16 = 0.02F;
      float var17 = 0.23F;
      float var18 = 0.04F;
      float var19 = 0.94F;
      int var20 = scaleRgb(var3, 1.0F);
      int var21 = scaleRgb(var3, 0.86F);
      int var22 = scaleRgb(var3, 0.72F);
      int var23 = scaleRgb(var3, 0.56F);
      emitQuad(var0, var1, var2, var20, var10, var12, var14, var11, var12, var14, var11, var12, var15, var10, var12, var15, var16, var18, var17, var19, 0.0F, -1.0F, 0.0F);
      emitQuad(var0, var1, var2, var23, var10, var13, var15, var11, var13, var15, var11, var13, var14, var10, var13, var14, var16, var18, var17, var19, 0.0F, 1.0F, 0.0F);
      emitQuad(var0, var1, var2, var21, var10, var13, var14, var11, var13, var14, var11, var12, var14, var10, var12, var14, var16, var18, var17, var19, 0.0F, 0.0F, -1.0F);
      emitQuad(var0, var1, var2, var21, var11, var13, var15, var10, var13, var15, var10, var12, var15, var11, var12, var15, var16, var18, var17, var19, 0.0F, 0.0F, 1.0F);
      emitQuad(var0, var1, var2, var22, var10, var13, var15, var10, var13, var14, var10, var12, var14, var10, var12, var15, var16, var18, var17, var19, -1.0F, 0.0F, 0.0F);
      emitQuad(var0, var1, var2, var22, var11, var13, var14, var11, var13, var15, var11, var12, var15, var11, var12, var14, var16, var18, var17, var19, 1.0F, 0.0F, 0.0F);
   }

   private static void emitFoldedMembraneBay(class_4588 var0, class_4587.class_4665 var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, float var12, float var13, float var14, float var15, float var16, float var17, float var18, float var19, float var20) {
      float var21 = (var4 + var7) * 0.5F;
      float var22 = (var5 + var8) * 0.5F;
      float var23 = (var6 + var9) * 0.5F;
      float var24 = (var13 + var10) * 0.5F;
      float var25 = (var14 + var11) * 0.5F;
      float var26 = (var15 + var12) * 0.5F + var20 * 0.65F;
      float var27 = (var4 + var13) * 0.5F;
      float var28 = (var5 + var14) * 0.5F;
      float var29 = (var6 + var15) * 0.5F;
      float var30 = (var7 + var10) * 0.5F;
      float var31 = (var8 + var11) * 0.5F;
      float var32 = (var9 + var12) * 0.5F;
      float var33 = (var4 + var7 + var10 + var13) * 0.25F;
      float var34 = (var5 + var8 + var11 + var14) * 0.25F;
      float var35 = (var6 + var9 + var12 + var15) * 0.25F + var20;
      float var36 = (var16 + var17) * 0.5F;
      float var37 = (var18 + var19) * 0.5F;
      emitMembraneDouble(var0, var1, var2, var3, var4, var5, var6, var21, var22, var23, var33, var34, var35, var27, var28, var29, var16, var36, var18, var37);
      emitMembraneDouble(var0, var1, var2, var3, var21, var22, var23, var7, var8, var9, var30, var31, var32, var33, var34, var35, var36, var17, var18, var37);
      emitMembraneDouble(var0, var1, var2, var3, var27, var28, var29, var33, var34, var35, var24, var25, var26, var13, var14, var15, var16, var36, var37, var19);
      emitMembraneDouble(var0, var1, var2, var3, var33, var34, var35, var30, var31, var32, var10, var11, var12, var24, var25, var26, var36, var17, var37, var19);
   }

   private static void emitMembraneDouble(class_4588 var0, class_4587.class_4665 var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, float var12, float var13, float var14, float var15, float var16, float var17, float var18, float var19) {
      float var20 = var7 - var4;
      float var21 = var8 - var5;
      float var22 = var9 - var6;
      float var23 = var13 - var4;
      float var24 = var14 - var5;
      float var25 = var15 - var6;
      float var26 = var21 * var25 - var22 * var24;
      float var27 = var22 * var23 - var20 * var25;
      float var28 = var20 * var24 - var21 * var23;
      float var29 = (float)Math.sqrt((double)(var26 * var26 + var27 * var27 + var28 * var28));
      if (var29 > 1.0E-5F) {
         var26 /= var29;
         var27 /= var29;
         var28 /= var29;
      } else {
         var26 = 0.0F;
         var27 = 0.0F;
         var28 = 1.0F;
      }

      vert(var0, var1, var4, var5, var6, var3, var16, var18, var2, var26, var27, var28);
      vert(var0, var1, var7, var8, var9, var3, var17, var18, var2, var26, var27, var28);
      vert(var0, var1, var10, var11, var12, var3, var17, var19, var2, var26, var27, var28);
      vert(var0, var1, var13, var14, var15, var3, var16, var19, var2, var26, var27, var28);
      vert(var0, var1, var13, var14, var15, var3, var16, var19, var2, -var26, -var27, -var28);
      vert(var0, var1, var10, var11, var12, var3, var17, var19, var2, -var26, -var27, -var28);
      vert(var0, var1, var7, var8, var9, var3, var17, var18, var2, -var26, -var27, -var28);
      vert(var0, var1, var4, var5, var6, var3, var16, var18, var2, -var26, -var27, -var28);
   }

   private static void emitQuad(class_4588 var0, class_4587.class_4665 var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, float var12, float var13, float var14, float var15, float var16, float var17, float var18, float var19, float var20, float var21, float var22) {
      vert(var0, var1, var4, var5, var6, var3, var16, var17, var2, var20, var21, var22);
      vert(var0, var1, var7, var8, var9, var3, var18, var17, var2, var20, var21, var22);
      vert(var0, var1, var10, var11, var12, var3, var18, var19, var2, var20, var21, var22);
      vert(var0, var1, var13, var14, var15, var3, var16, var19, var2, var20, var21, var22);
   }

   private static void vert(class_4588 var0, class_4587.class_4665 var1, float var2, float var3, float var4, int var5, float var6, float var7, int var8, float var9, float var10, float var11) {
      var0.method_56824(var1, var2, var3, var4).method_39415(var5).method_22913(var6, var7).method_22922(0).method_60803(var8).method_60831(var1, var9, var10, var11);
   }

   private static int scaleRgb(int var0, float var1) {
      int var2 = var0 >>> 24 & 255;
      int var3 = Math.min(255, Math.max(0, Math.round((float)(var0 >>> 16 & 255) * var1)));
      int var4 = Math.min(255, Math.max(0, Math.round((float)(var0 >>> 8 & 255) * var1)));
      int var5 = Math.min(255, Math.max(0, Math.round((float)(var0 & 255) * var1)));
      return var2 << 24 | var3 << 16 | var4 << 8 | var5;
   }
}
