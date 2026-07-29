package defpackage;

import androidx.compose.foundation.lazy.layout.b;
import androidx.compose.ui.layout.t;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nLazyGridMeasuredItemProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasuredItemProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
public abstract class pl8 implements hn8<nl8> {
    public static final int d = 0;

    @dza
    public final dl8 a;

    @dza
    public final en8 b;
    public final int c;

    @u55
    public pl8(@dza dl8 dl8Var, @dza en8 en8Var, int i) {
        this.a = dl8Var;
        this.b = en8Var;
        this.c = i;
    }

    @dza
    /* JADX INFO: renamed from: createItem-O3s9Psw */
    public abstract nl8 mo2484createItemO3s9Psw(int i, @dza Object obj, @k1b Object obj2, int i2, int i3, @dza List<? extends t> list, long j, int i4, int i5);

    @dza
    /* JADX INFO: renamed from: getAndMeasure-m8Kt_7k, reason: not valid java name */
    public final nl8 m3868getAndMeasurem8Kt_7k(int i, long j, int i2, int i3, int i4) {
        int iM2963getMinHeightimpl;
        Object key = this.a.getKey(i);
        Object contentType = this.a.getContentType(i);
        List<t> listMo1715measure0kLqBqw = this.b.mo1715measure0kLqBqw(i, j);
        if (ku2.m2960getHasFixedWidthimpl(j)) {
            iM2963getMinHeightimpl = ku2.m2964getMinWidthimpl(j);
        } else {
            if (!ku2.m2959getHasFixedHeightimpl(j)) {
                throw new IllegalArgumentException("does not have fixed height");
            }
            iM2963getMinHeightimpl = ku2.m2963getMinHeightimpl(j);
        }
        return mo2484createItemO3s9Psw(i, key, contentType, iM2963getMinHeightimpl, i4, listMo1715measure0kLqBqw, j, i2, i3);
    }

    @dza
    public final b getKeyIndexMap() {
        return this.a.getKeyIndexMap();
    }

    @Override // defpackage.hn8
    @dza
    /* JADX INFO: renamed from: getAndMeasure--hBUhpc */
    public nl8 mo2217getAndMeasurehBUhpc(int i, int i2, int i3, long j) {
        return m3868getAndMeasurem8Kt_7k(i, j, i2, i3, this.c);
    }
}
