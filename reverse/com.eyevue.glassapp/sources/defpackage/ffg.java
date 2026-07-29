package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ffg {

    @dza
    public static final a a = new a(null);

    public static final class a {

        /* JADX INFO: renamed from: ffg$a$a, reason: collision with other inner class name */
        public static final class C0363a extends ah8 implements gm6<Context, hfg> {
            public final /* synthetic */ Context a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0363a(Context context) {
                super(1);
                this.a = context;
            }

            @Override // defpackage.gm6
            public final hfg invoke(Context context) {
                t08.checkNotNullParameter(context, "it");
                return new hfg(this.a);
            }
        }

        public static final class b extends ah8 implements gm6<Context, ifg> {
            public final /* synthetic */ Context a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Context context) {
                super(1);
                this.a = context;
            }

            @Override // defpackage.gm6
            public final ifg invoke(Context context) {
                t08.checkNotNullParameter(context, "it");
                return new ifg(this.a);
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @k1b
        @nrf({"NewApi", "ClassVerificationFailure"})
        public final ffg obtain(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            ah ahVar = ah.a;
            if (ahVar.adServicesVersion() >= 11) {
                return new lfg(context);
            }
            if (ahVar.adServicesVersion() >= 5) {
                return new nfg(context);
            }
            if (ahVar.adServicesVersion() == 4) {
                return new mfg(context);
            }
            if (ahVar.extServicesVersionS() >= 11) {
                return (ffg) sl0.a.getManager(context, "TopicsManager", new C0363a(context));
            }
            if (ahVar.extServicesVersionS() >= 9) {
                return (ffg) sl0.a.getManager(context, "TopicsManager", new b(context));
            }
            return null;
        }

        private a() {
        }
    }

    @lb8
    @k1b
    @nrf({"NewApi", "ClassVerificationFailure"})
    public static final ffg obtain(@dza Context context) {
        return a.obtain(context);
    }

    @zmd("android.permission.ACCESS_ADSERVICES_TOPICS")
    @k1b
    public abstract Object getTopics(@dza ys6 ys6Var, @dza uy2<? super et6> uy2Var);
}
