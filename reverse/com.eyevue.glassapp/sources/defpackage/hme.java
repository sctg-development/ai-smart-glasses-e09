package defpackage;

import com.google.firebase.sessions.b;

/* JADX INFO: loaded from: classes5.dex */
public interface hme {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        private a() {
        }

        @dza
        public final hme getInstance() {
            return ((b) vn5.getApp(fl5.a).get(b.class)).getSessionFirelogPublisher();
        }
    }

    void mayLogSession(@dza cme cmeVar);
}
