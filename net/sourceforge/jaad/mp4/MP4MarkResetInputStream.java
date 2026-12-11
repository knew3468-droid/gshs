package net.sourceforge.jaad.mp4;

import java.io.IOException;
import java.io.InputStream;

class MP4MarkResetInputStream extends MP4InputStream {
   private final InputStream in;
   private long offset;

   MP4MarkResetInputStream(InputStream in) throws IllegalArgumentException {
      if (!in.markSupported()) {
         throw new IllegalArgumentException("in.markSupported() == false");
      } else {
         in.mark(2147483639);
         this.in = in;
         this.offset = 0L;
      }
   }

   public int read() throws IOException {
      int i = this.in.read();
      if (i >= 0) {
         ++this.offset;
      }

      return i;
   }

   public int read(byte[] b, int off, int len) throws IOException {
      int i = this.in.read(b, off, len);
      if (i > 0) {
         this.offset += (long)i;
      }

      return i;
   }

   public long skip(long n) throws IOException {
      long i = this.in.skip(n);
      if (i > 0L) {
         this.offset += i;
      }

      return i;
   }

   public long getOffset() {
      return this.offset;
   }

   public void seek(long pos) throws IOException {
      long bytesToSkip = pos - this.offset;
      if (bytesToSkip >= 0L) {
         this.skipBytes(bytesToSkip);
      } else {
         this.in.reset();
         this.offset = 0L;
         this.skipBytes(pos);
      }

   }

   public boolean seekSupported() {
      return true;
   }

   public boolean hasLeft() throws IOException {
      return this.in.available() > 0;
   }

   public void close() throws IOException {
      this.in.close();
   }

   public int available() throws IOException {
      return this.in.available();
   }
}
