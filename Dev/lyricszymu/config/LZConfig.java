package Dev.lyricszymu.config;

import Dev.lyricszymu.gui.theme.UiTheme;
import Dev.lyricszymu.streambridge.request.RequestAccessMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LZConfig {
   public int configVersion = 25;
   public boolean enabled = true;
   public boolean uiSounds = true;
   public float uiVolume = 0.6F;
   public int soundStyle = 0;
   public UiTheme uiTheme;
   public String reGlassTintHex;
   public float reGlassAlpha;
   public String reGlassAccentHex;
   public float reGlassAccentAlpha;
   public boolean reGlassSyncAccent;
   public boolean enableGlobalVanillaTheme;
   public CodeLyricsBgMode codeLyricsBg;
   public boolean ambientSplitMode;
   public boolean foxTailVisualizer;
   public boolean songChime;
   public Source source;
   public int syncOffsetMs;
   public int lyricOffsetMs;
   public Map<String, Integer> songOffsets;
   public boolean autoCacheAudio;
   public int autoCacheMaxMb;
   public boolean showLyrics;
   public boolean lyricsOn;
   public LyricsStyle lyricsStyle;
   public boolean world3dFollowCamera;
   public boolean modernFollowCamera;
   public WorldLyricLayout world3dLayout;
   public WorldLyricColorMode world3dColorMode;
   public WorldLyricNeonColor world3dNeonColor;
   public WorldLyricExitMode world3dExitMode;
   public boolean world3dFoxWisps;
   public KineticDimension kineticDimension;
   public KineticDimension collagePopDimension;
   public KineticDimension stickerPulseDimension;
   public KineticColorMode kineticColorMode;
   public WorldLyricNeonColor kineticNeonColor;
   public boolean sparkleDriftThemeAccent;
   public boolean skyWords;
   public int airMode;
   public boolean followView;
   public boolean viewLock;
   public boolean showUnderground;
   public boolean musicNotes;
   public boolean randomPosition;
   public boolean sentenceMode;
   public boolean allCaps;
   public boolean skyFollow;
   public float floatHeight;
   public int skyColor;
   public int plainSkyColor;
   public int customTop;
   public int customHorizon;
   public int customAurora1;
   public int customAurora2;
   public boolean customAurora;
   public boolean customStars;
   public boolean customMoon;
   public boolean customShooting;
   public int customWeather;
   public boolean weatherRain;
   public boolean weatherSnow;
   public boolean weatherEmbers;
   public float lyricsScale;
   public float lyricsDistance;
   public float skyDistance;
   public int textShadow;
   public int shadowColor;
   public boolean varySizes;
   public boolean arcLayout;
   public int maxLines;
   public String font;
   public TextStyle textStyle;
   public String theme;
   public boolean customTheme;
   public int singleColor;
   public int customMain;
   public int customA;
   public int customB;
   public boolean twoColor;
   public float twoColorStrength;
   public int twoColorColor;
   public boolean glow;
   public float glowIntensity;
   public int glowColor;
   public boolean autoPerf;
   public boolean ultraPerf;
   public int targetFps;
   public int quality;
   public int profile;
   public boolean fpsBoost;
   public String boostBefore;
   public boolean fxSkyColor;
   public boolean fxWeather;
   public boolean fxAurora;
   public boolean fxStars;
   public String lastSky;
   public float textOpacity;
   public EnterAnim enterAnim;
   public ExitAnim exitAnim;
   public float animSpeed;
   public boolean beatGlow;
   public boolean stars;
   public float starDensity;
   public boolean motes;
   public float moteDensity;
   public boolean streaks;
   public String skyPreset;
   public int accentColor;
   public int barColor;
   public int starColor;
   public int moteColor;
   public int streakColor;
   public float streakDensity;
   public boolean showTopBar;
   public boolean showTopbarIsland;
   public boolean chroma;
   public boolean skyAlways;
   public int chromaColor;
   public boolean customHotbar;
   public int hotbarColor;
   public int hotbarBarColor;
   public boolean hudKeys;
   public boolean hudCps;
   public boolean hudPlayer;
   public boolean hudPlayerLyrics;
   public float keysX;
   public float keysY;
   public float cpsX;
   public float cpsY;
   public float playerX;
   public float playerY;
   public float keysScale;
   public float cpsScale;
   public float playerScale;
   public boolean extraHudEnabled;
   public boolean extraHudCoordsEnabled;
   public boolean extraHudHeldItemEnabled;
   public boolean extraHudPlayerStatusEnabled;
   public boolean extraHudPlayerAvatarEnabled;
   public boolean extraHudXpBarEnabled;
   public boolean extraHudHideVanillaStatus;
   public boolean extraHudArmorEnabled;
   public float extraHudX;
   public float extraHudY;
   public float extraHudStatusX;
   public float extraHudStatusY;
   public float extraHudArmorX;
   public float extraHudArmorY;
   public float extraHudScale;
   public boolean lzCornerBadge;
   public LzBadgeCorner lzBadgeCorner;
   public boolean zymuHubMorphAnim;
   public float lzBadgeX;
   public float lzBadgeY;
   public int hudColorMode;
   public boolean hudRound;
   public UiFrameTheme extraHubUiFrame;
   public String cosmetic;
   public String[] cosmeticMore;
   public boolean wingsEnabled;
   public TopBarStyle topBarStyle;
   public TopBarShape topBarShape;
   public boolean clock;
   public boolean ping;
   public boolean fps;
   public String topBarFont;
   public float topBarScale;
   public float topBarX;
   public float topBarY;
   public float screenLyricsX;
   public float screenLyricsY;
   public boolean showOnlyWhenPlaying;
   public boolean hideWhenStopped;
   public boolean dimWhenIdle;
   public boolean mediaKeys;
   public boolean hideInScreenshots;
   public Map<String, String> profiles;
   public boolean streamBridgeEnabled;
   public String streamYoutubeTarget;
   public String streamTiktokTarget;
   public boolean streamTiktokLocalMode;
   public String streamTiktokUsername;
   public String streamTiktokLocalUrl;
   public String streamTiktokSignKey;
   public boolean streamSaweriaEnabled;
   public int streamSaweriaPort;
   public String streamSaweriaKey;
   public String sociaBuzzOverlayUrl;
   public boolean streamFilterBlockWholeMessage;
   public List<String> streamBanwords;
   public List<String> streamBlockedUsers;
   public List<String> requestBlacklist;
   public boolean streamBridgeActivated;
   public String zymuKey;
   public String streamBridgeLicenseKey;
   public String streamBridgeLicenseHash;
   public boolean streamRequestEnabled;
   public boolean streamRequestAutoPlay;
   public int streamRequestMaxQueue;
   public int streamRequestMaxPerUser;
   public int streamRequestUserCooldownSec;
   public int streamRequestGlobalCooldownSec;
   public RequestAccessMode streamRequestAccess;
   public String streamRequestSourcePriority;
   public boolean streamChatHud;
   public boolean streamChat3dMode;
   public StreamChatUiStyle streamChatUiStyle;
   public UiFrameTheme streamUiFrame;
   public boolean streamAlertBanner;
   public boolean streamRequesterBadge;
   public boolean streamJoinNotify;
   public int streamChatDurationSec;
   public boolean streamNotifSoundEnabled;
   public float streamNotifSoundVolume;
   public String streamCustomNotifSound;
   public boolean streamQuickToggleButton;
   public float streamHudOpacity;
   public float streamChatX;
   public float streamChatY;
   public float streamChatScale;
   public float streamAlertX;
   public float streamAlertY;
   public float streamAlertScale;
   public float streamRequesterX;
   public float streamRequesterY;
   public float streamRequesterScale;
   public boolean streamFloatingChat3dEnabled;
   public float streamFloatingChat3dScale;
   public boolean streamFollowerToastEnabled;
   public float streamFollowerX;
   public float streamFollowerY;
   public float streamFollowerScale;
   public boolean streamQueueHudEnabled;
   public float streamQueueX;
   public float streamQueueY;
   public float streamQueueScale;
   public boolean streamDeviceTickerEnabled;
   public boolean streamDeviceTickerShowFps;
   public String streamDeviceBrandOverride;
   public String streamDeviceSocOverride;
   public float streamDeviceX;
   public float streamDeviceY;
   public float streamDeviceScale;
   public boolean streamDonationGoalEnabled;
   public String streamDonationGoalTitle;
   public long streamDonationGoalTargetIdr;
   public float streamDonationX;
   public float streamDonationY;
   public float streamDonationScale;

   public LZConfig() {
      this.uiTheme = UiTheme.RE_GLASS;
      this.reGlassTintHex = "#0F172A";
      this.reGlassAlpha = 0.55F;
      this.reGlassAccentHex = "#38BDF8";
      this.reGlassAccentAlpha = 0.78F;
      this.reGlassSyncAccent = true;
      this.enableGlobalVanillaTheme = true;
      this.codeLyricsBg = LZConfig.CodeLyricsBgMode.AUTO;
      this.ambientSplitMode = true;
      this.foxTailVisualizer = false;
      this.songChime = false;
      this.source = LZConfig.Source.SPOTIFY;
      this.syncOffsetMs = 0;
      this.lyricOffsetMs = 0;
      this.songOffsets = new HashMap();
      this.autoCacheAudio = true;
      this.autoCacheMaxMb = 500;
      this.showLyrics = true;
      this.lyricsOn = true;
      this.lyricsStyle = LZConfig.LyricsStyle.FLOATING;
      this.world3dFollowCamera = true;
      this.modernFollowCamera = true;
      this.world3dLayout = LZConfig.WorldLyricLayout.STACKED;
      this.world3dColorMode = LZConfig.WorldLyricColorMode.THEME_SYNC;
      this.world3dNeonColor = LZConfig.WorldLyricNeonColor.CYAN;
      this.world3dExitMode = LZConfig.WorldLyricExitMode.DEFAULT_FADE;
      this.world3dFoxWisps = false;
      this.kineticDimension = LZConfig.KineticDimension.MODE_2D;
      this.collagePopDimension = LZConfig.KineticDimension.MODE_2D;
      this.stickerPulseDimension = LZConfig.KineticDimension.MODE_2D;
      this.kineticColorMode = LZConfig.KineticColorMode.PASTEL;
      this.kineticNeonColor = LZConfig.WorldLyricNeonColor.CYAN;
      this.sparkleDriftThemeAccent = false;
      this.skyWords = false;
      this.airMode = 0;
      this.followView = false;
      this.viewLock = false;
      this.showUnderground = false;
      this.musicNotes = true;
      this.randomPosition = true;
      this.sentenceMode = false;
      this.allCaps = true;
      this.skyFollow = true;
      this.floatHeight = 0.0F;
      this.skyColor = 0;
      this.plainSkyColor = 0;
      this.customTop = -16777216;
      this.customHorizon = -16777216;
      this.customAurora1 = -1;
      this.customAurora2 = -1;
      this.customAurora = true;
      this.customStars = false;
      this.customMoon = false;
      this.customShooting = true;
      this.customWeather = 0;
      this.weatherRain = false;
      this.weatherSnow = false;
      this.weatherEmbers = false;
      this.lyricsScale = 0.8F;
      this.lyricsDistance = 1.0F;
      this.skyDistance = 150.0F;
      this.textShadow = 1;
      this.shadowColor = 0;
      this.varySizes = true;
      this.arcLayout = true;
      this.maxLines = 1;
      this.font = "righteous";
      this.textStyle = LZConfig.TextStyle.NEON;
      this.theme = "lavender";
      this.customTheme = false;
      this.singleColor = 0;
      this.customMain = -2838729;
      this.customA = -6769;
      this.customB = -7035976;
      this.twoColor = true;
      this.twoColorStrength = 0.6F;
      this.twoColorColor = 0;
      this.glow = true;
      this.glowIntensity = 0.7F;
      this.glowColor = 0;
      this.autoPerf = true;
      this.ultraPerf = false;
      this.targetFps = 60;
      this.quality = 1;
      this.profile = 0;
      this.fpsBoost = false;
      this.boostBefore = "";
      this.fxSkyColor = true;
      this.fxWeather = true;
      this.fxAurora = true;
      this.fxStars = true;
      this.lastSky = "";
      this.textOpacity = 1.0F;
      this.enterAnim = LZConfig.EnterAnim.WORD;
      this.exitAnim = LZConfig.ExitAnim.FLOAT_UP;
      this.animSpeed = 1.0F;
      this.beatGlow = false;
      this.stars = true;
      this.starDensity = 0.6F;
      this.motes = false;
      this.moteDensity = 0.5F;
      this.streaks = true;
      this.skyPreset = "off";
      this.accentColor = 0;
      this.barColor = 0;
      this.starColor = 0;
      this.moteColor = 0;
      this.streakColor = 0;
      this.streakDensity = 0.5F;
      this.showTopBar = true;
      this.showTopbarIsland = true;
      this.chroma = false;
      this.skyAlways = true;
      this.chromaColor = 0;
      this.customHotbar = false;
      this.hotbarColor = 0;
      this.hotbarBarColor = 0;
      this.hudKeys = false;
      this.hudCps = false;
      this.hudPlayer = false;
      this.hudPlayerLyrics = true;
      this.keysX = -1.0F;
      this.keysY = -1.0F;
      this.cpsX = -1.0F;
      this.cpsY = -1.0F;
      this.playerX = -1.0F;
      this.playerY = -1.0F;
      this.keysScale = 1.0F;
      this.cpsScale = 1.0F;
      this.playerScale = 1.0F;
      this.extraHudEnabled = true;
      this.extraHudCoordsEnabled = true;
      this.extraHudHeldItemEnabled = true;
      this.extraHudPlayerStatusEnabled = true;
      this.extraHudPlayerAvatarEnabled = true;
      this.extraHudXpBarEnabled = true;
      this.extraHudHideVanillaStatus = false;
      this.extraHudArmorEnabled = true;
      this.extraHudX = -1.0F;
      this.extraHudY = -1.0F;
      this.extraHudStatusX = -1.0F;
      this.extraHudStatusY = -1.0F;
      this.extraHudArmorX = -1.0F;
      this.extraHudArmorY = -1.0F;
      this.extraHudScale = 1.0F;
      this.lzCornerBadge = true;
      this.lzBadgeCorner = LZConfig.LzBadgeCorner.TOP_LEFT;
      this.zymuHubMorphAnim = true;
      this.lzBadgeX = -1.0F;
      this.lzBadgeY = -1.0F;
      this.hudColorMode = 0;
      this.hudRound = true;
      this.extraHubUiFrame = LZConfig.UiFrameTheme.DEFAULT;
      this.cosmetic = "none";
      this.cosmeticMore = new String[]{"none", "none", "none", "none"};
      this.wingsEnabled = true;
      this.topBarStyle = LZConfig.TopBarStyle.KARAOKE;
      this.topBarShape = LZConfig.TopBarShape.ISLAND;
      this.clock = false;
      this.ping = false;
      this.fps = false;
      this.topBarFont = "outfit";
      this.topBarScale = 1.0F;
      this.topBarX = 0.5F;
      this.topBarY = 0.0F;
      this.screenLyricsX = 0.5F;
      this.screenLyricsY = 0.32F;
      this.showOnlyWhenPlaying = false;
      this.hideWhenStopped = false;
      this.dimWhenIdle = true;
      this.mediaKeys = true;
      this.hideInScreenshots = true;
      this.profiles = new LinkedHashMap();
      this.streamBridgeEnabled = false;
      this.streamYoutubeTarget = "";
      this.streamTiktokTarget = "";
      this.streamTiktokLocalMode = false;
      this.streamTiktokUsername = "";
      this.streamTiktokLocalUrl = "ws://localhost:21213";
      this.streamTiktokSignKey = "";
      this.streamSaweriaEnabled = false;
      this.streamSaweriaPort = 21214;
      this.streamSaweriaKey = "";
      this.sociaBuzzOverlayUrl = "";
      this.streamFilterBlockWholeMessage = false;
      this.streamBanwords = new ArrayList();
      this.streamBlockedUsers = new ArrayList();
      this.requestBlacklist = new ArrayList();
      this.streamBridgeActivated = false;
      this.zymuKey = "";
      this.streamBridgeLicenseKey = "";
      this.streamBridgeLicenseHash = "";
      this.streamRequestEnabled = true;
      this.streamRequestAutoPlay = true;
      this.streamRequestMaxQueue = 10;
      this.streamRequestMaxPerUser = 2;
      this.streamRequestUserCooldownSec = 900;
      this.streamRequestGlobalCooldownSec = 15;
      this.streamRequestAccess = RequestAccessMode.ALL;
      this.streamRequestSourcePriority = "YTMUSIC";
      this.streamChatHud = true;
      this.streamChat3dMode = false;
      this.streamChatUiStyle = LZConfig.StreamChatUiStyle.RE_GLASS_CARD;
      this.streamUiFrame = LZConfig.UiFrameTheme.DEFAULT;
      this.streamAlertBanner = true;
      this.streamRequesterBadge = true;
      this.streamJoinNotify = true;
      this.streamChatDurationSec = 8;
      this.streamNotifSoundEnabled = true;
      this.streamNotifSoundVolume = 0.85F;
      this.streamCustomNotifSound = "";
      this.streamQuickToggleButton = true;
      this.streamHudOpacity = 0.92F;
      this.streamChatX = -1.0F;
      this.streamChatY = -1.0F;
      this.streamChatScale = 1.0F;
      this.streamAlertX = -1.0F;
      this.streamAlertY = -1.0F;
      this.streamAlertScale = 1.0F;
      this.streamRequesterX = -1.0F;
      this.streamRequesterY = -1.0F;
      this.streamRequesterScale = 1.0F;
      this.streamFloatingChat3dEnabled = false;
      this.streamFloatingChat3dScale = 1.0F;
      this.streamFollowerToastEnabled = true;
      this.streamFollowerX = -1.0F;
      this.streamFollowerY = -1.0F;
      this.streamFollowerScale = 1.0F;
      this.streamQueueHudEnabled = true;
      this.streamQueueX = -1.0F;
      this.streamQueueY = -1.0F;
      this.streamQueueScale = 1.0F;
      this.streamDeviceTickerEnabled = true;
      this.streamDeviceTickerShowFps = true;
      this.streamDeviceBrandOverride = "";
      this.streamDeviceSocOverride = "";
      this.streamDeviceX = -1.0F;
      this.streamDeviceY = -1.0F;
      this.streamDeviceScale = 1.0F;
      this.streamDonationGoalEnabled = true;
      this.streamDonationGoalTitle = "Target Donasi Stream";
      this.streamDonationGoalTargetIdr = 100000L;
      this.streamDonationX = -1.0F;
      this.streamDonationY = -1.0F;
      this.streamDonationScale = 1.0F;
   }

   public boolean lyricsShown() {
      return this.lyricsOn && this.showLyrics;
   }

   public StreamChatUiStyle chatUiStyle() {
      return this.streamChatUiStyle == null ? LZConfig.StreamChatUiStyle.RE_GLASS_CARD : this.streamChatUiStyle;
   }

   public UiFrameTheme streamFrame() {
      return this.streamUiFrame == null ? LZConfig.UiFrameTheme.DEFAULT : this.streamUiFrame;
   }

   public UiFrameTheme extraHubFrame() {
      return this.extraHubUiFrame == null ? LZConfig.UiFrameTheme.DEFAULT : this.extraHubUiFrame;
   }

   public String slot(int var1) {
      if (var1 == 0) {
         return this.cosmetic == null ? "none" : this.cosmetic;
      } else {
         if (this.cosmeticMore == null || this.cosmeticMore.length < 4) {
            this.cosmeticMore = new String[]{"none", "none", "none", "none"};
         }

         String var2;
         return (var2 = this.cosmeticMore[var1 - 1]) == null ? "none" : var2;
      }
   }

   public void setSlot(int var1, String var2) {
      if (var2 == null) {
         var2 = "none";
      }

      for(int var3 = 0; var3 < 5; ++var3) {
         if (var3 != var1 && !"none".equals(var2) && var2.equals(this.slot(var3))) {
            this.put(var3, "none");
         }
      }

      this.put(var1, var2);
   }

   private void put(int var1, String var2) {
      this.slot(0);
      this.slot(1);
      if (var1 == 0) {
         this.cosmetic = var2;
      } else {
         this.cosmeticMore[var1 - 1] = var2;
      }

   }

   public List<String> worn() {
      ArrayList var1 = new ArrayList();

      for(int var2 = 0; var2 < 5; ++var2) {
         String var3 = this.slot(var2);
         if (!"none".equals(var3) && !var1.contains(var3)) {
            var1.add(var3);
         }
      }

      return var1;
   }

   public static enum Source {
      SPOTIFY,
      YOUTUBE,
      ANY,
      YTMUSIC,
      SOUNDCLOUD;

      // $FF: synthetic method
      private static Source[] $values() {
         return new Source[]{SPOTIFY, YOUTUBE, ANY, YTMUSIC, SOUNDCLOUD};
      }
   }

   public static enum LyricsStyle {
      SKY,
      FLOATING,
      SCREEN,
      WALL,
      WORLD_3D,
      KINETIC,
      COLLAGE_POP,
      STICKER_PULSE,
      SPARKLE_DRIFT;

      // $FF: synthetic method
      private static LyricsStyle[] $values() {
         return new LyricsStyle[]{SKY, FLOATING, SCREEN, WALL, WORLD_3D, KINETIC, COLLAGE_POP, STICKER_PULSE, SPARKLE_DRIFT};
      }
   }

   public static enum WorldLyricLayout {
      STACKED,
      SINGLE_LINE;

      // $FF: synthetic method
      private static WorldLyricLayout[] $values() {
         return new WorldLyricLayout[]{STACKED, SINGLE_LINE};
      }
   }

   public static enum WorldLyricColorMode {
      THEME_SYNC,
      RAINBOW,
      NEON_BLINK,
      NEON_PULSE,
      FOX_AMBER;

      // $FF: synthetic method
      private static WorldLyricColorMode[] $values() {
         return new WorldLyricColorMode[]{THEME_SYNC, RAINBOW, NEON_BLINK, NEON_PULSE, FOX_AMBER};
      }
   }

   public static enum WorldLyricNeonColor {
      CYAN(-16715521),
      MAGENTA(-52276),
      GREEN(-12976364);

      public final int argb;

      private WorldLyricNeonColor(int var3) {
         this.argb = var3;
      }

      // $FF: synthetic method
      private static WorldLyricNeonColor[] $values() {
         return new WorldLyricNeonColor[]{CYAN, MAGENTA, GREEN};
      }
   }

   public static enum WorldLyricExitMode {
      DEFAULT_FADE,
      CASCADE_FALL;

      // $FF: synthetic method
      private static WorldLyricExitMode[] $values() {
         return new WorldLyricExitMode[]{DEFAULT_FADE, CASCADE_FALL};
      }
   }

   public static enum KineticDimension {
      MODE_2D,
      MODE_3D;

      // $FF: synthetic method
      private static KineticDimension[] $values() {
         return new KineticDimension[]{MODE_2D, MODE_3D};
      }
   }

   public static enum KineticColorMode {
      PASTEL,
      RAINBOW,
      NEON_BLINK,
      NEON_PULSE,
      TERMINAL;

      // $FF: synthetic method
      private static KineticColorMode[] $values() {
         return new KineticColorMode[]{PASTEL, RAINBOW, NEON_BLINK, NEON_PULSE, TERMINAL};
      }
   }

   public static enum TextStyle {
      NEON,
      CLEAN;

      // $FF: synthetic method
      private static TextStyle[] $values() {
         return new TextStyle[]{NEON, CLEAN};
      }
   }

   public static enum EnterAnim {
      WORD,
      FADE,
      RISE,
      NEON;

      // $FF: synthetic method
      private static EnterAnim[] $values() {
         return new EnterAnim[]{WORD, FADE, RISE, NEON};
      }
   }

   public static enum ExitAnim {
      FLOAT_UP,
      DRIFT,
      FADE;

      // $FF: synthetic method
      private static ExitAnim[] $values() {
         return new ExitAnim[]{FLOAT_UP, DRIFT, FADE};
      }
   }

   public static enum TopBarStyle {
      KARAOKE,
      SIMPLE;

      // $FF: synthetic method
      private static TopBarStyle[] $values() {
         return new TopBarStyle[]{KARAOKE, SIMPLE};
      }
   }

   public static enum TopBarShape {
      ISLAND,
      NOTCH;

      // $FF: synthetic method
      private static TopBarShape[] $values() {
         return new TopBarShape[]{ISLAND, NOTCH};
      }
   }

   public static enum CodeLyricsBgMode {
      AUTO,
      ALWAYS,
      OFF,
      AMBIENT_MUSIC;

      // $FF: synthetic method
      private static CodeLyricsBgMode[] $values() {
         return new CodeLyricsBgMode[]{AUTO, ALWAYS, OFF, AMBIENT_MUSIC};
      }
   }

   public static enum StreamChatUiStyle {
      RE_GLASS_CARD("Re Glass Card"),
      FLOATING_BUBBLE("Floating Bubble"),
      MINIMAL_TICKER("Minimal Ticker"),
      NEON_TERMINAL("Neon / Terminal");

      public final String label;

      private StreamChatUiStyle(String var3) {
         this.label = var3;
      }

      public StreamChatUiStyle next() {
         StreamChatUiStyle[] var1 = values();
         return var1[(this.ordinal() + 1) % var1.length];
      }

      // $FF: synthetic method
      private static StreamChatUiStyle[] $values() {
         return new StreamChatUiStyle[]{RE_GLASS_CARD, FLOATING_BUBBLE, MINIMAL_TICKER, NEON_TERMINAL};
      }
   }

   public static enum LzBadgeCorner {
      TOP_LEFT,
      TOP_RIGHT,
      BOTTOM_LEFT,
      BOTTOM_RIGHT;

      // $FF: synthetic method
      private static LzBadgeCorner[] $values() {
         return new LzBadgeCorner[]{TOP_LEFT, TOP_RIGHT, BOTTOM_LEFT, BOTTOM_RIGHT};
      }
   }

   public static enum UiFrameTheme {
      DEFAULT("lyricszymu.frame.default", -7035976),
      AUTO("lyricszymu.frame.auto", -13058568),
      OVERWORLD("lyricszymu.frame.overworld", -11870592),
      NETHER("lyricszymu.frame.nether", -298619),
      END("lyricszymu.frame.end", -4160260);

      public final String langKey;
      public final int dotColor;

      private UiFrameTheme(String var3, int var4) {
         this.langKey = var3;
         this.dotColor = var4;
      }

      public UiFrameTheme next() {
         UiFrameTheme[] var1 = values();
         return var1[(this.ordinal() + 1) % var1.length];
      }

      public UiFrameTheme prev() {
         UiFrameTheme[] var1 = values();
         return var1[(this.ordinal() + var1.length - 1) % var1.length];
      }

      // $FF: synthetic method
      private static UiFrameTheme[] $values() {
         return new UiFrameTheme[]{DEFAULT, AUTO, OVERWORLD, NETHER, END};
      }
   }
}
