package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class j27 extends n27 implements p12 {
    public String c = "*";

    @Override // defpackage.o12
    public String getResourceDescriptor() {
        return this.c;
    }

    @Override // defpackage.p12
    public void setResourceDescriptor(String str) {
        if (str == null) {
            throw new IllegalArgumentException("http resource descriptor must not be null");
        }
        this.c = str;
    }
}
