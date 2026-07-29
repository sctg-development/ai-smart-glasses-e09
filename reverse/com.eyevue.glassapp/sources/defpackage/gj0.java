package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class gj0 extends kg5 {
    public final int f;
    public final String g;
    public final List<kg5.c> h;
    public final kg5.b i;

    public gj0(int i, String str, List<kg5.c> list, kg5.b bVar) {
        this.f = i;
        if (str == null) {
            throw new NullPointerException("Null collectionGroup");
        }
        this.g = str;
        if (list == null) {
            throw new NullPointerException("Null segments");
        }
        this.h = list;
        if (bVar == null) {
            throw new NullPointerException("Null indexState");
        }
        this.i = bVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kg5)) {
            return false;
        }
        kg5 kg5Var = (kg5) obj;
        return this.f == kg5Var.getIndexId() && this.g.equals(kg5Var.getCollectionGroup()) && this.h.equals(kg5Var.getSegments()) && this.i.equals(kg5Var.getIndexState());
    }

    @Override // defpackage.kg5
    public String getCollectionGroup() {
        return this.g;
    }

    @Override // defpackage.kg5
    public int getIndexId() {
        return this.f;
    }

    @Override // defpackage.kg5
    public kg5.b getIndexState() {
        return this.i;
    }

    @Override // defpackage.kg5
    public List<kg5.c> getSegments() {
        return this.h;
    }

    public int hashCode() {
        return ((((((this.f ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.g.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.h.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.i.hashCode();
    }

    public String toString() {
        return "FieldIndex{indexId=" + this.f + ", collectionGroup=" + this.g + ", segments=" + this.h + ", indexState=" + this.i + qqh.e;
    }
}
