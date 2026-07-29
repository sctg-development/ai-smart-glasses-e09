package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k30 {

    @dza
    public static final a a = new a(null);

    public static final class a {

        /* JADX INFO: renamed from: k30$a$a, reason: collision with other inner class name */
        public static final class C0461a extends ah8 implements gm6<Context, m30> {
            public final /* synthetic */ Context a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0461a(Context context) {
                super(1);
                this.a = context;
            }

            @Override // defpackage.gm6
            public final m30 invoke(Context context) {
                t08.checkNotNullParameter(context, "it");
                return new m30(this.a);
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @k1b
        @nrf({"NewApi", "ClassVerificationFailure"})
        public final k30 obtain(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            ah ahVar = ah.a;
            if (ahVar.adServicesVersion() >= 4) {
                return new p30(context);
            }
            if (ahVar.extServicesVersionS() >= 9) {
                return (k30) sl0.a.getManager(context, "AppSetIdManager", new C0461a(context));
            }
            return null;
        }

        private a() {
        }
    }

    @lb8
    @k1b
    @nrf({"NewApi", "ClassVerificationFailure"})
    public static final k30 obtain(@dza Context context) {
        return a.obtain(context);
    }

    @k1b
    public abstract Object getAppSetId(@dza uy2<? super j30> uy2Var);
}
