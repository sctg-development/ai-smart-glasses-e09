package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class oef extends xf6 {
    public final long c;

    public oef(q85 q85Var, long j) {
        super(q85Var);
        r80.checkArgument(q85Var.getPosition() >= j);
        this.c = j;
    }

    @Override // defpackage.xf6, defpackage.q85
    public long getLength() {
        return super.getLength() - this.c;
    }

    @Override // defpackage.xf6, defpackage.q85
    public long getPeekPosition() {
        return super.getPeekPosition() - this.c;
    }

    @Override // defpackage.xf6, defpackage.q85
    public long getPosition() {
        return super.getPosition() - this.c;
    }

    @Override // defpackage.xf6, defpackage.q85
    public <E extends Throwable> void setRetryPosition(long j, E e) throws Throwable {
        super.setRetryPosition(j + this.c, e);
    }
}
