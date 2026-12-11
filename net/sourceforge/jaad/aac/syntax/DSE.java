package net.sourceforge.jaad.aac.syntax;

import java.util.List;
import net.sourceforge.jaad.aac.DecoderConfig;

class DSE implements Element {
   public static final Element.Type TYPE;
   public static final List<Tag> TAGS;
   private final Tag tag;
   private byte[] dataStreamBytes;

   public Tag getElementInstanceTag() {
      return this.tag;
   }

   public DSE(DecoderConfig config, Tag tag) {
      this.tag = tag;
   }

   public void decode(BitStream in) {
      boolean byteAlign = in.readBool();
      int count = in.readBits(8);
      if (count == 255) {
         count += in.readBits(8);
      }

      if (byteAlign) {
         in.byteAlign();
      }

      this.dataStreamBytes = new byte[count];

      for(int i = 0; i < count; ++i) {
         this.dataStreamBytes[i] = (byte)in.readBits(8);
      }

   }

   static {
      TYPE = Element.Type.DSE;
      TAGS = Element.<Tag>createTagList(32, Tag::new);
   }

   static class Tag extends Element.InstanceTag {
      protected Tag(int id) {
         super(id);
      }

      public Element.Type getType() {
         return DSE.TYPE;
      }

      public Element newElement(DecoderConfig config) {
         return new DSE(config, this);
      }
   }
}
