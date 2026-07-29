package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class ixe extends qwe<tpf, upf, ppf> implements opf {
    public final String o;

    public class a extends upf {
        public a() {
        }

        @Override // defpackage.bk3
        public void release() {
            ixe.this.g(this);
        }
    }

    public ixe(String str) {
        super(new tpf[2], new upf[2]);
        this.o = str;
        h(1024);
    }

    @Override // defpackage.wj3
    public final String getName() {
        return this.o;
    }

    @Override // defpackage.qwe
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final tpf b() {
        return new tpf();
    }

    @Override // defpackage.qwe
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final upf c() {
        return new a();
    }

    @Override // defpackage.qwe
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final ppf d(Throwable th) {
        return new ppf("Unexpected decode error", th);
    }

    public abstract npf m(byte[] bArr, int i, boolean z) throws ppf;

    @Override // defpackage.qwe
    @l1b
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final ppf e(tpf tpfVar, upf upfVar, boolean z) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) r80.checkNotNull(tpfVar.d);
            upfVar.setContent(tpfVar.f, m(byteBuffer.array(), byteBuffer.limit(), z), tpfVar.N);
            upfVar.d = false;
            return null;
        } catch (ppf e) {
            return e;
        }
    }

    @Override // defpackage.opf
    public void setPositionUs(long j) {
    }
}
