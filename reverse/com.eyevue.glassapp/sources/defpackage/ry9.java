package defpackage;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ry9 {

    @dza
    public static final a a = new a(null);
    public static final int b = 0;
    public static final int c = 1;

    public static final class a {

        /* JADX INFO: renamed from: ry9$a$a, reason: collision with other inner class name */
        public static final class C0634a extends ah8 implements gm6<Context, ty9> {
            public final /* synthetic */ Context a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0634a(Context context) {
                super(1);
                this.a = context;
            }

            @Override // defpackage.gm6
            public final ty9 invoke(Context context) {
                t08.checkNotNullParameter(context, "it");
                return new ty9(this.a);
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @k1b
        @nrf({"NewApi", "ClassVerificationFailure"})
        public final ry9 obtain(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            StringBuilder sb = new StringBuilder();
            sb.append("AdServicesInfo.version=");
            ah ahVar = ah.a;
            sb.append(ahVar.adServicesVersion());
            if (ahVar.adServicesVersion() >= 5) {
                return new wy9(context);
            }
            if (ahVar.extServicesVersionS() >= 9) {
                return (ry9) sl0.a.getManager(context, "MeasurementManager", new C0634a(context));
            }
            return null;
        }

        private a() {
        }
    }

    @lb8
    @k1b
    @nrf({"NewApi", "ClassVerificationFailure"})
    public static final ry9 obtain(@dza Context context) {
        return a.obtain(context);
    }

    @k1b
    public abstract Object deleteRegistrations(@dza sy3 sy3Var, @dza uy2<? super u1h> uy2Var);

    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    @k1b
    public abstract Object getMeasurementApiStatus(@dza uy2<? super Integer> uy2Var);

    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    @k1b
    public abstract Object registerSource(@dza Uri uri, @k1b InputEvent inputEvent, @dza uy2<? super u1h> uy2Var);

    @s55.e
    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    @k1b
    public abstract Object registerSource(@dza z9f z9fVar, @dza uy2<? super u1h> uy2Var);

    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    @k1b
    public abstract Object registerTrigger(@dza Uri uri, @dza uy2<? super u1h> uy2Var);

    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    @k1b
    public abstract Object registerWebSource(@dza dqh dqhVar, @dza uy2<? super u1h> uy2Var);

    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    @k1b
    public abstract Object registerWebTrigger(@dza mqh mqhVar, @dza uy2<? super u1h> uy2Var);
}
