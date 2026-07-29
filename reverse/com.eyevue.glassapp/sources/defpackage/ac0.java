package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
public class ac0 implements qc9 {
    public final b a = new b();
    public final gz6<a, Bitmap> b = new gz6<>();

    @mkh
    public static class a implements rmc {
        public final b a;
        public int b;
        public int c;
        public Bitmap.Config d;

        public a(b bVar) {
            this.a = bVar;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.b == aVar.b && this.c == aVar.c && this.d == aVar.d;
        }

        public int hashCode() {
            int i = ((this.b * 31) + this.c) * 31;
            Bitmap.Config config = this.d;
            return i + (config != null ? config.hashCode() : 0);
        }

        public void init(int i, int i2, Bitmap.Config config) {
            this.b = i;
            this.c = i2;
            this.d = config;
        }

        @Override // defpackage.rmc
        public void offer() {
            this.a.offer(this);
        }

        public String toString() {
            return ac0.a(this.b, this.c, this.d);
        }
    }

    @mkh
    public static class b extends op0<a> {
        @Override // defpackage.op0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        public a d(int i, int i2, Bitmap.Config config) {
            a aVarB = b();
            aVarB.init(i, i2, config);
            return aVarB;
        }
    }

    public static String a(int i, int i2, Bitmap.Config config) {
        return "[" + i + "x" + i2 + "], " + config;
    }

    private static String getBitmapString(Bitmap bitmap) {
        return a(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    @Override // defpackage.qc9
    public Bitmap get(int i, int i2, Bitmap.Config config) {
        return this.b.get(this.a.d(i, i2, config));
    }

    @Override // defpackage.qc9
    public int getSize(Bitmap bitmap) {
        return z8h.getBitmapByteSize(bitmap);
    }

    @Override // defpackage.qc9
    public String logBitmap(Bitmap bitmap) {
        return getBitmapString(bitmap);
    }

    @Override // defpackage.qc9
    public void put(Bitmap bitmap) {
        this.b.put(this.a.d(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()), bitmap);
    }

    @Override // defpackage.qc9
    public Bitmap removeLast() {
        return this.b.removeLast();
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.b;
    }

    @Override // defpackage.qc9
    public String logBitmap(int i, int i2, Bitmap.Config config) {
        return a(i, i2, config);
    }
}
