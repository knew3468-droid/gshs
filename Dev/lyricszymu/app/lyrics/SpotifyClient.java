package Dev.lyricszymu.app.lyrics;

import Dev.lyricszymu.app.Core;
import Dev.lyricszymu.app.config.Config;
import Dev.lyricszymu.app.hud.Island;
import Dev.lyricszymu.app.sky.SkyPreset;
import Dev.lyricszymu.app.util.Fx;
import Dev.lyricszymu.config.ConfigManager;
import Dev.lyricszymu.lyrics.Lyrics;
import Dev.lyricszymu.media.MediaManager;
import Dev.lyricszymu.media.SpotifyWeb;
import Dev.lyricszymu.media.Track;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;

public final class SpotifyClient {
   public static final int PORT = 8789;
   public static final String REDIRECT = "http://127.0.0.1:8789/callback";
   public static final String DASHBOARD = "https://developer.spotify.com/dashboard";
   private static volatile NowPlaying now;
   private static final Deque<Played> HISTORY;
   private static Lyrics shownLyrics;
   private static boolean shownCaps;
   private static List<NowPlaying.Line> lines;
   private static long coverSeq;
   private static String lastKey;

   private SpotifyClient() {
   }

   public static void init() {
      ClientLifecycleEvents.CLIENT_STARTED.register((ClientLifecycleEvents.ClientStarted)(client) -> MediaManager.get().start());
      Config c = Core.cfg();
      if (c.spotifyClientId != null && !c.spotifyClientId.isBlank() && SpotifyWeb.clientId().isEmpty()) {
         SpotifyWeb.setClientId(c.spotifyClientId);
      }

      if ((c.spotifyClientId == null || c.spotifyClientId.isBlank()) && !SpotifyWeb.clientId().isEmpty()) {
         c.spotifyClientId = SpotifyWeb.clientId();
         if (SpotifyWeb.connected()) {
            c.spotifyMode = 1;
         }

         Core.saveConfig();
      }

   }

   public static void tick() {
      MediaManager mm = MediaManager.get();
      Track t = mm.track();
      if (t != null && !t.isEmpty()) {
         Lyrics l = mm.lyrics();
         boolean caps = ConfigManager.get().allCaps;
         if (l != shownLyrics || caps != shownCaps) {
            shownLyrics = l;
            shownCaps = caps;
            lines = lines(l);
         }

         NowPlaying.LyricsState var10000;
         switch (mm.lyricsState()) {
            case SEARCHING -> var10000 = NowPlaying.LyricsState.LOADING;
            case FOUND -> var10000 = lines.isEmpty() ? NowPlaying.LyricsState.NOT_FOUND : NowPlaying.LyricsState.SYNCED;
            case NOT_FOUND -> var10000 = NowPlaying.LyricsState.NOT_FOUND;
            default -> var10000 = NowPlaying.LyricsState.NONE;
         }

         NowPlaying.LyricsState st = var10000;
         String key = t.key();
         long pos = Math.max(0L, mm.position());
         now = new NowPlaying(key, t.title, t.artist, t.durationMs, t.playing, pos, System.currentTimeMillis(), lines, st);
         if (!key.equals(lastKey)) {
            lastKey = key;
            remember(t.title, t.artist);
            Config cf = Core.cfg();
            if (cf.skyShuffle && cf.sky >= 0) {
               SkyPreset.shuffle();
            }
         }

      } else {
         now = NowPlaying.EMPTY;
         lastKey = "";
      }
   }

   public static List<NowPlaying.Line> lines(Lyrics l) {
      if (l != null && !l.lines.isEmpty()) {
         List<NowPlaying.Line> out = new ArrayList();

         for(Lyrics.Line line : l.lines) {
            int n = line.words.size();
            String[] words = new String[n];
            long[] times = new long[n];

            for(int i = 0; i < n; ++i) {
               words[i] = Lyrics.show(((Lyrics.Word)line.words.get(i)).text);
               times[i] = ((Lyrics.Word)line.words.get(i)).start;
            }

            out.add(new NowPlaying.Line(line.start, Lyrics.show(line.text), words, n > 0 ? times : null));
         }

         return Collections.unmodifiableList(out);
      } else {
         return List.of();
      }
   }

