package Dev.lyricszymu.app.config;

import Dev.lyricszymu.app.hud.Gfx;
import Dev.lyricszymu.app.sky.SkyPreset;
import Dev.lyricszymu.app.sky.WorldSky;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class Config {
   public int accent = 0;
   public boolean rgbAccent = false;
   public boolean blur = true;
   public boolean particles = false;
   public boolean ripples = false;
   public boolean sounds = true;
   public int uiFont = 0;
   public int lyricsFont = 0;
   public boolean fxMenuAnim = true;
   public int menuMode = 0;
   public String licenseCode = "";
   public Map<String, String> usedCodes = new HashMap();
   public int menuModeVer = 0;
   public boolean menuCustom = true;
   public int menuTime = 0;
   public int menuCam = 0;
   public boolean menuOwnBg = false;
   public int sky = -1;
   public int lastSky;
   public float skyStrength;
   public float weatherAmount;
   public boolean realWeather;
   public boolean hideClouds;
   public String cloudsBefore;
   public boolean skyDay;
   public boolean skyImage;
   public boolean snow;
   public String skyImageFile;
   public boolean fxDayNight;
   public boolean fxConstellations;
   public boolean fxSkyMusic;
   public float skySpeed;
   public int skyPalette;
   public int hat;
   public boolean hatGlow;
   public int crosshair;
   public int trail;
   public boolean aura;
   public int deathFx;
   public boolean deathOthers;
   public boolean beatGlow;
   public boolean skyShuffle;
   public float skyPattern;
   public float skyLively;
   public float skyBreath;
   public int customTop;
   public int customHorizon;
   public int customAurora1;
   public int customAurora2;
   public int customWeather;
   public boolean customAurora;
   public boolean customStars;
   public boolean customMoon;
   public boolean customShooting;
   public boolean lyricsSky;
   public boolean lyricsIsland;
   public boolean lyricsFollow;
   public int lyricsStyle;
   public boolean lyricsViewLock;
   public float lyricsSize;
   public float lyricsOpacity;
   public boolean lyricsGlow;
   public float lyricsGlowStrength;
   public int lyricsGlowColor;
   public int lyricsColor;
   public int lyricsAnim;
   public boolean lyricsUnderground;
   public int lyricsOffsetMs;
   public boolean fxBeatPulse;
   public boolean fxSongIntro;
   public boolean translate;
   public String translateTo;
   public boolean islandEnabled;
   public boolean showClock;
   public boolean showPing;
   public boolean showFps;
   public boolean albumCover;
   public boolean glassHotbar;
   public boolean fxStartup;
   public int quality;
   public boolean fpsBoost;
   public String boostBefore;
   public boolean autoPerf;
   public int targetFps;
   public boolean fxWeather;
   public boolean fxAurora;
   public boolean fxStars;
   public boolean fxBeams;
   public boolean fxSkyColor;
   public int profile;
   public boolean demoLyrics;
   public String spotifyClientId;
   public int spotifyMode;
   public boolean spotifyTutorialSeen;
   public int styleVersion;

   public Config() {
      this.lastSky = SkyPreset.AQUARELL.ordinal();
      this.skyStrength = 0.8F;
      this.weatherAmount = 1.0F;
      this.realWeather = true;
      this.hideClouds = true;
      this.cloudsBefore = "";
      this.skyDay = true;
      this.skyImage = false;
      this.snow = false;
      this.skyImageFile = "";
      this.fxDayNight = false;
      this.fxConstellations = true;
      this.fxSkyMusic = true;
      this.skySpeed = 1.0F;
      this.skyPalette = -1;
      this.hat = 0;
      this.hatGlow = true;
      this.crosshair = 0;
      this.trail = 0;
      this.aura = false;
      this.deathFx = 1;
      this.deathOthers = false;
      this.beatGlow = false;
      this.skyShuffle = false;
      this.skyPattern = 1.0F;
      this.skyLively = 0.6F;
      this.skyBreath = 1.0F;
      this.customTop = 656920;
      this.customHorizon = 2758216;
      this.customAurora1 = 10719743;
      this.customAurora2 = 16777215;
      this.customWeather = 2;
      this.customAurora = true;
      this.customStars = true;
      this.customMoon = false;
      this.customShooting = true;
      this.lyricsSky = true;
      this.lyricsIsland = true;
      this.lyricsFollow = true;
      this.lyricsStyle = 0;
      this.lyricsViewLock = false;
      this.lyricsSize = 1.6F;
      this.lyricsOpacity = 0.9F;
      this.lyricsGlow = true;
      this.lyricsGlowStrength = 1.0F;
      this.lyricsGlowColor = -1;
      this.lyricsColor = -1;
      this.lyricsAnim = 0;
      this.lyricsUnderground = false;
      this.lyricsOffsetMs = 0;
      this.fxBeatPulse = true;
      this.fxSongIntro = true;
      this.translate = false;
      this.translateTo = "de";
      this.islandEnabled = true;
      this.showClock = true;
      this.showPing = true;
      this.showFps = false;
      this.albumCover = true;
      this.glassHotbar = true;
      this.fxStartup = true;
      this.quality = 1;
      this.fpsBoost = false;
      this.boostBefore = "";
      this.autoPerf = true;
      this.targetFps = 0;
      this.fxWeather = true;
      this.fxAurora = true;
      this.fxStars = true;
      this.fxBeams = true;
      this.fxSkyColor = true;
      this.profile = 0;
      this.demoLyrics = false;
      this.spotifyClientId = "";
      this.spotifyMode = 0;
      this.spotifyTutorialSeen = false;
      this.styleVersion = 0;
   }

   public void clamp() {
      this.deathFx = Math.max(0, Math.min(6, this.deathFx));
      if (this.styleVersion < 2 && this.spotifyClientId != null && !this.spotifyClientId.isBlank()) {
         this.spotifyMode = 1;
      }

      if (this.styleVersion < 3 && System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win")) {
         this.spotifyMode = 0;
      }

      if (this.styleVersion < 7) {
         this.fxDayNight = false;
         this.skyDay = true;
      }

      if (this.styleVersion < 8) {
         this.styleVersion = 8;
      }

      if (this.styleVersion < 9) {
         this.autoPerf = true;
         this.targetFps = 0;
         this.styleVersion = 9;
      }

      this.spotifyMode = Math.max(0, Math.min(1, this.spotifyMode));
      this.rgbAccent = false;
      int fonts = Gfx.FONT_IDS.length;
      this.uiFont = Math.max(0, Math.min(fonts, this.uiFont));
      this.lyricsFont = Math.max(0, Math.min(fonts - 1, this.lyricsFont));
      this.sky = Math.max(-1, Math.min(SkyPreset.values().length - 1, this.sky));
      this.skyStrength = Math.max(0.1F, Math.min(1.0F, this.skyStrength));
      this.weatherAmount = Math.max(0.0F, Math.min(2.0F, this.weatherAmount));
      this.lyricsSize = Math.max(0.6F, Math.min(4.0F, this.lyricsSize));
      this.lyricsOpacity = Math.max(0.2F, Math.min(1.0F, this.lyricsOpacity));
      this.lyricsGlowStrength = Math.max(0.2F, Math.min(2.5F, this.lyricsGlowStrength));
      this.lyricsAnim = Math.floorMod(this.lyricsAnim, 3);
      this.quality = Math.max(0, Math.min(2, this.quality));
      if (this.targetFps != 0) {
         this.targetFps = Math.max(30, Math.min(240, this.targetFps));
      }

      this.skySpeed = Math.max(0.25F, Math.min(2.0F, this.skySpeed));
      this.skyPattern = Math.max(0.2F, Math.min(1.5F, this.skyPattern));
      this.skyLively = Math.max(0.0F, Math.min(1.0F, this.skyLively));
      this.skyBreath = Math.max(0.0F, Math.min(2.0F, this.skyBreath));
      this.skyPalette = Math.max(-1, Math.min(WorldSky.PALETTES.length - 1, this.skyPalette));
      this.lyricsOffsetMs = Math.max(-5000, Math.min(5000, this.lyricsOffsetMs));
      this.lyricsStyle = Math.floorMod(this.lyricsStyle, 2);
      if (this.spotifyClientId == null) {
         this.spotifyClientId = "";
      }

      if (this.cloudsBefore == null) {
         this.cloudsBefore = "";
      }

      if (this.boostBefore == null) {
         this.boostBefore = "";
      }

      if (this.translateTo == null) {
         this.translateTo = "de";
      }

      if (this.licenseCode == null) {
         this.licenseCode = "";
      }

      if (this.usedCodes == null) {
         this.usedCodes = new HashMap();
      }

      if (this.sky >= 20 && this.sky <= SkyPreset.THUNDER.ordinal()) {
         this.sky = SkyPreset.INFERNO.ordinal();
      }

      if (this.menuModeVer < 2) {
         this.menuMode = 0;
         this.menuModeVer = 2;
      }

      if (this.sky >= 0) {
         this.lastSky = this.sky;
      }

   }
}
