package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ze {

    @dza
    public static final a a = new a(null);

    public static final class a {

        /* JADX INFO: renamed from: ze$a$a, reason: collision with other inner class name */
        public static final class C0814a extends ah8 implements gm6<Context, bf> {
            public final /* synthetic */ Context a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0814a(Context context) {
                super(1);
                this.a = context;
            }

            @Override // defpackage.gm6
            public final bf invoke(Context context) {
                t08.checkNotNullParameter(context, "it");
                return new bf(this.a);
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @k1b
        @nrf({"NewApi", "ClassVerificationFailure"})
        public final ze obtain(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            ah ahVar = ah.a;
            if (ahVar.adServicesVersion() >= 4) {
                return new ef(context);
            }
            if (ahVar.extServicesVersionS() >= 9) {
                return (ze) sl0.a.getManager(context, "AdIdManager", new C0814a(context));
            }
            return null;
        }

        private a() {
        }
    }

    @lb8
    @k1b
    @nrf({"NewApi", "ClassVerificationFailure"})
    public static final ze obtain(@dza Context context) {
        return a.obtain(context);
    }

    @zmd("android.permission.ACCESS_ADSERVICES_AD_ID")
    @k1b
    public abstract Object getAdId(@dza uy2<? super ye> uy2Var);
}
