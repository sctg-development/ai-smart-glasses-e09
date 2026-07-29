package defpackage;

import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nLazyLayoutMeasureScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutMeasureScope.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScopeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,154:1\n1#2:155\n*E\n"})
@u55
public final class fn8 implements en8, n {
    public static final int e = 0;

    @dza
    public final ym8 a;

    @dza
    public final dof b;

    @dza
    public final an8 c;

    @dza
    public final HashMap<Integer, List<t>> d = new HashMap<>();

    public fn8(@dza ym8 ym8Var, @dza dof dofVar) {
        this.a = ym8Var;
        this.b = dofVar;
        this.c = ym8Var.getItemProvider().invoke();
    }

    @Override // defpackage.cz3
    public float getDensity() {
        return this.b.getDensity();
    }

    @Override // defpackage.ld6
    public float getFontScale() {
        return this.b.getFontScale();
    }

    @Override // defpackage.n08
    @dza
    public ti8 getLayoutDirection() {
        return this.b.getLayoutDirection();
    }

    @Override // defpackage.n08
    public boolean isLookingAhead() {
        return this.b.isLookingAhead();
    }

    @Override // androidx.compose.ui.layout.n
    @dza
    public jy9 layout(int i, int i2, @dza Map<pm, Integer> map, @dza gm6<? super t.a, u1h> gm6Var) {
        return this.b.layout(i, i2, map, gm6Var);
    }

    @Override // defpackage.en8
    @dza
    /* JADX INFO: renamed from: measure-0kLqBqw */
    public List<t> mo1715measure0kLqBqw(int i, long j) {
        List<t> list = this.d.get(Integer.valueOf(i));
        if (list != null) {
            return list;
        }
        Object key = this.c.getKey(i);
        List<fy9> listSubcompose = this.b.subcompose(key, this.a.getContent(i, key, this.c.getContentType(i)));
        int size = listSubcompose.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(listSubcompose.get(i2).mo1911measureBRTryo0(j));
        }
        this.d.put(Integer.valueOf(i), arrayList);
        return arrayList;
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    public int mo641roundToPxR2X_6o(long j) {
        return this.b.mo641roundToPxR2X_6o(j);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    public int mo642roundToPx0680j_4(float f) {
        return this.b.mo642roundToPx0680j_4(f);
    }

    @Override // defpackage.en8, defpackage.ld6
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    public float mo643toDpGaN1DYA(long j) {
        return this.b.mo643toDpGaN1DYA(j);
    }

    @Override // defpackage.en8, defpackage.cz3
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public float mo645toDpu2uoSUM(int i) {
        return this.b.mo645toDpu2uoSUM(i);
    }

    @Override // defpackage.en8, defpackage.cz3
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    public long mo646toDpSizekrfVVM(long j) {
        return this.b.mo646toDpSizekrfVVM(j);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toPx--R2X_6o */
    public float mo647toPxR2X_6o(long j) {
        return this.b.mo647toPxR2X_6o(j);
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toPx-0680j_4 */
    public float mo648toPx0680j_4(float f) {
        return this.b.mo648toPx0680j_4(f);
    }

    @Override // defpackage.cz3
    @dza
    @edf
    public ocd toRect(@dza cg4 cg4Var) {
        return this.b.toRect(cg4Var);
    }

    @Override // defpackage.en8, defpackage.cz3
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    public long mo649toSizeXkaWNTQ(long j) {
        return this.b.mo649toSizeXkaWNTQ(j);
    }

    @Override // defpackage.en8, defpackage.ld6
    /* JADX INFO: renamed from: toSp-0xMU5do */
    public long mo650toSp0xMU5do(float f) {
        return this.b.mo650toSp0xMU5do(f);
    }

    @Override // defpackage.en8, defpackage.cz3
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public long mo651toSpkPz2Gy4(float f) {
        return this.b.mo651toSpkPz2Gy4(f);
    }

    @Override // androidx.compose.ui.layout.n
    @dza
    public jy9 layout(int i, int i2, @dza Map<pm, Integer> map, @k1b gm6<? super hud, u1h> gm6Var, @dza gm6<? super t.a, u1h> gm6Var2) {
        return this.b.layout(i, i2, map, gm6Var, gm6Var2);
    }

    @Override // defpackage.en8, defpackage.cz3
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public float mo644toDpu2uoSUM(float f) {
        return this.b.mo644toDpu2uoSUM(f);
    }

    @Override // defpackage.en8, defpackage.cz3
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public long mo652toSpkPz2Gy4(int i) {
        return this.b.mo652toSpkPz2Gy4(i);
    }
}
