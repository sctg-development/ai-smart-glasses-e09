package defpackage;

import android.adservices.signals.ProtectedSignalsManager;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public abstract class pyc {

    @dza
    public static final a a = new a(null);

    @dza
    public static final String b = "ProtectedSignalsManager";

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @k1b
        @lb8
        @nrf({"NewApi"})
        @s55.c
        public final pyc obtain(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            if (ah.a.adServicesVersion() < 12) {
                return null;
            }
            ProtectedSignalsManager protectedSignalsManager = ProtectedSignalsManager.get(context);
            t08.checkNotNullExpressionValue(protectedSignalsManager, "get(context)");
            return new vyc(protectedSignalsManager);
        }

        private a() {
        }
    }

    @k1b
    @lb8
    @nrf({"NewApi"})
    @s55.c
    public static final pyc obtain(@dza Context context) {
        return a.obtain(context);
    }

    @zmd("android.permission.ACCESS_ADSERVICES_PROTECTED_SIGNALS")
    @k1b
    @s55.c
    public abstract Object updateSignals(@dza b5h b5hVar, @dza uy2<? super u1h> uy2Var);
}
