package net.sourceforge.jaad.aac.ps;

public class ICCData extends ICData<ICCMode> {
   ICCMode mode() {
      return this.mode == null ? this.mode(1) : (ICCMode)this.mode;
   }

   protected ICCMode mode(int id) {
      return ICCMode.mode(id);
   }
}
