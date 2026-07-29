package defpackage;

import com.arthenica.ffmpegkit.MediaInformation;

/* JADX INFO: loaded from: classes5.dex */
public class fl extends p1i {
    public static String b = "utf8";
    public static String c = "gbk";
    public static String d = "gb2312";
    public static String e = "utf8";
    public static String f = "raw";
    public static String g = "gzip";
    public static String h = "raw";
    public static String i = "plain";
    public static String j = "json";
    public static String k = "xml";
    public static String l = "plain";

    public static class b extends jk<b, fl> {
        public String i;
        public String j;
        public String k;

        private b(String str) {
            super(new fl(), str);
            this.i = fl.e;
            this.j = fl.h;
            this.k = fl.l;
        }

        @Override // defpackage.jk
        public void a(int i) {
            e(i, "encoding", this.i.getBytes());
            e(i, "compress", this.j.getBytes());
            e(i, MediaInformation.KEY_FORMAT_PROPERTIES, this.k.getBytes());
        }

        public b compress(String str) {
            this.j = (String) i(this.j, str);
            return this;
        }

        public b encoding(String str) {
            this.i = (String) i(this.i, str);
            return this;
        }

        public b format(String str) {
            this.k = (String) i(this.k, str);
            return this;
        }

        @Override // defpackage.jk
        public u2i h() {
            return u2i.TEXT;
        }
    }

    public static b get(String str) {
        return new b(str);
    }

    public static void main(String[] strArr) {
        get("text").data("").compress(g).valid();
    }
}
