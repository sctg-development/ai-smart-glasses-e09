package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public abstract class eg {

    @dza
    public static final a a = new a(null);

    public static final class a {

        /* JADX INFO: renamed from: eg$a$a, reason: collision with other inner class name */
        public static final class C0338a extends ah8 implements gm6<Context, gg> {
            public final /* synthetic */ Context a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0338a(Context context) {
                super(1);
                this.a = context;
            }

            @Override // defpackage.gm6
            public final gg invoke(Context context) {
                t08.checkNotNullParameter(context, "it");
                return new gg(this.a);
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @k1b
        @nrf({"NewApi", "ClassVerificationFailure"})
        public final eg obtain(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            ah ahVar = ah.a;
            if (ahVar.adServicesVersion() >= 4) {
                return new jg(context);
            }
            if (ahVar.extServicesVersionS() >= 9) {
                return (eg) sl0.a.getManager(context, "AdSelectionManager", new C0338a(context));
            }
            return null;
        }

        private a() {
        }
    }

    @lb8
    @k1b
    @nrf({"NewApi", "ClassVerificationFailure"})
    public static final eg obtain(@dza Context context) {
        return a.obtain(context);
    }

    @s55.a
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    @k1b
    public abstract Object getAdSelectionData(@dza gr6 gr6Var, @dza uy2<? super cr6> uy2Var);

    @s55.a
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    @k1b
    public abstract Object persistAdSelectionResult(@dza d9c d9cVar, @dza uy2<? super xg> uy2Var);

    @s55.d
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    @k1b
    public abstract Object reportEvent(@dza nkd nkdVar, @dza uy2<? super u1h> uy2Var);

    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    @k1b
    public abstract Object reportImpression(@dza wkd wkdVar, @dza uy2<? super u1h> uy2Var);

    @s55.a
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    @k1b
    public abstract Object selectAds(@dza dg dgVar, @dza uy2<? super xg> uy2Var);

    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    @k1b
    public abstract Object selectAds(@dza wf wfVar, @dza uy2<? super xg> uy2Var);

    @s55.d
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    @k1b
    public abstract Object updateAdCounterHistogram(@dza x4h x4hVar, @dza uy2<? super u1h> uy2Var);
}
