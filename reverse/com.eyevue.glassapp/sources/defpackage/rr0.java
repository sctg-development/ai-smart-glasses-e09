package defpackage;

import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class rr0 extends tpa {
    public rr0(nr0 nr0Var) {
        super(nr0Var);
    }

    @Override // defpackage.qc8
    @k1b
    public Object get() {
        return nr0.access$getMEmptyLayout$p((nr0) this.receiver);
    }

    @Override // defpackage.hm1, defpackage.vb8
    public String getName() {
        return "mEmptyLayout";
    }

    @Override // defpackage.hm1
    public ac8 getOwner() {
        return sdd.getOrCreateKotlinClass(nr0.class);
    }

    @Override // defpackage.hm1
    public String getSignature() {
        return "getMEmptyLayout()Landroid/widget/FrameLayout;";
    }

    @Override // defpackage.kc8
    public void set(@k1b Object obj) {
        ((nr0) this.receiver).m = (FrameLayout) obj;
    }
}
