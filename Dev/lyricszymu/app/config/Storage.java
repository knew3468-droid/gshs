package Dev.lyricszymu.app.config;

import Dev.lyricszymu.app.Core;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.function.Supplier;
import net.fabricmc.loader.api.FabricLoader;

public final class Storage {
   private static final Gson GSON = (new GsonBuilder()).setPrettyPrinting().disableHtmlEscaping().create();

   private Storage() {
   }

   public static Path dir() {
      return FabricLoader.getInstance().getConfigDir().resolve("lyricszymu");
   }

   public static void migrateFromAuction() {
   }

   public static <T> T load(String file, Type type, Supplier<T> fallback) {
      Path p = dir().resolve(file);
      if (!Files.exists(p, new LinkOption[0])) {
         return (T)fallback.get();
      } else {
         try {
            Reader r = Files.newBufferedReader(p, StandardCharsets.UTF_8);

            Object var6;
            try {
               T t = (T)GSON.fromJson(r, type);
               var6 = t != null ? t : fallback.get();
            } catch (Throwable var91) {
               if (r != null) {
                  try {
                     r.close();
                  } catch (Throwable var8) {
                     var91.addSuppressed(var8);
                  }
               }

               throw var91;
            }

            if (r != null) {
               r.close();
            }

            return (T)var6;
         } catch (Exception var9) {
            Core.LOG.warn("Konnte {} nicht laden, nutze Standardwerte", file, var9);
            return (T)fallback.get();
         }
      }
   }

   public static void save(String file, Object data) {
      try {
         Files.createDirectories(dir());
         Path p = dir().resolve(file);
         Path tmp = dir().resolve(file + ".tmp");
         Writer w = Files.newBufferedWriter(tmp, StandardCharsets.UTF_8);

         try {
            GSON.toJson(data, w);
         } catch (Throwable var8) {
            if (w != null) {
               try {
                  w.close();
               } catch (Throwable var7) {
                  var8.addSuppressed(var7);
               }
            }

            throw var8;
         }

         if (w != null) {
            w.close();
         }

         Files.move(tmp, p, StandardCopyOption.REPLACE_EXISTING);
      } catch (Exception var9) {
         Core.LOG.warn("Konnte {} nicht speichern", file, var9);
      }

   }
}
