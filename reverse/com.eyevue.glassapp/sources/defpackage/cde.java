package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class cde {

    public static final class a extends ah8 implements gm6<dfe, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(dfe dfeVar) {
            invoke2(dfeVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza dfe dfeVar) {
            afe.selectableGroup(dfeVar);
        }
    }

    @dza
    @edf
    public static final e selectableGroup(@dza e eVar) {
        return pee.semantics$default(eVar, false, a.a, 1, null);
    }
}
