package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class lo2 extends mp3 {
    @Override // defpackage.mp3, defpackage.bd7
    public void isFrameValid(jj6 jj6Var) throws b18 {
        if ((jj6Var instanceof nf3) && (jj6Var.isRSV2() || jj6Var.isRSV3())) {
            throw new e18("bad rsv RSV1: " + jj6Var.isRSV1() + " RSV2: " + jj6Var.isRSV2() + " RSV3: " + jj6Var.isRSV3());
        }
        if (jj6Var instanceof kz2) {
            if (jj6Var.isRSV1() || jj6Var.isRSV2() || jj6Var.isRSV3()) {
                throw new e18("bad rsv RSV1: " + jj6Var.isRSV1() + " RSV2: " + jj6Var.isRSV2() + " RSV3: " + jj6Var.isRSV3());
            }
        }
    }
}
