package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public final class it4 {
    public final String a;

    private it4(@kya String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.a = str;
    }

    public static it4 of(@kya String str) {
        return new it4(str);
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof it4) {
            return this.a.equals(((it4) obj).a);
        }
        return false;
    }

    public String getName() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted;
    }

    @kya
    public String toString() {
        return "Encoding{name=\"" + this.a + "\"}";
    }
}
