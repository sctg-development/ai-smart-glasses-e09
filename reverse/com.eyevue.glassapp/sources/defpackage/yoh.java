package defpackage;

import android.util.SparseArray;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class yoh implements xyf.a {
    public final int a;
    public final a b;
    public final SparseArray<b> c;
    public final ByteBuffer d;
    public ie0.a e;
    public ie0.a f;
    public ss1 g;
    public int h;

    public interface a {
        void onNewWaveformBar(int i, b bVar);
    }

    public static class b {
        public float a = 1.0f;
        public float b = -1.0f;
        public double c;
        public int d;

        public void addSample(@it5(from = -1.0d, to = 1.0d) float f) {
            bqc.checkArgument(f >= -1.0f && f <= 1.0f);
            this.a = Math.min(this.a, f);
            this.b = Math.max(this.b, f);
            double d = f;
            this.c += d * d;
            this.d++;
        }

        public double getMaxSampleValue() {
            return this.b;
        }

        public double getMinSampleValue() {
            return this.a;
        }

        public double getRootMeanSquare() {
            return Math.sqrt(this.c / ((double) this.d));
        }

        public int getSampleCount() {
            return this.d;
        }
    }

    public yoh(int i, int i2, a aVar) {
        this.a = i;
        this.b = aVar;
        this.d = ByteBuffer.allocate(x8h.getPcmFrameSize(4, i2));
        this.c = new SparseArray<>(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.c.append(i3, new b());
        }
    }

    @Override // xyf.a
    public void flush(int i, int i2, int i3) {
        this.h = i / this.a;
        this.e = new ie0.a(i, i2, i3);
        this.f = new ie0.a(i, this.c.size(), 4);
        this.g = ss1.createForConstantGain(i2, this.c.size());
    }

    @Override // xyf.a
    public void handleBuffer(ByteBuffer byteBuffer) {
        r80.checkStateNotNull(this.e);
        r80.checkStateNotNull(this.f);
        r80.checkStateNotNull(this.g);
        while (byteBuffer.hasRemaining()) {
            this.d.rewind();
            md0.mix(byteBuffer, this.e, this.d, this.f, this.g, 1, false, true);
            this.d.rewind();
            for (int i = 0; i < this.c.size(); i++) {
                b bVar = this.c.get(i);
                bVar.addSample(this.d.getFloat());
                if (bVar.getSampleCount() >= this.h) {
                    this.b.onNewWaveformBar(i, bVar);
                    this.c.put(i, new b());
                }
            }
        }
    }
}
