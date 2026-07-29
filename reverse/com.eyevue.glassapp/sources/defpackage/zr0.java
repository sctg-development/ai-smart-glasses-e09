package defpackage;

import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zr0 extends tpa {
    public zr0(nr0 nr0Var) {
        super(nr0Var);
    }

    @Override // defpackage.qc8
    @k1b
    public Object get() {
        return nr0.access$getMFooterLayout$p((nr0) this.receiver);
    }

    @Override // defpackage.hm1, defpackage.vb8
    public String getName() {
        return "mFooterLayout";
    }

    @Override // defpackage.hm1
    public ac8 getOwner() {
        return sdd.getOrCreateKotlinClass(nr0.class);
    }

    @Override // defpackage.hm1
    public String getSignature() {
        return "getMFooterLayout()Landroid/widget/LinearLayout;";
    }

    @Override // defpackage.kc8
    public void set(@k1b Object obj) {
        ((nr0) this.receiver).l = (LinearLayout) obj;
    }
}
