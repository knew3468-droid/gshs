package net.sourceforge.jaad.aac.syntax;

import java.util.List;
import java.util.function.Consumer;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.sourceforge.jaad.aac.DecoderConfig;
import net.sourceforge.jaad.aac.filterbank.FilterBank;
import net.sourceforge.jaad.aac.sbr.SBR;
import net.sourceforge.jaad.aac.sbr.SBR1;

class SCE extends ChannelElement {
   static final Logger LOGGER = Logger.getLogger("jaad.SCE");
   public static final Element.Type TYPE;
   public static final List<Tag> TAGS;
   private final ICStream ics;

   SCE(DecoderConfig config, Tag tag) {
      super(config, tag);
      this.ics = new ICStream(config);
   }

   protected SBR openSBR() {
      return new SBR1(this.config);
   }

   public void decode(BitStream in) {
      super.decode(in);
      this.ics.decode(in, false, this.config);
   }

   public ICStream getICStream() {
      return this.ics;
   }

   public boolean isChannelPair() {
      return false;
   }

   public boolean isStereo() {
      return this.sbr != null && this.config.isSBREnabled();
   }

   public void process(FilterBank filterBank, List<CCE> cces, Consumer<float[]> target) {
      float[] iqData = this.ics.getInvQuantData();
      float[] dataL = this.getDataL();
      this.ics.processICP();
      this.ics.processLTP(filterBank);
      this.processDependentCoupling(cces, 0, iqData, (float[])null);
      this.ics.processTNS();
      this.processDependentCoupling(cces, 1, iqData, (float[])null);
      this.ics.process(dataL, filterBank);
      this.ics.updateLTP(dataL);
      this.processIndependentCoupling(cces, dataL, (float[])null);
      this.ics.processGainControl();
      target.accept(dataL);
      if (this.isSBRPresent() && this.config.isSBREnabled()) {
         if (dataL.length != this.config.getSampleLength()) {
            LOGGER.log(Level.WARNING, "SBR data present, but buffer has normal size!");
         }

         float[] dataR = this.getDataR();
         this.getSBR().process(dataL, dataR);
         target.accept(dataR);
      } else if (dataL.length != this.config.getFrameLength()) {
         SBR.upsample(dataL);
      }

   }

   static {
      TYPE = Element.Type.SCE;
      TAGS = Element.<Tag>createTagList(16, Tag::new);
   }

   static class Tag extends ChannelElement.ChannelTag {
      protected Tag(int id) {
         super(id);
      }

      public boolean isChannelPair() {
         return false;
      }

      public Element.Type getType() {
         return SCE.TYPE;
      }

      public ChannelElement newElement(DecoderConfig config) {
         return new SCE(config, this);
      }
   }
}
