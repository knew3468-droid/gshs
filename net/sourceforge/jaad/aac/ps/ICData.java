package net.sourceforge.jaad.aac.ps;

import net.sourceforge.jaad.aac.syntax.BitStream;

public abstract class ICData<Mode extends ICMode> extends EnvData<Mode> {
   ICData() {
      super(34);
   }

   FBType fbType() {
      return this.mode == null ? null : ((ICMode)this.mode).fbType();
   }

   Mode readMode(BitStream ld) {
      boolean enabled = ld.readBool();
      if (enabled) {
         int id = ld.readBits(3);
         this.mode = (Mode)this.mode(id);
      } else {
         this.mode = null;
      }

      return this.mode;
   }
}
