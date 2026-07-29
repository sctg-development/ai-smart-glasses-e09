package defpackage;

import com.arthenica.ffmpegkit.StreamInformation;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class gj extends p1i {
    public static String b = "pcm";
    public static String c = "raw";
    public static String d = "ico";
    public static String e = "speex";
    public static String f = "speex-wb";
    public static String g = "lame";
    public static String h = "opus";
    public static String i = "opus-wb";
    public static String j = "speex-wb";

    public static class a extends jk<a, gj> {
        public String i;
        public int j;
        public int k;
        public int l;

        public a(String str) {
            super(new gj(), str);
            this.i = gj.j;
            this.j = 16000;
            this.k = 1;
            this.l = 16;
        }

        @Override // defpackage.jk
        public void a(int i) {
            e(i, "encoding", this.i.getBytes());
            d(i, StreamInformation.KEY_SAMPLE_RATE, Integer.valueOf(this.j));
            d(i, "channels", Integer.valueOf(this.k));
            d(i, "bit_depth", Integer.valueOf(this.l));
            ByteBuffer byteBuffer = this.b;
            d(i, "frame_size", Integer.valueOf(byteBuffer != null ? byteBuffer.capacity() : 0));
        }

        public a bitDepth(int i) {
            this.l = ((Integer) i(Integer.valueOf(this.l), Integer.valueOf(i))).intValue();
            return this;
        }

        public a channels(int i) {
            this.k = ((Integer) i(Integer.valueOf(this.k), Integer.valueOf(i))).intValue();
            return this;
        }

        public a encoding(String str) {
            this.i = (String) i(this.i, str);
            return this;
        }

        @Override // defpackage.jk
        public u2i h() {
            return u2i.AUDIO;
        }

        public a sampleRate(int i) {
            this.j = ((Integer) i(Integer.valueOf(this.j), Integer.valueOf(i))).intValue();
            return this;
        }
    }

    public static a get(String str) {
        return new a(str);
    }

    public static void main(String[] strArr) {
        get("haha").data("111").status(al.BEGIN).bitDepth(1).valid().syncCtrl(1);
    }
}
