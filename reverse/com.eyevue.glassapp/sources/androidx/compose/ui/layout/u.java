package androidx.compose.ui.layout;

import defpackage.ah8;
import defpackage.b99;
import defpackage.dza;
import defpackage.gm6;
import defpackage.gtb;
import defpackage.nu2;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    @dza
    public static final gm6<androidx.compose.ui.graphics.c, u1h> a = a.a;
    public static final long b = nu2.Constraints$default(0, 0, 0, 0, 15, null);

    public static final class a extends ah8 implements gm6<androidx.compose.ui.graphics.c, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza androidx.compose.ui.graphics.c cVar) {
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.ui.graphics.c cVar) {
            invoke2(cVar);
            return u1h.a;
        }
    }

    @dza
    public static final t.a PlacementScope(@dza b99 b99Var) {
        return new j(b99Var);
    }

    @dza
    public static final t.a PlacementScope(@dza gtb gtbVar) {
        return new s(gtbVar);
    }
}
