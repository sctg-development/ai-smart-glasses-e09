package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.focus.i;
import androidx.compose.ui.focus.k;
import androidx.compose.ui.focus.l;
import androidx.compose.ui.focus.m;

/* JADX INFO: loaded from: classes.dex */
public final class fb6 {

    public static final class a extends ah8 implements gm6<i, u1h> {
        public final /* synthetic */ gb6 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(gb6 gb6Var) {
            super(1);
            this.a = gb6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(i iVar) {
            invoke2(iVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza i iVar) {
            this.a.apply(iVar);
        }
    }

    public static final class b extends ah8 implements gm6<i, u1h> {
        public final /* synthetic */ gb6 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(gb6 gb6Var) {
            super(1);
            this.a = gb6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(i iVar) {
            invoke2(iVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza i iVar) {
            this.a.apply(iVar);
        }
    }

    @qz3(message = "Use focusProperties() instead", replaceWith = @bkd(expression = "this.focusProperties(focusOrderReceiver)", imports = {"androidx.compose.ui.focus.focusProperties"}))
    @dza
    public static final e focusOrder(@dza e eVar, @dza gm6<? super db6, u1h> gm6Var) {
        return k.focusProperties(eVar, new a(new gb6(gm6Var)));
    }

    @qz3(message = "Use focusRequester() instead", replaceWith = @bkd(expression = "this.focusRequester(focusRequester)", imports = {"androidx.compose.ui.focus.focusRequester"}))
    @dza
    public static final e focusOrder(@dza e eVar, @dza l lVar) {
        return m.focusRequester(eVar, lVar);
    }

    @qz3(message = "Use focusProperties() and focusRequester() instead", replaceWith = @bkd(expression = "this.focusRequester(focusRequester).focusProperties(focusOrderReceiver)", imports = {"androidx.compose.ui.focus.focusProperties, androidx.compose.ui.focus.focusRequester"}))
    @dza
    public static final e focusOrder(@dza e eVar, @dza l lVar, @dza gm6<? super db6, u1h> gm6Var) {
        return k.focusProperties(m.focusRequester(eVar, lVar), new b(new gb6(gm6Var)));
    }
}
