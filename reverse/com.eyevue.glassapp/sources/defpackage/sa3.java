package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public abstract class sa3 {

    @dza
    public static final a a = new a(null);

    public static final class a {

        /* JADX INFO: renamed from: sa3$a$a, reason: collision with other inner class name */
        public static final class C0643a extends ah8 implements gm6<Context, ua3> {
            public final /* synthetic */ Context a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0643a(Context context) {
                super(1);
                this.a = context;
            }

            @Override // defpackage.gm6
            public final ua3 invoke(Context context) {
                t08.checkNotNullParameter(context, "it");
                return new ua3(this.a);
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @k1b
        @nrf({"NewApi", "ClassVerificationFailure"})
        public final sa3 obtain(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            ah ahVar = ah.a;
            if (ahVar.adServicesVersion() >= 4) {
                return new xa3(context);
            }
            if (ahVar.extServicesVersionS() >= 9) {
                return (sa3) sl0.a.getManager(context, "CustomAudienceManager", new C0643a(context));
            }
            return null;
        }

        private a() {
        }
    }

    @lb8
    @k1b
    @nrf({"NewApi", "ClassVerificationFailure"})
    public static final sa3 obtain(@dza Context context) {
        return a.obtain(context);
    }

    @s55.a
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    @k1b
    public abstract Object fetchAndJoinCustomAudience(@dza sf5 sf5Var, @dza uy2<? super u1h> uy2Var);

    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    @k1b
    public abstract Object joinCustomAudience(@dza e78 e78Var, @dza uy2<? super u1h> uy2Var);

    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    @k1b
    public abstract Object leaveCustomAudience(@dza sq8 sq8Var, @dza uy2<? super u1h> uy2Var);
}
