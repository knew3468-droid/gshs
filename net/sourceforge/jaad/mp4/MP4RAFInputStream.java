package net.sourceforge.jaad.mp4;

import java.io.IOException;
import java.io.RandomAccessFile;

class MP4RAFInputStream extends MP4InputStream {
   private final RandomAccessFile fin;

   MP4RAFInputStream(RandomAccessFile fin) {
      this.fin = fin;
   }

   public int read() throws IOException {
      return this.fin.read();
   }

   public int read(byte[] b, int off, int len) throws IOException {
      return this.fin.read(b, off, len);
   }

   public long skip(long n) throws IOException {
      return (long)this.fin.skipBytes((int)Math.min(2147483647L, n));
   }

   public long getOffset() throws IOException {
      return this.fin.getFilePointer();
   }

   public void seek(long pos) throws IOException {
      this.fin.seek(pos);
   }

   public boolean seekSupported() {
      return true;
   }

   public boolean hasLeft() throws IOException {
      return this.fin.getFilePointer() < this.fin.length() - 1L;
   }

   public void close() throws IOException {
      this.fin.close();
   }

   public int available() throws IOException {
      return (int)Math.min(2147483647L, this.fin.length() - this.fin.getFilePointer() - 1L);
   }
}
