package defpackage;

import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyLayoutMeasureScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutMeasureScope.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,154:1\n1#2:155\n168#3:156\n168#3:157\n482#3:158\n198#4:159\n*S KotlinDebug\n*F\n+ 1 LazyLayoutMeasureScope.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope\n*L\n74#1:156\n77#1:157\n89#1:158\n96#1:159\n*E\n"})
@edf
@u55
public interface en8 extends n {
    @dza
    /* JADX INFO: renamed from: measure-0kLqBqw, reason: not valid java name */
    List<t> mo1715measure0kLqBqw(int i, long j);

    @Override // defpackage.ld6
    @edf
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    default float mo643toDpGaN1DYA(long j) {
        if (f7g.m1773equalsimpl0(d7g.m1255getTypeUIouoOA(j), f7g.b.m1778getSpUIouoOA())) {
            return yf4.m5426constructorimpl(d7g.m1256getValueimpl(j) * getFontScale());
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo645toDpu2uoSUM(int i) {
        return yf4.m5426constructorimpl(i / getDensity());
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    default long mo646toDpSizekrfVVM(long j) {
        return j != rp7.d ? ag4.m130DpSizeYgX7TsA(mo644toDpu2uoSUM(v3f.m4818getWidthimpl(j)), mo644toDpu2uoSUM(v3f.m4815getHeightimpl(j))) : dg4.b.m1342getUnspecifiedMYxV2XQ();
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    default long mo649toSizeXkaWNTQ(long j) {
        return j != rp7.d ? c4f.Size(mo648toPx0680j_4(dg4.m1333getWidthD9Ej5fM(j)), mo648toPx0680j_4(dg4.m1331getHeightD9Ej5fM(j))) : v3f.b.m4826getUnspecifiedNHjbRc();
    }

    @Override // defpackage.ld6
    @edf
    /* JADX INFO: renamed from: toSp-0xMU5do */
    default long mo650toSp0xMU5do(float f) {
        return e7g.getSp(f / getFontScale());
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    default long mo651toSpkPz2Gy4(float f) {
        return e7g.getSp(f / (getFontScale() * getDensity()));
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    default long mo652toSpkPz2Gy4(int i) {
        return e7g.getSp(i / (getFontScale() * getDensity()));
    }

    @Override // defpackage.cz3
    @edf
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo644toDpu2uoSUM(float f) {
        return yf4.m5426constructorimpl(f / getDensity());
    }
}
