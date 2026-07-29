package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class tw2 extends log {

    @dza
    public static final a d = new a(null);
    public static final int e = 0;

    @dza
    public final rw2 b;

    @dza
    public final om c;

    public static final class a implements mog<tw2> {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public tw2(@dza rw2 rw2Var, @dza om omVar) {
        super(null);
        this.b = rw2Var;
        this.c = omVar;
    }

    public static /* synthetic */ tw2 copy$default(tw2 tw2Var, rw2 rw2Var, om omVar, int i, Object obj) {
        if ((i & 1) != 0) {
            rw2Var = tw2Var.b;
        }
        if ((i & 2) != 0) {
            omVar = tw2Var.c;
        }
        return tw2Var.copy(rw2Var, omVar);
    }

    @dza
    public final rw2 component1() {
        return this.b;
    }

    @dza
    public final om component2() {
        return this.c;
    }

    @dza
    public final tw2 copy(@dza rw2 rw2Var, @dza om omVar) {
        return new tw2(rw2Var, omVar);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tw2)) {
            return false;
        }
        tw2 tw2Var = (tw2) obj;
        return t08.areEqual(this.b, tw2Var.b) && t08.areEqual(this.c, tw2Var.c);
    }

    @dza
    public final om getAlignment() {
        return this.c;
    }

    @dza
    public final rw2 getContentScale() {
        return this.b;
    }

    @Override // defpackage.log
    @dza
    public mog<?> getKey$animation_release() {
        return d;
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + this.c.hashCode();
    }

    @dza
    public String toString() {
        return "ContentScaleTransitionEffect(contentScale=" + this.b + ", alignment=" + this.c + ')';
    }
}
