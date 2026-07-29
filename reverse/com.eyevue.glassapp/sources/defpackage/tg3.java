package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "DataStoreDelegateKt")
public final class tg3 {

    public static final class a extends ah8 implements gm6<Context, List<? extends yf3<Object>>> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final List<yf3<Object>> invoke(@dza Context context) {
            t08.checkNotNullParameter(context, "it");
            return t82.emptyList();
        }
    }

    @dza
    public static final <T> s8d<Context, sg3<T>> dataStore(@dza String str, @dza yie<T> yieVar, @k1b akd<T> akdVar, @dza gm6<? super Context, ? extends List<? extends yf3<T>>> gm6Var, @dza r13 r13Var) {
        t08.checkNotNullParameter(str, "fileName");
        t08.checkNotNullParameter(yieVar, "serializer");
        t08.checkNotNullParameter(gm6Var, "produceMigrations");
        t08.checkNotNullParameter(r13Var, "scope");
        return new zg3(str, new ikb(yieVar), akdVar, gm6Var, r13Var);
    }

    public static /* synthetic */ s8d dataStore$default(String str, yie yieVar, akd akdVar, gm6 gm6Var, r13 r13Var, int i, Object obj) {
        if ((i & 4) != 0) {
            akdVar = null;
        }
        if ((i & 8) != 0) {
            gm6Var = a.a;
        }
        if ((i & 16) != 0) {
            r13Var = s13.CoroutineScope(g84.getIO().plus(pqf.m3872SupervisorJob$default((s68) null, 1, (Object) null)));
        }
        return dataStore(str, yieVar, akdVar, gm6Var, r13Var);
    }
}