   private static void remember(String title, String artist) {
      synchronized(HISTORY) {
         HISTORY.removeIf((p) -> p.title().equals(title) && p.artist().equals(artist));
         HISTORY.addFirst(new Played(title, artist, System.currentTimeMillis()));

         while(HISTORY.size() > 30) {
            HISTORY.removeLast();
         }

      }
   }

   public static List<Played> history() {
      synchronized(HISTORY) {
         return new ArrayList(HISTORY);
      }
   }

   public static NowPlaying now() {
      return now;
   }

   public static Status status() {
      Status var10000;
      switch (SpotifyWeb.state()) {
         case "on" -> var10000 = SpotifyClient.Status.CONNECTED;
         case "waiting" -> var10000 = SpotifyClient.Status.WAITING_LOGIN;
         case "error" -> var10000 = SpotifyClient.Status.ERROR;
         default -> var10000 = SpotifyWeb.clientId().isBlank() ? SpotifyClient.Status.NOT_CONFIGURED : SpotifyClient.Status.DISCONNECTED;
      }

      return var10000;
   }

   public static String lastError() {
      return SpotifyWeb.error();
   }

   public static void login() {
      SpotifyWeb.setClientId(Core.cfg().spotifyClientId);
      SpotifyWeb.login();
   }

   public static void logout() {
      SpotifyWeb.disconnect();
   }

   public static boolean autoMode() {
      return Core.cfg().spotifyMode == 0;
   }

   public static void setMode(int mode) {
      Core.cfg().spotifyMode = mode == 1 ? 1 : 0;
      Core.saveConfig();
   }

   public static void restartDemo() {
   }

   public static void syncHere() {
      NowPlaying np = now();
      Config c = Core.cfg();
      if (np.hasTrack() && !np.lines.isEmpty()) {
         long raw = np.progressNow(0);
         long cur = raw + (long)c.lyricsOffsetMs;
         long best = Long.MAX_VALUE;
         long bestT = 0L;

         for(NowPlaying.Line l : np.lines) {
            if (!l.text().isBlank()) {
               long d = Math.abs(l.timeMs() - cur);
               if (d < best) {
                  best = d;
                  bestT = l.timeMs();
               }
            }
         }

         c.lyricsOffsetMs = (int)Math.max(-5000L, Math.min(5000L, bestT - raw));
         Core.saveConfig();
         Object[] var10001 = new Object[1];
         String var10004 = c.lyricsOffsetMs > 0 ? "+" : "";
         var10001[0] = var10004 + c.lyricsOffsetMs;
         Island.notify(Fx.t("lyricszymu.media.synced", var10001), true);
      } else {
         Island.notify(Fx.t("lyricszymu.media.nolyrics"), false);
      }

   }

   public static void control(Cmd cmd) {
      MediaManager mm = MediaManager.get();
      switch (cmd.ordinal()) {
         case 0 -> mm.next();
         case 1 -> mm.previous();
         case 2 -> mm.playPause();
      }

   }

   static {
      now = NowPlaying.EMPTY;
      HISTORY = new ArrayDeque();
      lines = List.of();
      coverSeq = -1L;
      lastKey = "";
   }

   public static enum Cmd {
      NEXT,
      PREVIOUS,
      PLAYPAUSE;

      // $FF: synthetic method
      private static Cmd[] $values() {
         return new Cmd[]{NEXT, PREVIOUS, PLAYPAUSE};
      }
   }

   public static record Played(String title, String artist, long at) {
   }

   public static enum Status {
      NOT_CONFIGURED,
      DISCONNECTED,
      WAITING_LOGIN,
      CONNECTED,
      ERROR;

      // $FF: synthetic method
      private static Status[] $values() {
         return new Status[]{NOT_CONFIGURED, DISCONNECTED, WAITING_LOGIN, CONNECTED, ERROR};
      }
   }
}
