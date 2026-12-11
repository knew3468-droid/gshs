package net.sourceforge.jaad.aac.syntax;

import java.util.List;
import net.sourceforge.jaad.aac.DecoderConfig;
import net.sourceforge.jaad.aac.sbr.SBR;

class LFE extends SCE {
   public static final Element.Type TYPE;
   public static final List<Tag> TAGS;

   LFE(DecoderConfig config, Tag tag) {
      super(config, tag);
   }

   protected SBR openSBR() {
      return null;
   }

   public boolean isChannelPair() {
      return false;
   }

   public boolean isLFE() {
      return true;
   }

   static {
      TYPE = Element.Type.LFE;
      TAGS = Element.<Tag>createTagList(16, Tag::new);
   }

   static class Tag extends SCE.Tag {
      protected Tag(int id) {
         super(id);
      }

      public boolean isChannelPair() {
         return false;
      }

      public Element.Type getType() {
         return LFE.TYPE;
      }

      public ChannelElement newElement(DecoderConfig config) {
         return new LFE(config, this);
      }
   }
}
