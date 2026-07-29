package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    public Object a;
    public String b;
    public int c;
    public int d = 0;

    public b(Object obj, String str, int i) {
        this.a = obj;
        this.b = str;
        this.c = i;
    }

    public String getAbilityId() {
        return this.b;
    }

    public int getHandleId() {
        return this.c;
    }

    public Object getUsrContext() {
        return this.a;
    }

    public int getUsrContextIndex() {
        return this.d;
    }

    public b setUsrContextIndex(int i) {
        this.d = i;
        return this;
    }
}
