package defpackage;

import android.os.Bundle;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
public final class n1a {
    public static final String b = "timestamp";
    public static final String c = "playbackState";
    public static final String d = "contentPosition";
    public static final String e = "contentDuration";
    public static final String f = "extras";
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public static final int j = 3;
    public static final int k = 4;
    public static final int l = 5;
    public static final int m = 6;
    public static final int n = 7;
    public static final String o = "android.media.status.extra.HTTP_STATUS_CODE";
    public static final String p = "android.media.status.extra.HTTP_RESPONSE_HEADERS";
    public final Bundle a;

    public n1a(Bundle bundle) {
        this.a = bundle;
    }

    public static n1a fromBundle(Bundle bundle) {
        if (bundle != null) {
            return new n1a(bundle);
        }
        return null;
    }

    private static String playbackStateToString(int i2) {
        switch (i2) {
            case 0:
                return "pending";
            case 1:
                return "playing";
            case 2:
                return "paused";
            case 3:
                return "buffering";
            case 4:
                return "finished";
            case 5:
                return "canceled";
            case 6:
                return s18.u;
            case 7:
                return "error";
            default:
                return Integer.toString(i2);
        }
    }

    public Bundle asBundle() {
        return this.a;
    }

    public long getContentDuration() {
        return this.a.getLong(e, -1L);
    }

    public long getContentPosition() {
        return this.a.getLong(d, -1L);
    }

    public Bundle getExtras() {
        return this.a.getBundle("extras");
    }

    public int getPlaybackState() {
        return this.a.getInt(c, 7);
    }

    public long getTimestamp() {
        return this.a.getLong("timestamp");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("MediaItemStatus{ ");
        sb.append("timestamp=");
        wbg.formatDuration(SystemClock.elapsedRealtime() - getTimestamp(), sb);
        sb.append(" ms ago");
        sb.append(", playbackState=");
        sb.append(playbackStateToString(getPlaybackState()));
        sb.append(", contentPosition=");
        sb.append(getContentPosition());
        sb.append(", contentDuration=");
        sb.append(getContentDuration());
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
            setPlaybackState(i);
        }

        public n1a build() {
            return new n1a(this.a);
        }

        public a setContentDuration(long j) {
            this.a.putLong(n1a.e, j);
            return this;
        }

        public a setContentPosition(long j) {
            this.a.putLong(n1a.d, j);
            return this;
        }

        public a setExtras(Bundle bundle) {
            this.a.putBundle("extras", bundle);
            return this;
        }

        public a setPlaybackState(int i) {
            this.a.putInt(n1a.c, i);
            return this;
        }

        public a setTimestamp(long j) {
            this.a.putLong("timestamp", j);
            return this;
        }

        public a(n1a n1aVar) {
            if (n1aVar != null) {
                this.a = new Bundle(n1aVar.a);
                return;
            }
            throw new IllegalArgumentException("status must not be null");
        }
    }
}
