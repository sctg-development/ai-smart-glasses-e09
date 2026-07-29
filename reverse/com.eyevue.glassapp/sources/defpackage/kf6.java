package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class kf6<RespT> extends h1c<RespT> {

    public static abstract class a<RespT> extends kf6<RespT> {
        public final l02.a<RespT> a;

        public a(l02.a<RespT> aVar) {
            this.a = aVar;
        }

        @Override // defpackage.kf6, defpackage.h1c
        public l02.a<RespT> a() {
            return this.a;
        }

        @Override // defpackage.kf6, defpackage.h1c, l02.a
        public /* bridge */ /* synthetic */ void onClose(fhf fhfVar, bda bdaVar) {
            super.onClose(fhfVar, bdaVar);
        }

        @Override // defpackage.kf6, defpackage.h1c, l02.a
        public /* bridge */ /* synthetic */ void onHeaders(bda bdaVar) {
            super.onHeaders(bdaVar);
        }

        @Override // defpackage.kf6, defpackage.h1c, l02.a
        public /* bridge */ /* synthetic */ void onReady() {
            super.onReady();
        }

        @Override // defpackage.kf6, defpackage.h1c
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    @Override // defpackage.h1c
    public abstract l02.a<RespT> a();

    @Override // defpackage.h1c, l02.a
    public /* bridge */ /* synthetic */ void onClose(fhf fhfVar, bda bdaVar) {
        super.onClose(fhfVar, bdaVar);
    }

    @Override // defpackage.h1c, l02.a
    public /* bridge */ /* synthetic */ void onHeaders(bda bdaVar) {
        super.onHeaders(bdaVar);
    }

    @Override // l02.a
    public void onMessage(RespT respt) {
        a().onMessage(respt);
    }

    @Override // defpackage.h1c, l02.a
    public /* bridge */ /* synthetic */ void onReady() {
        super.onReady();
    }

    @Override // defpackage.h1c
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
