package defpackage;

import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import android.view.View;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nScrollCapture.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScrollCapture.android.kt\nandroidx/compose/ui/scrollcapture/ScrollCapture\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,238:1\n81#2:239\n107#2,2:240\n1208#3:242\n1187#3,2:243\n637#4:245\n48#4:246\n523#4:247\n1#5:248\n*S KotlinDebug\n*F\n+ 1 ScrollCapture.android.kt\nandroidx/compose/ui/scrollcapture/ScrollCapture\n*L\n54#1:239\n54#1:240,2\n81#1:242\n81#1:243,2\n93#1:245\n93#1:246\n93#1:247\n*E\n"})
@smd(31)
public final class u8e implements em2.a {
    public static final int b = 0;

    @dza
    public final jqa a = o7f.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    public /* synthetic */ class a extends ih implements gm6<v8e, u1h> {
        public a(Object obj) {
            super(1, obj, pqa.class, "add", "add(Ljava/lang/Object;)Z", 8);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(v8e v8eVar) {
            invoke2(v8eVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza v8e v8eVar) {
            ((pqa) this.a).add(v8eVar);
        }
    }

    public static final class b extends ah8 implements gm6<v8e, Comparable<?>> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final Comparable<?> invoke(@dza v8e v8eVar) {
            return Integer.valueOf(v8eVar.getDepth());
        }
    }

    public static final class c extends ah8 implements gm6<v8e, Comparable<?>> {
        public static final c a = new c();

        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final Comparable<?> invoke(@dza v8e v8eVar) {
            return Integer.valueOf(v8eVar.getViewportBoundsInWindow().getHeight());
        }
    }

    private final void setScrollCaptureInProgress(boolean z) {
        this.a.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getScrollCaptureInProgress() {
        return ((Boolean) this.a.getValue()).booleanValue();
    }

    @la4
    public final void onScrollCaptureSearch(@dza View view, @dza wee weeVar, @dza y03 y03Var, @dza Consumer<ScrollCaptureTarget> consumer) {
        pqa pqaVar = new pqa(new v8e[16], 0);
        w8e.a(weeVar.getUnmergedRootSemanticsNode(), 0, new a(pqaVar), 2, null);
        pqaVar.sortWith(wd2.compareBy(b.a, c.a));
        v8e v8eVar = (v8e) (pqaVar.isEmpty() ? null : pqaVar.getContent()[pqaVar.getSize() - 1]);
        if (v8eVar == null) {
            return;
        }
        em2 em2Var = new em2(v8eVar.getNode(), v8eVar.getViewportBoundsInWindow(), s13.CoroutineScope(y03Var), this);
        ocd ocdVarBoundsInRoot = si8.boundsInRoot(v8eVar.getCoordinates());
        long jM4208getTopLeftnOccac = v8eVar.getViewportBoundsInWindow().m4208getTopLeftnOccac();
        ScrollCaptureTarget scrollCaptureTargetA = t8e.a(view, scd.toAndroidRect(su7.roundToIntRect(ocdVarBoundsInRoot)), new Point(gu7.m2079getXimpl(jM4208getTopLeftnOccac), gu7.m2080getYimpl(jM4208getTopLeftnOccac)), r8e.a(em2Var));
        scrollCaptureTargetA.setScrollBounds(scd.toAndroidRect(v8eVar.getViewportBoundsInWindow()));
        consumer.accept(scrollCaptureTargetA);
    }

    @Override // em2.a
    public void onSessionEnded() {
        setScrollCaptureInProgress(false);
    }

    @Override // em2.a
    public void onSessionStarted() {
        setScrollCaptureInProgress(true);
    }
}
