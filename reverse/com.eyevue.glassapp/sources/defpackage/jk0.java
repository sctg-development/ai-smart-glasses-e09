package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class jk0 extends sgf.c {
    public final String a;
    public final String b;
    public final boolean c;

    public jk0(String str, String str2, boolean z) {
        if (str == null) {
            throw new NullPointerException("Null osRelease");
        }
        this.a = str;
        if (str2 == null) {
            throw new NullPointerException("Null osCodeName");
        }
        this.b = str2;
        this.c = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sgf.c)) {
            return false;
        }
        sgf.c cVar = (sgf.c) obj;
        return this.a.equals(cVar.osRelease()) && this.b.equals(cVar.osCodeName()) && this.c == cVar.isRooted();
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ (this.c ? 1231 : 1237);
    }

    @Override // sgf.c
    public boolean isRooted() {
        return this.c;
    }

    @Override // sgf.c
    public String osCodeName() {
        return this.b;
    }

    @Override // sgf.c
    public String osRelease() {
        return this.a;
    }

    public String toString() {
        return "OsData{osRelease=" + this.a + ", osCodeName=" + this.b + ", isRooted=" + this.c + qqh.e;
    }
}
