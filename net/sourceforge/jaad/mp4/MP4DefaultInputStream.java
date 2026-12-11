package net.sourceforge.jaad.mp4;

import java.io.IOException;
import java.io.InputStream;

class MP4DefaultInputStream extends MP4InputStream {
   private final InputStream in;
   private long offset;

   MP4DefaultInputStream(InputStream in) {
      this.in = in;
      this.offset = 0L;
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
      throw new IOException("could not seek");
   }

   public boolean seekSupported() {
      return false;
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
