package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nClipScrollableContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipScrollableContainer.kt\nandroidx/compose/foundation/ClipScrollableContainerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,100:1\n148#2:101\n*S KotlinDebug\n*F\n+ 1 ClipScrollableContainer.kt\nandroidx/compose/foundation/ClipScrollableContainerKt\n*L\n63#1:101\n*E\n"})
public final class n22 {
    public static final float a = yf4.m5426constructorimpl(30);

    @dza
    public static final e b;

    @dza
    public static final e c;

    @p9f({"SMAP\nClipScrollableContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipScrollableContainer.kt\nandroidx/compose/foundation/ClipScrollableContainerKt$HorizontalScrollableClipModifier$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
    public static final class a implements lpe {
        @Override // defpackage.lpe
        @dza
        /* JADX INFO: renamed from: createOutline-Pq9zytI */
        public vrb mo3047createOutlinePq9zytI(long j, @dza ti8 ti8Var, @dza cz3 cz3Var) {
            float fMo642roundToPx0680j_4 = cz3Var.mo642roundToPx0680j_4(n22.getMaxSupportedElevation());
            return new vrb.b(new ocd(0.0f, -fMo642roundToPx0680j_4, v3f.m4818getWidthimpl(j), v3f.m4815getHeightimpl(j) + fMo642roundToPx0680j_4));
        }
    }

    @p9f({"SMAP\nClipScrollableContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipScrollableContainer.kt\nandroidx/compose/foundation/ClipScrollableContainerKt$VerticalScrollableClipModifier$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
    public static final class b implements lpe {
        @Override // defpackage.lpe
        @dza
        /* JADX INFO: renamed from: createOutline-Pq9zytI */
        public vrb mo3047createOutlinePq9zytI(long j, @dza ti8 ti8Var, @dza cz3 cz3Var) {
            float fMo642roundToPx0680j_4 = cz3Var.mo642roundToPx0680j_4(n22.getMaxSupportedElevation());
            return new vrb.b(new ocd(-fMo642roundToPx0680j_4, 0.0f, v3f.m4818getWidthimpl(j) + fMo642roundToPx0680j_4, v3f.m4815getHeightimpl(j)));
        }
    }

    static {
        e.a aVar = e.m0;
        b = k22.clip(aVar, new a());
        c = k22.clip(aVar, new b());
    }

    @dza
    @edf
    public static final e clipScrollableContainer(@dza e eVar, @dza xqb xqbVar) {
        return eVar.then(xqbVar == xqb.Vertical ? c : b);
    }

    public static final float getMaxSupportedElevation() {
        return a;
    }
}
