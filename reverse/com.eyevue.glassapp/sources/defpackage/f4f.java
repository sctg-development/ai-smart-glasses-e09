package defpackage;

import android.graphics.Bitmap;
import java.util.NavigableMap;

/* JADX INFO: loaded from: classes4.dex */
@smd(19)
public final class f4f implements qc9 {
    public static final int d = 8;
    public final b a = new b();
    public final gz6<a, Bitmap> b = new gz6<>();
    public final NavigableMap<Integer, Integer> c = new zsc();

    @mkh
    public static final class a implements rmc {
        public final b a;
        public int b;

        public a(b bVar) {
            this.a = bVar;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && this.b == ((a) obj).b;
        }

        public int hashCode() {
            return this.b;
        }

        public void init(int i) {
            this.b = i;
        }

        @Override // defpackage.rmc
        public void offer() {
            this.a.offer(this);
        }

        public String toString() {
            return f4f.a(this.b);
        }
    }

    @mkh
    public static class b extends op0<a> {
        @Override // defpackage.op0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        public a get(int i) {
            a aVar = (a) super.b();
            aVar.init(i);
            return aVar;
        }
    }

    public static String a(int i) {
        return "[" + i + "]";
    }

    private void decrementBitmapOfSize(Integer num) {
        Integer num2 = this.c.get(num);
        if (num2.intValue() == 1) {
            this.c.remove(num);
        } else {
            this.c.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    private static String getBitmapString(Bitmap bitmap) {
        return a(z8h.getBitmapByteSize(bitmap));
    }

    @Override // defpackage.qc9
    @l1b
    public Bitmap get(int i, int i2, Bitmap.Config config) {
        int bitmapByteSize = z8h.getBitmapByteSize(i, i2, config);
        a aVar = this.a.get(bitmapByteSize);
        Integer numCeilingKey = this.c.ceilingKey(Integer.valueOf(bitmapByteSize));
        if (numCeilingKey != null && numCeilingKey.intValue() != bitmapByteSize && numCeilingKey.intValue() <= bitmapByteSize * 8) {
            this.a.offer(aVar);
            aVar = this.a.get(numCeilingKey.intValue());
        }
        Bitmap bitmap = this.b.get(aVar);
        if (bitmap != null) {
            bitmap.reconfigure(i, i2, config);
            decrementBitmapOfSize(numCeilingKey);
        }
        return bitmap;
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
        a aVar = this.a.get(z8h.getBitmapByteSize(bitmap));
        this.b.put(aVar, bitmap);
        Integer num = this.c.get(Integer.valueOf(aVar.b));
        this.c.put(Integer.valueOf(aVar.b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // defpackage.qc9
    @l1b
    public Bitmap removeLast() {
        Bitmap bitmapRemoveLast = this.b.removeLast();
        if (bitmapRemoveLast != null) {
            decrementBitmapOfSize(Integer.valueOf(z8h.getBitmapByteSize(bitmapRemoveLast)));
        }
        return bitmapRemoveLast;
    }

    public String toString() {
        return "SizeStrategy:\n  " + this.b + "\n  SortedSizes" + this.c;
    }

    @Override // defpackage.qc9
    public String logBitmap(int i, int i2, Bitmap.Config config) {
        return a(z8h.getBitmapByteSize(i, i2, config));
    }
}
