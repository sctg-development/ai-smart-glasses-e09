package androidx.compose.foundation.layout;

import defpackage.ah8;
import defpackage.cyh;
import defpackage.dza;
import defpackage.edf;
import defpackage.gha;
import defpackage.gu7;
import defpackage.hu7;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.om;
import defpackage.oo3;
import defpackage.t08;
import defpackage.t64;
import defpackage.ti8;
import defpackage.wm6;
import defpackage.xu7;

/* JADX INFO: loaded from: classes.dex */
final class WrapContentElement extends gha<cyh> {

    @dza
    public static final a C = new a(null);

    @dza
    public final t64 c;
    public final boolean d;

    @dza
    public final wm6<xu7, ti8, gu7> e;

    @dza
    public final Object f;

    @dza
    public final String m;

    public static final class a {

        /* JADX INFO: renamed from: androidx.compose.foundation.layout.WrapContentElement$a$a, reason: collision with other inner class name */
        public static final class C0063a extends ah8 implements wm6<xu7, ti8, gu7> {
            public final /* synthetic */ om.c a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0063a(om.c cVar) {
                super(2);
                this.a = cVar;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ gu7 invoke(xu7 xu7Var, ti8 ti8Var) {
                return gu7.m2070boximpl(m336invoke5SAbXVA(xu7Var.m5252unboximpl(), ti8Var));
            }

            /* JADX INFO: renamed from: invoke-5SAbXVA, reason: not valid java name */
            public final long m336invoke5SAbXVA(long j, @dza ti8 ti8Var) {
                return hu7.IntOffset(0, this.a.align(0, xu7.m5247getHeightimpl(j)));
            }
        }

        public static final class b extends ah8 implements wm6<xu7, ti8, gu7> {
            public final /* synthetic */ om a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(om omVar) {
                super(2);
                this.a = omVar;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ gu7 invoke(xu7 xu7Var, ti8 ti8Var) {
                return gu7.m2070boximpl(m337invoke5SAbXVA(xu7Var.m5252unboximpl(), ti8Var));
            }

            /* JADX INFO: renamed from: invoke-5SAbXVA, reason: not valid java name */
            public final long m337invoke5SAbXVA(long j, @dza ti8 ti8Var) {
                return this.a.mo2526alignKFBX0sM(xu7.b.m5253getZeroYbymL2g(), j, ti8Var);
            }
        }

        public static final class c extends ah8 implements wm6<xu7, ti8, gu7> {
            public final /* synthetic */ om.b a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(om.b bVar) {
                super(2);
                this.a = bVar;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ gu7 invoke(xu7 xu7Var, ti8 ti8Var) {
                return gu7.m2070boximpl(m338invoke5SAbXVA(xu7Var.m5252unboximpl(), ti8Var));
            }

            /* JADX INFO: renamed from: invoke-5SAbXVA, reason: not valid java name */
            public final long m338invoke5SAbXVA(long j, @dza ti8 ti8Var) {
                return hu7.IntOffset(this.a.align(0, xu7.m5248getWidthimpl(j), ti8Var), 0);
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        @edf
        public final WrapContentElement height(@dza om.c cVar, boolean z) {
            return new WrapContentElement(t64.Vertical, z, new C0063a(cVar), cVar, "wrapContentHeight");
        }

        @dza
        @edf
        public final WrapContentElement size(@dza om omVar, boolean z) {
            return new WrapContentElement(t64.Both, z, new b(omVar), omVar, "wrapContentSize");
        }

        @dza
        @edf
        public final WrapContentElement width(@dza om.b bVar, boolean z) {
            return new WrapContentElement(t64.Horizontal, z, new c(bVar), bVar, "wrapContentWidth");
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WrapContentElement(@dza t64 t64Var, boolean z, @dza wm6<? super xu7, ? super ti8, gu7> wm6Var, @dza Object obj, @dza String str) {
        this.c = t64Var;
        this.d = z;
        this.e = wm6Var;
        this.f = obj;
        this.m = str;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WrapContentElement.class != obj.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) obj;
        return this.c == wrapContentElement.c && this.d == wrapContentElement.d && t08.areEqual(this.f, wrapContentElement.f);
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (((this.c.hashCode() * 31) + Boolean.hashCode(this.d)) * 31) + this.f.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName(this.m);
        ms7Var.getProperties().set("align", this.f);
        ms7Var.getProperties().set("unbounded", Boolean.valueOf(this.d));
    }

    @Override // defpackage.gha
    @dza
    public cyh create() {
        return new cyh(this.c, this.d, this.e);
    }

    @Override // defpackage.gha
    public void update(@dza cyh cyhVar) {
        cyhVar.setDirection(this.c);
        cyhVar.setUnbounded(this.d);
        cyhVar.setAlignmentCallback(this.e);
    }
}
