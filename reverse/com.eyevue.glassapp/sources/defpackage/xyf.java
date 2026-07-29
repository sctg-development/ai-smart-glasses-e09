package defpackage;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class xyf extends mo0 {
    public final a i;

    public interface a {
        void flush(int i, int i2, int i3);

        void handleBuffer(ByteBuffer byteBuffer);
    }

    public static final class b implements a {
        public static final String j = "WaveFileAudioBufferSink";
        public static final int k = 4;
        public static final int l = 40;
        public static final int m = 44;
        public final String a;
        public final byte[] b;
        public final ByteBuffer c;
        public int d;
        public int e;
        public int f;

        @l1b
        public RandomAccessFile g;
        public int h;
        public int i;

        public b(String str) {
            this.a = str;
            byte[] bArr = new byte[1024];
            this.b = bArr;
            this.c = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        }

        private String getNextOutputFileName() {
            String str = this.a;
            int i = this.h;
            this.h = i + 1;
            return x8h.formatInvariant("%s-%04d.wav", str, Integer.valueOf(i));
        }

        private void maybePrepareFile() throws IOException {
            if (this.g != null) {
                return;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(getNextOutputFileName(), "rw");
            writeFileHeader(randomAccessFile);
            this.g = randomAccessFile;
            this.i = 44;
        }

        private void reset() throws IOException {
            RandomAccessFile randomAccessFile = this.g;
            if (randomAccessFile == null) {
                return;
            }
            try {
                this.c.clear();
                this.c.putInt(this.i - 8);
                randomAccessFile.seek(4L);
                randomAccessFile.write(this.b, 0, 4);
                this.c.clear();
                this.c.putInt(this.i - 44);
                randomAccessFile.seek(40L);
                randomAccessFile.write(this.b, 0, 4);
            } catch (IOException e) {
                q49.w(j, "Error updating file size", e);
            }
            try {
                randomAccessFile.close();
            } finally {
                this.g = null;
            }
        }

        private void writeBuffer(ByteBuffer byteBuffer) throws IOException {
            RandomAccessFile randomAccessFile = (RandomAccessFile) r80.checkNotNull(this.g);
            while (byteBuffer.hasRemaining()) {
                int iMin = Math.min(byteBuffer.remaining(), this.b.length);
                byteBuffer.get(this.b, 0, iMin);
                randomAccessFile.write(this.b, 0, iMin);
                this.i += iMin;
            }
        }

        private void writeFileHeader(RandomAccessFile randomAccessFile) throws IOException {
            randomAccessFile.writeInt(1380533830);
            randomAccessFile.writeInt(-1);
            randomAccessFile.writeInt(woh.b);
            randomAccessFile.writeInt(woh.c);
            this.c.clear();
            this.c.putInt(16);
            this.c.putShort((short) woh.getTypeForPcmEncoding(this.f));
            this.c.putShort((short) this.e);
            this.c.putInt(this.d);
            int pcmFrameSize = x8h.getPcmFrameSize(this.f, this.e);
            this.c.putInt(this.d * pcmFrameSize);
            this.c.putShort((short) pcmFrameSize);
            this.c.putShort((short) ((pcmFrameSize * 8) / this.e));
            randomAccessFile.write(this.b, 0, this.c.position());
            randomAccessFile.writeInt(1684108385);
            randomAccessFile.writeInt(-1);
        }

        @Override // xyf.a
        public void flush(int i, int i2, int i3) {
            try {
                reset();
            } catch (IOException e) {
                q49.e(j, "Error resetting", e);
            }
            this.d = i;
            this.e = i2;
            this.f = i3;
        }

        @Override // xyf.a
        public void handleBuffer(ByteBuffer byteBuffer) {
            try {
                maybePrepareFile();
                writeBuffer(byteBuffer);
            } catch (IOException e) {
                q49.e(j, "Error writing data", e);
            }
        }
    }

    public xyf(a aVar) {
        this.i = (a) r80.checkNotNull(aVar);
    }

    private void flushSinkIfActive() {
        if (isActive()) {
            a aVar = this.i;
            ie0.a aVar2 = this.b;
            aVar.flush(aVar2.a, aVar2.b, aVar2.c);
        }
    }

    @Override // defpackage.mo0
    public ie0.a onConfigure(ie0.a aVar) {
        return aVar;
    }

    @Override // defpackage.mo0
    public void onFlush() {
        flushSinkIfActive();
    }

    @Override // defpackage.mo0
    public void onQueueEndOfStream() {
        flushSinkIfActive();
    }

    @Override // defpackage.mo0
    public void onReset() {
        flushSinkIfActive();
    }

    @Override // defpackage.ie0
    public void queueInput(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            return;
        }
        this.i.handleBuffer(x8h.createReadOnlyByteBuffer(byteBuffer));
        b(iRemaining).put(byteBuffer).flip();
    }
}
