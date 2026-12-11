package net.sourceforge.jaad.aac.syntax;

import java.util.AbstractList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.IntFunction;
import net.sourceforge.jaad.aac.DecoderConfig;
import net.sourceforge.jaad.util.Utils;

public interface Element {
   static Type readType(BitStream in) {
      return Element.Type.get(in.readBits(3));
   }

   InstanceTag getElementInstanceTag();

   void decode(BitStream var1);

   static <T extends InstanceTag> List<T> createTagList(final int count, final IntFunction<T> newTag) {
      List<T> tags = new AbstractList<T>() {
         public int size() {
            return count;
         }

         public T get(int index) {
            return (T)((InstanceTag)newTag.apply(index));
         }
      };
      return Utils.<T>listCopyOf(tags);
   }

   static Map<Type, IntFunction<InstanceTag>> tagFactory() {
      Map<Type, IntFunction<InstanceTag>> types = new EnumMap(Type.class);
      List var10002 = PCE.TAGS;
      types.put(Element.Type.PCE, var10002::get);
      var10002 = SCE.TAGS;
      types.put(Element.Type.SCE, var10002::get);
      var10002 = CPE.TAGS;
      types.put(Element.Type.CPE, var10002::get);
      var10002 = LFE.TAGS;
      types.put(Element.Type.LFE, var10002::get);
      var10002 = CCE.TAGS;
      types.put(Element.Type.CCE, var10002::get);
      var10002 = DSE.TAGS;
      types.put(Element.Type.DSE, var10002::get);
      return types;
   }

   public static enum Type {
      SCE,
      CPE,
      CCE,
      LFE,
      DSE,
      PCE,
      FIL,
      END;

      public static final List<Type> VALUES = Utils.<Type>listOf(values());

      public static Type get(int i) {
         return (Type)VALUES.get(i);
      }
   }

   public abstract static class InstanceTag {
      protected final int id;
      transient String toString;

      protected InstanceTag(int id) {
         this.id = id;
      }

      public int getId() {
         return this.id;
      }

      public abstract Type getType();

      public abstract Element newElement(DecoderConfig var1);

      public int hashCode() {
         return this.getType().ordinal() + 8 * this.id;
      }

      public boolean equals(Object obj) {
         return this.getClass().equals(obj.getClass()) && this.equalsTag((InstanceTag)obj);
      }

      boolean equalsTag(InstanceTag other) {
         return this.id == other.id && Objects.equals(this.getId(), other.getId());
      }

      public String toString() {
         if (this.toString == null) {
            this.toString = String.format("%s:[%d]", this.getType().name(), this.id);
         }

         return this.toString;
      }
   }
}
