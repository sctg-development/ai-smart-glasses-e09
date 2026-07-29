package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rec {
    @dza
    public static final qec PickVisualMediaRequest(@dza nc.j.f fVar) {
        t08.checkNotNullParameter(fVar, "mediaType");
        return new qec.a().setMediaType(fVar).build();
    }

    public static /* synthetic */ qec PickVisualMediaRequest$default(nc.j.f fVar, int i, Object obj) {
        if ((i & 1) != 0) {
            fVar = nc.j.b.a;
        }
        return PickVisualMediaRequest(fVar);
    }
}
