package defpackage;

import androidx.compose.ui.layout.t;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nMeasuredPage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasuredPage.kt\nandroidx/compose/foundation/pager/MeasuredPage\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n127#1:144\n33#2,6:132\n69#2,4:138\n74#2:143\n1#3:142\n*S KotlinDebug\n*F\n+ 1 MeasuredPage.kt\nandroidx/compose/foundation/pager/MeasuredPage\n*L\n98#1:144\n50#1:132,6\n74#1:138,4\n74#1:143\n*E\n"})
public final class py9 implements iub {
    public static final int o = 8;
    public final int a;
    public final int b;

    @dza
    public final List<t> c;
    public final long d;

    @dza
    public final Object e;

    @k1b
    public final om.b f;

    @k1b
    public final om.c g;

    @dza
    public final ti8 h;
    public final boolean i;
    public final boolean j;
    public final int k;

    @dza
    public final int[] l;
    public int m;
    public int n;

    public /* synthetic */ py9(int i, int i2, List list, long j, Object obj, xqb xqbVar, om.b bVar, om.c cVar, ti8 ti8Var, boolean z, oo3 oo3Var) {
        this(i, i2, list, j, obj, xqbVar, bVar, cVar, ti8Var, z);
    }

    /* JADX INFO: renamed from: copy-4Tuh3kE, reason: not valid java name */
    private final long m3899copy4Tuh3kE(long j, gm6<? super Integer, Integer> gm6Var) {
        int iM2079getXimpl = this.j ? gu7.m2079getXimpl(j) : gm6Var.invoke(Integer.valueOf(gu7.m2079getXimpl(j))).intValue();
        boolean z = this.j;
        int iM2080getYimpl = gu7.m2080getYimpl(j);
        if (z) {
            iM2080getYimpl = gm6Var.invoke(Integer.valueOf(iM2080getYimpl)).intValue();
        }
        return hu7.IntOffset(iM2079getXimpl, iM2080getYimpl);
    }

    private final int getMainAxisSize(t tVar) {
        return this.j ? tVar.getHeight() : tVar.getWidth();
    }

    /* JADX INFO: renamed from: getOffset-Bjo55l4, reason: not valid java name */
    private final long m3900getOffsetBjo55l4(int i) {
        int[] iArr = this.l;
        int i2 = i * 2;
        return hu7.IntOffset(iArr[i2], iArr[i2 + 1]);
    }

    public final void applyScrollDelta(int i) {
        this.m = getOffset() + i;
        int length = this.l.length;
        for (int i2 = 0; i2 < length; i2++) {
            boolean z = this.j;
            if ((z && i2 % 2 == 1) || (!z && i2 % 2 == 0)) {
                int[] iArr = this.l;
                iArr[i2] = iArr[i2] + i;
            }
        }
    }

    public final int getCrossAxisSize() {
        return this.k;
    }

    @Override // defpackage.iub
    public int getIndex() {
        return this.a;
    }

    @Override // defpackage.iub
    @dza
    public Object getKey() {
        return this.e;
    }

    @Override // defpackage.iub
    public int getOffset() {
        return this.m;
    }

    public final int getSize() {
        return this.b;
    }

    public final void place(@dza t.a aVar) {
        if (this.n == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            t tVar = this.c.get(i);
            long jM3900getOffsetBjo55l4 = m3900getOffsetBjo55l4(i);
            if (this.i) {
                jM3900getOffsetBjo55l4 = hu7.IntOffset(this.j ? gu7.m2079getXimpl(jM3900getOffsetBjo55l4) : (this.n - gu7.m2079getXimpl(jM3900getOffsetBjo55l4)) - getMainAxisSize(tVar), this.j ? (this.n - gu7.m2080getYimpl(jM3900getOffsetBjo55l4)) - getMainAxisSize(tVar) : gu7.m2080getYimpl(jM3900getOffsetBjo55l4));
            }
            long jM2083plusqkQi6aY = gu7.m2083plusqkQi6aY(jM3900getOffsetBjo55l4, this.d);
            if (this.j) {
                t.a.m688placeWithLayeraW9wM$default(aVar, tVar, jM2083plusqkQi6aY, 0.0f, (gm6) null, 6, (Object) null);
            } else {
                t.a.m686placeRelativeWithLayeraW9wM$default(aVar, tVar, jM2083plusqkQi6aY, 0.0f, (gm6) null, 6, (Object) null);
            }
        }
    }

    public final void position(int i, int i2, int i3) {
        int width;
        this.m = i;
        this.n = this.j ? i3 : i2;
        List<t> list = this.c;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            t tVar = list.get(i4);
            int i5 = i4 * 2;
            if (this.j) {
                int[] iArr = this.l;
                om.b bVar = this.f;
                if (bVar == null) {
                    throw new IllegalArgumentException("null horizontalAlignment");
                }
                iArr[i5] = bVar.align(tVar.getWidth(), i2, this.h);
                this.l[i5 + 1] = i;
                width = tVar.getHeight();
            } else {
                int[] iArr2 = this.l;
                iArr2[i5] = i;
                int i6 = i5 + 1;
                om.c cVar = this.g;
                if (cVar == null) {
                    throw new IllegalArgumentException("null verticalAlignment");
                }
                iArr2[i6] = cVar.align(tVar.getHeight(), i3);
                width = tVar.getWidth();
            }
            i += width;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private py9(int i, int i2, List<? extends t> list, long j, Object obj, xqb xqbVar, om.b bVar, om.c cVar, ti8 ti8Var, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = list;
        this.d = j;
        this.e = obj;
        this.f = bVar;
        this.g = cVar;
        this.h = ti8Var;
        this.i = z;
        this.j = xqbVar == xqb.Vertical;
        int size = list.size();
        int iMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            t tVar = (t) list.get(i3);
            iMax = Math.max(iMax, !this.j ? tVar.getHeight() : tVar.getWidth());
        }
        this.k = iMax;
        this.l = new int[this.c.size() * 2];
        this.n = Integer.MIN_VALUE;
    }
}
