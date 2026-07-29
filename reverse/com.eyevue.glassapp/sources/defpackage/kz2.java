package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class kz2 extends kj6 {
    public kz2(qob qobVar) {
        super(qobVar);
    }

    @Override // defpackage.kj6
    public void isValid() throws b18 {
        if (!isFin()) {
            throw new e18("Control frame cant have fin==false set");
        }
        if (isRSV1()) {
            throw new e18("Control frame cant have rsv1==true set");
        }
        if (isRSV2()) {
            throw new e18("Control frame cant have rsv2==true set");
        }
        if (isRSV3()) {
            throw new e18("Control frame cant have rsv3==true set");
        }
    }
}
