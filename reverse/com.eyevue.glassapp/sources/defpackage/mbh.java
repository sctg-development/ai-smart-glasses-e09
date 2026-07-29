package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class mbh extends obh implements Iterable<obh>, cc8 {
    public static final int M = 0;
    public final float C;
    public final float F;

    @dza
    public final List<r2c> H;

    @dza
    public final List<obh> L;

    @dza
    public final String b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float m;

    public static final class a implements Iterator<obh>, cc8 {

        @dza
        public final Iterator<obh> a;

        public a(mbh mbhVar) {
            this.a = mbhVar.L.iterator();
        }

        @dza
        public final Iterator<obh> getIt() {
            return this.a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        @dza
        public obh next() {
            return this.a.next();
        }
    }

    public mbh() {
        this(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 1023, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof mbh)) {
            mbh mbhVar = (mbh) obj;
            return t08.areEqual(this.b, mbhVar.b) && this.c == mbhVar.c && this.d == mbhVar.d && this.e == mbhVar.e && this.f == mbhVar.f && this.m == mbhVar.m && this.C == mbhVar.C && this.F == mbhVar.F && t08.areEqual(this.H, mbhVar.H) && t08.areEqual(this.L, mbhVar.L);
        }
        return false;
    }

    @dza
    public final obh get(int i) {
        return this.L.get(i);
    }

    @dza
    public final List<r2c> getClipPathData() {
        return this.H;
    }

    @dza
    public final String getName() {
        return this.b;
    }

    public final float getPivotX() {
        return this.d;
    }

    public final float getPivotY() {
        return this.e;
    }

    public final float getRotation() {
        return this.c;
    }

    public final float getScaleX() {
        return this.f;
    }

    public final float getScaleY() {
        return this.m;
    }

    public final int getSize() {
        return this.L.size();
    }

    public final float getTranslationX() {
        return this.C;
    }

    public final float getTranslationY() {
        return this.F;
    }

    public int hashCode() {
        return (((((((((((((((((this.b.hashCode() * 31) + Float.hashCode(this.c)) * 31) + Float.hashCode(this.d)) * 31) + Float.hashCode(this.e)) * 31) + Float.hashCode(this.f)) * 31) + Float.hashCode(this.m)) * 31) + Float.hashCode(this.C)) * 31) + Float.hashCode(this.F)) * 31) + this.H.hashCode()) * 31) + this.L.hashCode();
    }

    @Override // java.lang.Iterable
    @dza
    public Iterator<obh> iterator() {
        return new a(this);
    }

    public /* synthetic */ mbh(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, List list2, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? 0.0f : f2, (i & 8) != 0 ? 0.0f : f3, (i & 16) != 0 ? 1.0f : f4, (i & 32) == 0 ? f5 : 1.0f, (i & 64) != 0 ? 0.0f : f6, (i & 128) == 0 ? f7 : 0.0f, (i & 256) != 0 ? nbh.getEmptyPath() : list, (i & 512) != 0 ? t82.emptyList() : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public mbh(@dza String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, @dza List<? extends r2c> list, @dza List<? extends obh> list2) {
        super(null);
        this.b = str;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.m = f5;
        this.C = f6;
        this.F = f7;
        this.H = list;
        this.L = list2;
    }
}
