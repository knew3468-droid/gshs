package Dev.lyricszymu.media;

import Dev.lyricszymu.config.LZConfig;
import java.util.Locale;

public final class SmtcBackend implements MediaBackend {
   private static final boolean IS_WINDOWS;
   private MediaBackend active;
   private WinSmtcBackend win;
   private MobileBridgeBackend mobile;

   private MediaBackend delegate() {
      if (IS_WINDOWS) {
         if (this.win == null) {
            this.win = new WinSmtcBackend();
         }

         if (this.win.available()) {
            this.active = this.win;
            return this.win;
         }
      }

      if (this.mobile == null) {
         this.mobile = new MobileBridgeBackend();
      }

      this.active = this.mobile;
      return this.mobile;
   }

   public boolean available() {
      return this.delegate().available();
   }

   public Track poll(LZConfig.Source var1) throws Exception {
      MediaBackend var2 = this.delegate();
      Track var3 = var2.poll(var1);
      if (IS_WINDOWS && var2 == this.win && !this.win.available()) {
         if (this.mobile == null) {
            this.mobile = new MobileBridgeBackend();
         }

         this.active = this.mobile;
         return this.mobile.poll(var1);
      } else {
         return var3;
      }
   }

   public byte[] cover() {
      return this.delegate().cover();
   }

   public void playPause() {
      this.delegate().playPause();
   }

   public void next() {
      this.delegate().next();
   }

   public void previous() {
      this.delegate().previous();
   }

   public int repeatMode() {
      return this.delegate().repeatMode();
   }

   public void setRepeat(int var1) {
      this.delegate().setRepeat(var1);
   }

   public void seek(long var1) {
      this.delegate().seek(var1);
   }

   public String statusKey() {
      return this.active != null ? this.active.statusKey() : this.delegate().statusKey();
   }

   public void close() {
      if (this.win != null) {
         this.win.close();
      }

      if (this.mobile != null) {
         this.mobile.close();
      }

   }

   static {
      IS_WINDOWS = System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win");
   }
}
