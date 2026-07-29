package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: loaded from: classes3.dex */
public final class p8a {
    public static final String b = "timestamp";
    public static final String c = "sessionState";
    public static final String d = "queuePaused";
    public static final String e = "extras";
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;
    public final Bundle a;

    public p8a(Bundle bundle) {
        this.a = bundle;
    }

    public static p8a fromBundle(Bundle bundle) {
        if (bundle != null) {
            return new p8a(bundle);
        }
        return null;
    }

    private static String sessionStateToString(int i) {
        if (i == 0) {
            return AppMeasurementSdk.ConditionalUserProperty.ACTIVE;
        }
        if (i != 1) {
            return i != 2 ? Integer.toString(i) : s18.u;
        }
        return "ended";
    }

    public Bundle asBundle() {
        return this.a;
    }

    public Bundle getExtras() {
        return this.a.getBundle("extras");
    }

    public int getSessionState() {
        return this.a.getInt(c, 2);
    }

    public long getTimestamp() {
        return this.a.getLong("timestamp");
    }

    public boolean isQueuePaused() {
        return this.a.getBoolean(d);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("MediaSessionStatus{ ");
        sb.append("timestamp=");
        wbg.formatDuration(SystemClock.elapsedRealtime() - getTimestamp(), sb);
        sb.append(" ms ago");
        sb.append(", sessionState=");
        sb.append(sessionStateToString(getSessionState()));
        sb.append(", queuePaused=");
        sb.append(isQueuePaused());
        sb.append(", extras=");
        sb.append(getExtras());
        sb.append(" }");
        return sb.toString();
    }

    public static final class a {
        public final Bundle a;

        public a(int i) {
            this.a = new Bundle();
            setTimestamp(SystemClock.elapsedRealtime());
            setSessionState(i);
        }

        public p8a build() {
            return new p8a(this.a);
        }

        public a setExtras(Bundle bundle) {
            this.a.putBundle("extras", bundle);
            return this;
        }

        public a setQueuePaused(boolean z) {
            this.a.putBoolean(p8a.d, z);
            return this;
        }

        public a setSessionState(int i) {
            this.a.putInt(p8a.c, i);
            return this;
        }

        public a setTimestamp(long j) {
            this.a.putLong("timestamp", j);
            return this;
        }

        public a(p8a p8aVar) {
            if (p8aVar != null) {
                this.a = new Bundle(p8aVar.a);
                return;
            }
            throw new IllegalArgumentException("status must not be null");
        }
    }
}
