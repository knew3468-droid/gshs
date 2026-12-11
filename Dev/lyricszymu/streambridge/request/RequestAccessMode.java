package Dev.lyricszymu.streambridge.request;

import Dev.lyricszymu.streambridge.pipeline.PlatformRoleKind;

public enum RequestAccessMode {
   ALL("Semua Penonton"),
   SUB_AND_VIP("Khusus Follower"),
   DONOR_ONLY("Khusus Gifter / Donatur");

   public final String label;

   private RequestAccessMode(String var3) {
      this.label = var3;
   }

   public boolean isAllowed(PlatformRoleKind var1, double var2) {
      return this.isAllowed(var1, var2, false, false);
   }

   public boolean isAllowed(PlatformRoleKind var1, double var2, boolean var4, boolean var5) {
      if (var1 != PlatformRoleKind.HOST && var1 != PlatformRoleKind.MOD) {
         boolean var10000;
         switch (this.ordinal()) {
            case 0 -> var10000 = true;
            case 1 -> var10000 = var1 == PlatformRoleKind.SUB || var1 == PlatformRoleKind.VIP || var1 == PlatformRoleKind.DONOR || var4 || var5 || var2 > (double)0.0F;
            case 2 -> var10000 = var1 == PlatformRoleKind.DONOR || var5 || var2 > (double)0.0F;
            default -> throw new MatchException((String)null, (Throwable)null);
         }

         return var10000;
      } else {
         return true;
      }
   }

   public RequestAccessMode next() {
      RequestAccessMode[] var1 = values();
      return var1[(this.ordinal() + 1) % var1.length];
   }

   // $FF: synthetic method
   private static RequestAccessMode[] $values() {
      return new RequestAccessMode[]{ALL, SUB_AND_VIP, DONOR_ONLY};
   }
}
