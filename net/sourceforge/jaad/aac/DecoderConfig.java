package net.sourceforge.jaad.aac;

import net.sourceforge.jaad.aac.ps.PSImpl;
import net.sourceforge.jaad.aac.sbr.PS;
import net.sourceforge.jaad.aac.sbr.SBR;
import net.sourceforge.jaad.aac.syntax.BitStream;
import net.sourceforge.jaad.aac.syntax.PCE;

public class DecoderConfig {
   private Profile profile;
   private Profile extProfile;
   private SampleRate sampleFrequency;
   private ChannelConfiguration channelConfiguration;
   private ChannelConfiguration extChannelConfiguration;
   private boolean frameLengthFlag;
   private boolean dependsOnCoreCoder;
   private int coreCoderDelay;
   private boolean extensionFlag;
   private final boolean sbrEnabled;
   private boolean sbrPresent;
   private SampleRate outputFrequency;
   private boolean psEnabled;
   private boolean psPresent;
   private boolean sectionDataResilience;
   private boolean scalefactorResilience;
   private boolean spectralDataResilience;

   public PS openPS(SBR sbr) {
      this.psPresent = true;
      return new PSImpl(sbr.numTimeSlotsRate);
   }

   DecoderConfig(boolean sbrEnabled) {
      this.profile = Profile.AAC_MAIN;
      this.extProfile = Profile.UNKNOWN;
      this.sampleFrequency = SampleFrequency.SF_NONE;
      this.channelConfiguration = ChannelConfiguration.CHANNEL_CONFIG_UNSUPPORTED;
      this.extChannelConfiguration = ChannelConfiguration.CHANNEL_CONFIG_UNSUPPORTED;
      this.frameLengthFlag = false;
      this.dependsOnCoreCoder = false;
      this.coreCoderDelay = 0;
      this.extensionFlag = false;
      this.sbrPresent = false;
      this.psEnabled = true;
      this.psPresent = false;
      this.sectionDataResilience = false;
      this.scalefactorResilience = false;
      this.spectralDataResilience = false;
      this.sbrEnabled = sbrEnabled;
   }

   DecoderConfig() {
      this(true);
   }

   public ChannelConfiguration getChannelConfiguration() {
      return this.channelConfiguration;
   }

   public DecoderConfig setAudioDecoderInfo(AudioDecoderInfo info) {
      this.profile = info.getProfile();
      this.sampleFrequency = info.getSampleFrequency();
      this.channelConfiguration = info.getChannelConfiguration();
      return this;
   }

   public int getCoreCoderDelay() {
      return this.coreCoderDelay;
   }

   public boolean isDependsOnCoreCoder() {
      return this.dependsOnCoreCoder;
   }

   public Profile getExtObjectType() {
      return this.extProfile;
   }

   public int getFrameLength() {
      return this.frameLengthFlag ? 960 : 1024;
   }

   public int getSampleLength() {
      int upsampled = this.outputFrequency != null && this.sampleFrequency != this.outputFrequency ? 2 : 1;
      return upsampled * this.getFrameLength();
   }

   public boolean isSmallFrameUsed() {
      return this.frameLengthFlag;
   }

   public Profile getProfile() {
      return this.profile;
   }

   public void setProfile(Profile profile) {
      this.profile = profile;
   }

   public SampleRate getSampleFrequency() {
      return this.sampleFrequency;
   }

   public SampleRate getOutputFrequency() {
      return this.outputFrequency != null ? this.outputFrequency : this.sampleFrequency;
   }

   public int getChannelCount() {
      return this.sbrEnabled && this.channelConfiguration == ChannelConfiguration.MONO ? 2 : this.channelConfiguration.getChannelCount();
   }

   public boolean setSBRPresent() {
      this.sbrPresent = true;
      if (this.outputFrequency == null) {
         SampleRate duplicated = this.sampleFrequency.duplicated();
         if (duplicated == SampleFrequency.SF_NONE) {
            return false;
         }

         this.outputFrequency = duplicated;
      }

      return this.isUpSampled();
   }

