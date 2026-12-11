package Dev.lyricszymu.streambridge.pipeline;

public enum PlatformRoleKind {
   HOST("HOST", 5, -11930),
   MOD("MOD", 4, -13058568),
   DONOR("DONOR", 3, -680437),
   VIP("VIP", 2, -4160260),
   SUB("SUB", 1, -13315175),
   VIEWER("", 0, -1906448);

   public final String badgeText;
   public final int priority;
   public final int colorArgb;

   private PlatformRoleKind(String var3, int var4, int var5) {
      this.badgeText = var3;
      this.priority = var4;
      this.colorArgb = var5;
   }

   public boolean isHighlighted() {
      return this != VIEWER;
   }

   // $FF: synthetic method
   private static PlatformRoleKind[] $values() {
      return new PlatformRoleKind[]{HOST, MOD, DONOR, VIP, SUB, VIEWER};
   }
}
