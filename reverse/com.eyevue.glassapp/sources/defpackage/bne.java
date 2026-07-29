package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public interface bne {

    public enum a {
        CRASHLYTICS,
        PERFORMANCE,
        MATT_SAYS_HI;

        public static final /* synthetic */ qv4 e = sv4.enumEntries(values());

        @dza
        public static qv4<a> getEntries() {
            return e;
        }
    }

    public static final class b {

        @dza
        public final String a;

        public b(@dza String str) {
            t08.checkNotNullParameter(str, "sessionId");
            this.a = str;
        }

        public static /* synthetic */ b copy$default(b bVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bVar.a;
            }
            return bVar.copy(str);
        }

        @dza
        public final String component1() {
            return this.a;
        }

        @dza
        public final b copy(@dza String str) {
            t08.checkNotNullParameter(str, "sessionId");
            return new b(str);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && t08.areEqual(this.a, ((b) obj).a);
        }

        @dza
        public final String getSessionId() {
            return this.a;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @dza
        public String toString() {
            return "SessionDetails(sessionId=" + this.a + ')';
        }
    }

    @dza
    a getSessionSubscriberName();

    boolean isDataCollectionEnabled();

    void onSessionChanged(@dza b bVar);
}
