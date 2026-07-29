package androidx.compose.foundation.layout;

import defpackage.ah8;
import defpackage.an6;
import defpackage.b65;
import defpackage.cz3;
import defpackage.ddf;
import defpackage.dza;
import defpackage.gm6;
import defpackage.jm2;
import defpackage.k1b;
import defpackage.my2;
import defpackage.ny2;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.qm2;
import defpackage.rk2;
import defpackage.u1h;
import defpackage.wk2;
import defpackage.wm6;
import defpackage.yf4;
import defpackage.yn2;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@b65
public final class j extends o {
    public static final int h = 0;

    @dza
    public static final a g = new a(null);

    @dza
    public static final j i = new j(o.a.Visible, 0, 0, null, null, 30, null);

    @dza
    public static final j j = new j(o.a.Clip, 0, 0, null, null, 30, null);

    @p9f({"SMAP\nFlowLayoutOverflow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayoutOverflow.kt\nandroidx/compose/foundation/layout/ContextualFlowRowOverflow$Companion\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,906:1\n148#2:907\n77#3:908\n1223#4,6:909\n*S KotlinDebug\n*F\n+ 1 FlowLayoutOverflow.kt\nandroidx/compose/foundation/layout/ContextualFlowRowOverflow$Companion\n*L\n457#1:907\n459#1:908\n462#1:909,6\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: androidx.compose.foundation.layout.j$a$a, reason: collision with other inner class name */
        public static final class C0073a extends ah8 implements gm6<p, wm6<? super jm2, ? super Integer, ? extends u1h>> {
            public final /* synthetic */ an6<my2, jm2, Integer, u1h> a;

            /* JADX INFO: renamed from: androidx.compose.foundation.layout.j$a$a$a, reason: collision with other inner class name */
            public static final class C0074a extends ah8 implements wm6<jm2, Integer, u1h> {
                public final /* synthetic */ p a;
                public final /* synthetic */ an6<my2, jm2, Integer, u1h> b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0074a(p pVar, an6<? super my2, ? super jm2, ? super Integer, u1h> an6Var) {
                    super(2);
                    this.a = pVar;
                    this.b = an6Var;
                }

                @Override // defpackage.wm6
                public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
                    invoke(jm2Var, num.intValue());
                    return u1h.a;
                }

                @rk2
                public final void invoke(@k1b jm2 jm2Var, int i) {
                    if ((i & 3) == 2 && jm2Var.getSkipping()) {
                        jm2Var.skipToGroupEnd();
                        return;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(1850548683, i, -1, "androidx.compose.foundation.layout.ContextualFlowRowOverflow.Companion.expandIndicator.<anonymous>.<anonymous> (FlowLayoutOverflow.kt:414)");
                    }
                    this.b.invoke(new ny2(this.a), jm2Var, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0073a(an6<? super my2, ? super jm2, ? super Integer, u1h> an6Var) {
                super(1);
                this.a = an6Var;
            }

            @Override // defpackage.gm6
            @dza
            public final wm6<jm2, Integer, u1h> invoke(@dza p pVar) {
                return wk2.composableLambdaInstance(1850548683, true, new C0074a(pVar, this.a));
            }
        }

        public static final class b extends ah8 implements gm6<p, wm6<? super jm2, ? super Integer, ? extends u1h>> {
            public final /* synthetic */ an6<my2, jm2, Integer, u1h> a;

            /* JADX INFO: renamed from: androidx.compose.foundation.layout.j$a$b$a, reason: collision with other inner class name */
            public static final class C0075a extends ah8 implements wm6<jm2, Integer, u1h> {
                public final /* synthetic */ p a;
                public final /* synthetic */ an6<my2, jm2, Integer, u1h> b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0075a(p pVar, an6<? super my2, ? super jm2, ? super Integer, u1h> an6Var) {
                    super(2);
                    this.a = pVar;
                    this.b = an6Var;
                }

                @Override // defpackage.wm6
                public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
                    invoke(jm2Var, num.intValue());
                    return u1h.a;
                }

                @rk2
                public final void invoke(@k1b jm2 jm2Var, int i) {
                    if ((i & 3) == 2 && jm2Var.getSkipping()) {
                        jm2Var.skipToGroupEnd();
                        return;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(307858874, i, -1, "androidx.compose.foundation.layout.ContextualFlowRowOverflow.Companion.expandOrCollapseIndicator.<anonymous>.<anonymous>.<anonymous> (FlowLayoutOverflow.kt:476)");
                    }
                    this.b.invoke(new ny2(this.a), jm2Var, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(an6<? super my2, ? super jm2, ? super Integer, u1h> an6Var) {
                super(1);
                this.a = an6Var;
            }

            @Override // defpackage.gm6
            @dza
            public final wm6<jm2, Integer, u1h> invoke(@dza p pVar) {
                return wk2.composableLambdaInstance(307858874, true, new C0075a(pVar, this.a));
            }
        }

        public static final class c extends ah8 implements gm6<p, wm6<? super jm2, ? super Integer, ? extends u1h>> {
            public final /* synthetic */ an6<my2, jm2, Integer, u1h> a;

            /* JADX INFO: renamed from: androidx.compose.foundation.layout.j$a$c$a, reason: collision with other inner class name */
            public static final class C0076a extends ah8 implements wm6<jm2, Integer, u1h> {
                public final /* synthetic */ p a;
                public final /* synthetic */ an6<my2, jm2, Integer, u1h> b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0076a(p pVar, an6<? super my2, ? super jm2, ? super Integer, u1h> an6Var) {
                    super(2);
                    this.a = pVar;
                    this.b = an6Var;
                }

                @Override // defpackage.wm6
                public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
                    invoke(jm2Var, num.intValue());
                    return u1h.a;
                }

                @rk2
                public final void invoke(@k1b jm2 jm2Var, int i) {
                    if ((i & 3) == 2 && jm2Var.getSkipping()) {
                        jm2Var.skipToGroupEnd();
                        return;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(897838875, i, -1, "androidx.compose.foundation.layout.ContextualFlowRowOverflow.Companion.expandOrCollapseIndicator.<anonymous>.<anonymous>.<anonymous> (FlowLayoutOverflow.kt:469)");
                    }
                    this.b.invoke(new ny2(this.a), jm2Var, 0);
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(an6<? super my2, ? super jm2, ? super Integer, u1h> an6Var) {
                super(1);
                this.a = an6Var;
            }

            @Override // defpackage.gm6
            @dza
            public final wm6<jm2, Integer, u1h> invoke(@dza p pVar) {
                return wk2.composableLambdaInstance(897838875, true, new C0076a(pVar, this.a));
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @b65
        public static /* synthetic */ void getClip$annotations() {
        }

        @b65
        public static /* synthetic */ void getVisible$annotations() {
        }

        @b65
        @dza
        public final j expandIndicator(@dza an6<? super my2, ? super jm2, ? super Integer, u1h> an6Var) {
            return new j(o.a.ExpandIndicator, 0, 0, new C0073a(an6Var), null, 22, null);
        }

        @b65
        @dza
        @rk2
        /* JADX INFO: renamed from: expandOrCollapseIndicator--jt2gSs, reason: not valid java name */
        public final j m392expandOrCollapseIndicatorjt2gSs(@dza an6<? super my2, ? super jm2, ? super Integer, u1h> an6Var, @dza an6<? super my2, ? super jm2, ? super Integer, u1h> an6Var2, int i, float f, @k1b jm2 jm2Var, int i2, int i3) {
            boolean z = true;
            int i4 = (i3 & 4) != 0 ? 1 : i;
            float fM5426constructorimpl = (i3 & 8) != 0 ? yf4.m5426constructorimpl(0) : f;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1435293820, i2, -1, "androidx.compose.foundation.layout.ContextualFlowRowOverflow.Companion.expandOrCollapseIndicator (FlowLayoutOverflow.kt:457)");
            }
            int iMo642roundToPx0680j_4 = ((cz3) jm2Var.consume(yn2.getLocalDensity())).mo642roundToPx0680j_4(fM5426constructorimpl);
            boolean zChanged = ((((i2 & androidx.mediarouter.media.j.b) ^ 384) > 256 && jm2Var.changed(i4)) || (i2 & 384) == 256) | jm2Var.changed(iMo642roundToPx0680j_4) | ((((i2 & 14) ^ 6) > 4 && jm2Var.changed(an6Var)) || (i2 & 6) == 4);
            if ((((i2 & 112) ^ 48) <= 32 || !jm2Var.changed(an6Var2)) && (i2 & 48) != 32) {
                z = false;
            }
            boolean z2 = zChanged | z;
            Object objRememberedValue = jm2Var.rememberedValue();
            if (z2 || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new j(o.a.ExpandOrCollapseIndicator, i4, iMo642roundToPx0680j_4, new c(an6Var), new b(an6Var2), null);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            j jVar = (j) objRememberedValue;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            return jVar;
        }

        @b65
        @dza
        public final j getClip() {
            return j.j;
        }

        @b65
        @dza
        public final j getVisible() {
            return j.i;
        }

        private a() {
        }
    }

    public /* synthetic */ j(o.a aVar, int i2, int i3, gm6 gm6Var, gm6 gm6Var2, oo3 oo3Var) {
        this(aVar, i2, i3, gm6Var, gm6Var2);
    }

    public /* synthetic */ j(o.a aVar, int i2, int i3, gm6 gm6Var, gm6 gm6Var2, int i4, oo3 oo3Var) {
        this(aVar, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? null : gm6Var, (i4 & 16) != 0 ? null : gm6Var2);
    }

    private j(o.a aVar, int i2, int i3, gm6<? super p, ? extends wm6<? super jm2, ? super Integer, u1h>> gm6Var, gm6<? super p, ? extends wm6<? super jm2, ? super Integer, u1h>> gm6Var2) {
        super(aVar, i2, i3, gm6Var, gm6Var2, null);
    }
}