   boolean isUpSampled() {
      return this.outputFrequency != null && this.outputFrequency != this.sampleFrequency;
   }

   public boolean isSBREnabled() {
      return this.sbrEnabled;
   }

   public boolean isPSEnabled() {
      return this.psEnabled;
   }

   public boolean isScalefactorResilienceUsed() {
      return this.scalefactorResilience;
   }

   public boolean isSectionDataResilienceUsed() {
      return this.sectionDataResilience;
   }

   public boolean isSpectralDataResilienceUsed() {
      return this.spectralDataResilience;
   }

   public static DecoderConfig create(AudioDecoderInfo info) {
      return (new DecoderConfig()).setAudioDecoderInfo(info);
   }

   public DecoderConfig decode(BitStream in) {
      this.profile = readProfile(in);
      this.sampleFrequency = SampleRate.decode(in);
      this.outputFrequency = this.sampleFrequency;
      this.channelConfiguration = ChannelConfiguration.forInt(in.readBits(4));
      switch (this.profile) {
         case AAC_PS:
            this.psPresent = true;
         case AAC_SBR:
            SampleRate frequency = SampleRate.decode(in);
            this.extProfile = this.profile;
            this.profile = readProfile(in);
            if (this.sbrEnabled) {
               this.outputFrequency = frequency;
            }
            break;
         case AAC_MAIN:
         case AAC_LC:
         case AAC_SSR:
         case AAC_LTP:
         case ER_AAC_LC:
         case ER_AAC_LTP:
         case ER_AAC_LD:
            this.frameLengthFlag = in.readBool();
            if (this.frameLengthFlag) {
               throw new AACException("config uses 960-sample frames, not yet supported");
            }

            this.dependsOnCoreCoder = in.readBool();
            if (this.dependsOnCoreCoder) {
               this.coreCoderDelay = in.readBits(14);
            } else {
               this.coreCoderDelay = 0;
            }

            this.extensionFlag = in.readBool();
            if (this.extensionFlag) {
               if (this.profile.isErrorResilientProfile()) {
                  this.sectionDataResilience = in.readBool();
                  this.scalefactorResilience = in.readBool();
                  this.spectralDataResilience = in.readBool();
               }

               in.skipBit();
            }

            if (this.channelConfiguration == ChannelConfiguration.NONE) {
               PCE pce = PCE.read(in);
               this.setAudioDecoderInfo(pce);
            }

            if (this.sbrEnabled && in.getBitsLeft() > 10) {
               this.readSyncExtension(in);
            }
            break;
         default:
            throw new AACException("profile not supported: " + this.profile.getIndex());
      }

      return this;
   }

   private static Profile readProfile(BitStream in) {
      int i = in.readBits(5);
      if (i == 31) {
         i = 32 + in.readBits(6);
      }

      return Profile.forInt(i);
   }

   private void readSyncExtension(BitStream in) {
      int extensionType = in.readBits(11);
      if (extensionType == 695) {
         this.extProfile = Profile.forInt(in.readBits(5));
         if (this.extProfile.equals(Profile.AAC_SBR) || this.extProfile.equals(Profile.ER_BSAC)) {
            this.sbrPresent = in.readBool();
            if (this.sbrPresent) {
               this.outputFrequency = SampleRate.decode(in);
            }

            if (this.extProfile.equals(Profile.AAC_SBR)) {
               if (in.getBitsLeft() > 12) {
                  extensionType = in.readBits(11);
                  if (extensionType == 1352) {
                     this.psPresent = in.readBool();
                  }
               }
            } else if (this.extProfile.equals(Profile.ER_BSAC)) {
               this.extChannelConfiguration = ChannelConfiguration.forInt(in.readBits(4));
            }
         }
      }

   }
}
