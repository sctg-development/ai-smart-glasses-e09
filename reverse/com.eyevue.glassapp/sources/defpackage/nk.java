package defpackage;

import com.arthenica.ffmpegkit.StreamInformation;

/* JADX INFO: loaded from: classes5.dex */
public class nk extends p1i {
    public static String b = "jpg";
    public static String c = "jpeg";
    public static String d = "png";
    public static String e = "bmp";
    public static String f = "webp";
    public static String g = "tiff";
    public static String h = "jpg";

    public static class b extends jk<b, nk> {
        public String i;
        public int j;
        public int k;
        public int l;

        private b(String str) {
            super(new nk(), str);
            this.i = nk.h;
            this.j = 0;
            this.k = 0;
            this.l = 0;
        }

        @Override // defpackage.jk
        public void a(int i) {
            e(i, "encoding", this.i.getBytes());
            int i2 = this.j;
            if (i2 != 0) {
                d(i, StreamInformation.KEY_WIDTH, Integer.valueOf(i2));
            }
            int i3 = this.k;
            if (i3 != 0) {
                d(i, StreamInformation.KEY_HEIGHT, Integer.valueOf(i3));
            }
            int i4 = this.l;
            if (i4 != 0) {
                d(i, "dims", Integer.valueOf(i4));
            }
        }

        public b dims(int i) {
            this.l = ((Integer) i(Integer.valueOf(this.l), Integer.valueOf(i))).intValue();
            return this;
        }

        public b encoding(String str) {
            this.i = (String) i(this.i, str);
            return this;
        }

        @Override // defpackage.jk
        public u2i h() {
            return u2i.IMAGE;
        }

        public b height(int i) {
            this.k = ((Integer) i(Integer.valueOf(this.k), Integer.valueOf(i))).intValue();
            return this;
        }

        public b width(int i) {
            this.j = ((Integer) i(Integer.valueOf(this.j), Integer.valueOf(i))).intValue();
            return this;
        }
    }

    public static b get(String str) {
        return new b(str);
    }
}
