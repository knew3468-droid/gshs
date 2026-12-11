package net.sourceforge.jaad.aac.ps;

public interface Filter {
   float SIN_75 = sind(75.0F);
   float SIN_675 = sind(67.5F);
   float SIN_60 = sind(60.0F);
   float SIN_30 = 0.5F;
   float SIN_45 = sqrt(0.5F);
   float SIN_15 = sind(15.0F);
   float S2P = (float)Math.sqrt((double)(1.0F + SIN_45));
   float S2M = (float)Math.sqrt((double)(1.0F - SIN_45));

   static float sind(float deg) {
      return (float)Math.sin(Math.toRadians((double)deg));
   }

   static float sqrt(float x) {
      return (float)Math.sqrt(Math.toRadians((double)x));
   }

   int filter(int var1, float[][] var2, float[][][] var3);

   int resolution();
}
