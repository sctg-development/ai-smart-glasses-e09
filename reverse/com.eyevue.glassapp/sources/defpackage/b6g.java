package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class b6g extends ls0<b6g> {
    public static final int k = 0;

    public /* synthetic */ b6g(iz izVar, long j, d5g d5gVar, pib pibVar, d6g d6gVar, oo3 oo3Var) {
        this(izVar, j, d5gVar, pibVar, d6gVar);
    }

    public /* synthetic */ b6g(iz izVar, long j, d5g d5gVar, pib pibVar, d6g d6gVar, int i, oo3 oo3Var) {
        this(izVar, j, (i & 4) != 0 ? null : d5gVar, (i & 8) != 0 ? pib.a.getIdentity() : pibVar, (i & 16) != 0 ? new d6g() : d6gVar, null);
    }

    private b6g(iz izVar, long j, d5g d5gVar, pib pibVar, d6g d6gVar) {
        super(izVar, j, d5gVar, pibVar, d6gVar, null);
    }
}
