package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class kh6<ReqT> extends j1c<ReqT> {

    public static abstract class a<ReqT> extends kh6<ReqT> {
        public final yje.a<ReqT> a;

        public a(yje.a<ReqT> aVar) {
            this.a = aVar;
        }

        @Override // defpackage.kh6, defpackage.j1c
        public yje.a<ReqT> a() {
            return this.a;
        }

        @Override // defpackage.kh6, defpackage.j1c, yje.a
        public /* bridge */ /* synthetic */ void onCancel() {
            super.onCancel();
        }

        @Override // defpackage.kh6, defpackage.j1c, yje.a
        public /* bridge */ /* synthetic */ void onComplete() {
            super.onComplete();
        }

        @Override // defpackage.kh6, defpackage.j1c, yje.a
        public /* bridge */ /* synthetic */ void onHalfClose() {
            super.onHalfClose();
        }

        @Override // defpackage.kh6, defpackage.j1c, yje.a
        public /* bridge */ /* synthetic */ void onReady() {
            super.onReady();
        }

        @Override // defpackage.kh6, defpackage.j1c
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    @Override // defpackage.j1c
    public abstract yje.a<ReqT> a();

    @Override // defpackage.j1c, yje.a
    public /* bridge */ /* synthetic */ void onCancel() {
        super.onCancel();
    }

    @Override // defpackage.j1c, yje.a
    public /* bridge */ /* synthetic */ void onComplete() {
        super.onComplete();
    }

    @Override // defpackage.j1c, yje.a
    public /* bridge */ /* synthetic */ void onHalfClose() {
        super.onHalfClose();
    }

    @Override // yje.a
    public void onMessage(ReqT reqt) {
        a().onMessage(reqt);
    }

    @Override // defpackage.j1c, yje.a
    public /* bridge */ /* synthetic */ void onReady() {
        super.onReady();
    }

    @Override // defpackage.j1c
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
