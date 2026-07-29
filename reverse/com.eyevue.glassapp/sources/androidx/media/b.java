package androidx.media;

import android.content.Context;
import android.media.session.MediaSessionManager;
import android.os.Build;
import android.util.Log;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.smd;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final String b = "MediaSessionManager";
    public static final boolean c = Log.isLoggable("MediaSessionManager", 3);
    public static final Object d = new Object();
    public static volatile b e;
    public a a;

    public interface a {
        Context getContext();

        boolean isTrustedForMediaControl(c cVar);
    }

    public interface c {
        String getPackageName();

        int getPid();

        int getUid();
    }

    private b(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new d(context);
        } else {
            this.a = new androidx.media.c(context);
        }
    }

    @kya
    public static b getSessionManager(@kya Context context) {
        b bVar;
        if (context == null) {
            throw new IllegalArgumentException("context cannot be null");
        }
        synchronized (d) {
            try {
                if (e == null) {
                    e = new b(context.getApplicationContext());
                }
                bVar = e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    public Context a() {
        return this.a.getContext();
    }

    public boolean isTrustedForMediaControl(@kya C0142b c0142b) {
        if (c0142b != null) {
            return this.a.isTrustedForMediaControl(c0142b.a);
        }
        throw new IllegalArgumentException("userInfo should not be null");
    }

    /* JADX INFO: renamed from: androidx.media.b$b, reason: collision with other inner class name */
    public static final class C0142b {
        public static final String b = "android.media.session.MediaController";

        @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
        public static final int c = -1;

        @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
        public static final int d = -1;
        public c a;

        public C0142b(@kya String str, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 28) {
                this.a = new d.a(str, i, i2);
            } else {
                this.a = new e.a(str, i, i2);
            }
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof C0142b) {
                return this.a.equals(((C0142b) obj).a);
            }
            return false;
        }

        @kya
        public String getPackageName() {
            return this.a.getPackageName();
        }

        public int getPid() {
            return this.a.getPid();
        }

        public int getUid() {
            return this.a.getUid();
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @smd(28)
        @fpd({fpd.a.LIBRARY})
        public C0142b(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            this.a = new d.a(remoteUserInfo);
        }
    }
}
