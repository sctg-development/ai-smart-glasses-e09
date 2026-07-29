package defpackage;

import com.google.firebase.sessions.b;

/* JADX INFO: loaded from: classes5.dex */
public interface gre {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        private a() {
        }

        @dza
        public final gre getInstance() {
            return ((b) vn5.getApp(fl5.a).get(b.class)).getSharedSessionRepository();
        }
    }

    void appBackground();

    void appForeground();

    boolean isInForeground();
}
