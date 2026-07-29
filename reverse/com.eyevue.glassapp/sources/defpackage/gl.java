package defpackage;

import com.arthenica.ffmpegkit.StreamInformation;
import java.security.InvalidParameterException;

/* JADX INFO: loaded from: classes5.dex */
public class gl extends p1i {
    public static String b = "h264";
    public static String c = "h264";

    public static class a extends jk<a, gl> {
        public String i;
        public int j;
        public int k;
        public int l;

        public a(String str) {
            super(new gl(), str);
            this.i = gl.c;
            this.j = -1;
            this.k = -1;
            this.l = -1;
        }

        @Override // defpackage.jk
        public void a(int i) {
            e(i, "encoding", this.i.getBytes());
            d(i, "frame_rate", Integer.valueOf(this.j));
            d(i, StreamInformation.KEY_WIDTH, Integer.valueOf(this.k));
            d(i, StreamInformation.KEY_HEIGHT, Integer.valueOf(this.l));
        }

        public a encoding(String str) {
            this.i = (String) i(this.i, str);
            return this;
        }

        public a frameRate(int i) {
            this.j = ((Integer) i(Integer.valueOf(this.j), Integer.valueOf(i))).intValue();
            return this;
        }

        @Override // defpackage.jk
        public u2i h() {
            return u2i.VIDEO;
        }

        public a height(int i) {
            this.l = ((Integer) i(Integer.valueOf(this.l), Integer.valueOf(i))).intValue();
            return this;
        }

        @Override // defpackage.jk
        public gl valid() {
            super.valid();
            if (this.j == -1 || this.k == -1 || this.l == -1) {
                throw new InvalidParameterException();
            }
            return (gl) this.h;
        }

        public a width(int i) {
            this.k = ((Integer) i(Integer.valueOf(this.k), Integer.valueOf(i))).intValue();
            return this;
        }
    }

    public static a get(String str) {
        return new a(str);
    }

    public static void main(String[] strArr) {
        get("video").data("").frameRate(1).valid();
    }
}
