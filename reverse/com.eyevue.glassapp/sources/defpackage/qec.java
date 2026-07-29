package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qec {

    @dza
    public nc.j.f a = nc.j.b.a;

    public static final class a {

        @dza
        public nc.j.f a = nc.j.b.a;

        @dza
        public final qec build() {
            qec qecVar = new qec();
            qecVar.setMediaType$activity_release(this.a);
            return qecVar;
        }

        @dza
        public final a setMediaType(@dza nc.j.f fVar) {
            t08.checkNotNullParameter(fVar, "mediaType");
            this.a = fVar;
            return this;
        }
    }

    @dza
    public final nc.j.f getMediaType() {
        return this.a;
    }

    public final void setMediaType$activity_release(@dza nc.j.f fVar) {
        t08.checkNotNullParameter(fVar, "<set-?>");
        this.a = fVar;
    }
}
