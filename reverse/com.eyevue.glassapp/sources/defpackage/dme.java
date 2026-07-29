package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@us4
public final class dme {

    @dza
    public final sy4 a;

    @dza
    public final mme b;

    @dza
    public final g40 c;

    public dme(@dza sy4 sy4Var, @dza mme mmeVar, @dza g40 g40Var) {
        t08.checkNotNullParameter(sy4Var, "eventType");
        t08.checkNotNullParameter(mmeVar, "sessionData");
        t08.checkNotNullParameter(g40Var, "applicationInfo");
        this.a = sy4Var;
        this.b = mmeVar;
        this.c = g40Var;
    }

    public static /* synthetic */ dme copy$default(dme dmeVar, sy4 sy4Var, mme mmeVar, g40 g40Var, int i, Object obj) {
        if ((i & 1) != 0) {
            sy4Var = dmeVar.a;
        }
        if ((i & 2) != 0) {
            mmeVar = dmeVar.b;
        }
        if ((i & 4) != 0) {
            g40Var = dmeVar.c;
        }
        return dmeVar.copy(sy4Var, mmeVar, g40Var);
    }

    @dza
    public final sy4 component1() {
        return this.a;
    }

    @dza
    public final mme component2() {
        return this.b;
    }

    @dza
    public final g40 component3() {
        return this.c;
    }

    @dza
    public final dme copy(@dza sy4 sy4Var, @dza mme mmeVar, @dza g40 g40Var) {
        t08.checkNotNullParameter(sy4Var, "eventType");
        t08.checkNotNullParameter(mmeVar, "sessionData");
        t08.checkNotNullParameter(g40Var, "applicationInfo");
        return new dme(sy4Var, mmeVar, g40Var);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dme)) {
            return false;
        }
        dme dmeVar = (dme) obj;
        return this.a == dmeVar.a && t08.areEqual(this.b, dmeVar.b) && t08.areEqual(this.c, dmeVar.c);
    }

    @dza
    public final g40 getApplicationInfo() {
        return this.c;
    }

    @dza
    public final sy4 getEventType() {
        return this.a;
    }

    @dza
    public final mme getSessionData() {
        return this.b;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @dza
    public String toString() {
        return "SessionEvent(eventType=" + this.a + ", sessionData=" + this.b + ", applicationInfo=" + this.c + ')';
    }
}
