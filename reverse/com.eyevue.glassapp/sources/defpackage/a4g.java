package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class a4g extends nf3 {
    public a4g() {
        super(qob.TEXT);
    }

    @Override // defpackage.nf3, defpackage.kj6
    public void isValid() throws b18 {
        super.isValid();
        if (!su1.isValidUTF8(getPayloadData())) {
            throw new b18(1007, "Received text is no valid utf8 string!");
        }
    }
}
