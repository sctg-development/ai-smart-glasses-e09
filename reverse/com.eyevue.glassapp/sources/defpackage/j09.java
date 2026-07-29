package defpackage;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: classes5.dex */
@p3f
public final class j09 implements ooe {

    @dza
    public static final a b = new a(null);

    @dza
    @Deprecated
    public static final String c = "firebase_sessions_enabled";

    @dza
    @Deprecated
    public static final String d = "firebase_sessions_sessions_restart_timeout";

    @dza
    @Deprecated
    public static final String e = "firebase_sessions_sampling_rate";
    public final Bundle a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    @ip7
    public j09(@dza Context context) {
        t08.checkNotNullParameter(context, "appContext");
        Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        this.a = bundle == null ? Bundle.EMPTY : bundle;
    }

    @Override // defpackage.ooe
    @k1b
    public Double getSamplingRate() {
        if (this.a.containsKey(e)) {
            return Double.valueOf(this.a.getDouble(e));
        }
        return null;
    }

    @Override // defpackage.ooe
    @k1b
    public Boolean getSessionEnabled() {
        if (this.a.containsKey(c)) {
            return Boolean.valueOf(this.a.getBoolean(c));
        }
        return null;
    }

    @Override // defpackage.ooe
    @k1b
    /* JADX INFO: renamed from: getSessionRestartTimeout-FghU774, reason: not valid java name */
    public dl4 mo2407getSessionRestartTimeoutFghU774() {
        if (this.a.containsKey(d)) {
            return dl4.m1357boximpl(hl4.toDuration(this.a.getInt(d), nl4.SECONDS));
        }
        return null;
    }

    @Override // defpackage.ooe
    public boolean isSettingsStale() {
        return ooe.a.isSettingsStale(this);
    }

    @Override // defpackage.ooe
    @k1b
    public Object updateSettings(@dza uy2<? super u1h> uy2Var) {
        return ooe.a.updateSettings(this, uy2Var);
    }
}
