package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class yi7 {
    public final a a;
    public final a b;

    public static class a {
        public final float a;
        public final String b;

        public a(float f, @l1b String str) {
            this.a = f;
            this.b = str;
        }

        public String toString() {
            return "Dimension{value=" + this.a + ", unit='" + this.b + "'}";
        }
    }

    public yi7(@l1b a aVar, @l1b a aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    public String toString() {
        return "ImageSize{width=" + this.a + ", height=" + this.b + '}';
    }
}
