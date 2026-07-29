package androidx.compose.ui.focus;

import defpackage.dza;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.km6;
import defpackage.lb6;
import defpackage.t08;
import defpackage.u1h;
import defpackage.wn6;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    public static final class a implements lb6, wn6 {
        public final /* synthetic */ gm6 a;

        public a(gm6 gm6Var) {
            this.a = gm6Var;
        }

        @Override // defpackage.lb6
        public final /* synthetic */ void apply(i iVar) {
            this.a.invoke(iVar);
        }

        public final boolean equals(@k1b Object obj) {
            if ((obj instanceof lb6) && (obj instanceof wn6)) {
                return t08.areEqual(getFunctionDelegate(), ((wn6) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // defpackage.wn6
        @dza
        public final km6<?> getFunctionDelegate() {
            return this.a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    @dza
    public static final androidx.compose.ui.e focusProperties(@dza androidx.compose.ui.e eVar, @dza gm6<? super i, u1h> gm6Var) {
        return eVar.then(new FocusPropertiesElement(new a(gm6Var)));
    }
}
