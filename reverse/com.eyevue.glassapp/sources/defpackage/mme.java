package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class mme {

    @dza
    public final String a;

    @dza
    public final String b;
    public final int c;
    public final long d;

    @dza
    public final hf3 e;

    @dza
    public final String f;

    @dza
    public final String g;

    public mme(@dza String str, @dza String str2, int i, long j, @dza hf3 hf3Var, @dza String str3, @dza String str4) {
        t08.checkNotNullParameter(str, "sessionId");
        t08.checkNotNullParameter(str2, "firstSessionId");
        t08.checkNotNullParameter(hf3Var, "dataCollectionStatus");
        t08.checkNotNullParameter(str3, "firebaseInstallationId");
        t08.checkNotNullParameter(str4, "firebaseAuthenticationToken");
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = hf3Var;
        this.f = str3;
        this.g = str4;
    }

    @dza
    public final String component1() {
        return this.a;
    }

    @dza
    public final String component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final long component4() {
        return this.d;
    }

    @dza
    public final hf3 component5() {
        return this.e;
    }

    @dza
    public final String component6() {
        return this.f;
    }

    @dza
    public final String component7() {
        return this.g;
    }

    @dza
    public final mme copy(@dza String str, @dza String str2, int i, long j, @dza hf3 hf3Var, @dza String str3, @dza String str4) {
        t08.checkNotNullParameter(str, "sessionId");
        t08.checkNotNullParameter(str2, "firstSessionId");
        t08.checkNotNullParameter(hf3Var, "dataCollectionStatus");
        t08.checkNotNullParameter(str3, "firebaseInstallationId");
        t08.checkNotNullParameter(str4, "firebaseAuthenticationToken");
        return new mme(str, str2, i, j, hf3Var, str3, str4);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mme)) {
            return false;
        }
        mme mmeVar = (mme) obj;
        return t08.areEqual(this.a, mmeVar.a) && t08.areEqual(this.b, mmeVar.b) && this.c == mmeVar.c && this.d == mmeVar.d && t08.areEqual(this.e, mmeVar.e) && t08.areEqual(this.f, mmeVar.f) && t08.areEqual(this.g, mmeVar.g);
    }

    @dza
    public final hf3 getDataCollectionStatus() {
        return this.e;
    }

    public final long getEventTimestampUs() {
        return this.d;
    }

    @dza
    public final String getFirebaseAuthenticationToken() {
        return this.g;
    }

    @dza
    public final String getFirebaseInstallationId() {
        return this.f;
    }

    @dza
    public final String getFirstSessionId() {
        return this.b;
    }

    @dza
    public final String getSessionId() {
        return this.a;
    }

    public final int getSessionIndex() {
        return this.c;
    }

    public int hashCode() {
        return (((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + Integer.hashCode(this.c)) * 31) + Long.hashCode(this.d)) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode();
    }

    @dza
    public String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}
