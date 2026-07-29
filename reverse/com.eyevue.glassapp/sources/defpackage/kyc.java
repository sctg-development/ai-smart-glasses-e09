package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class kyc extends hm1 implements pc8 {
    public final boolean a;

    public kyc() {
        this.a = false;
    }

    @Override // defpackage.hm1
    @nxe(version = "1.1")
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public pc8 getReflected() {
        if (this.a) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (pc8) super.getReflected();
    }

    @Override // defpackage.hm1
    public vb8 compute() {
        return this.a ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kyc) {
            kyc kycVar = (kyc) obj;
            return getOwner().equals(kycVar.getOwner()) && getName().equals(kycVar.getName()) && getSignature().equals(kycVar.getSignature()) && t08.areEqual(getBoundReceiver(), kycVar.getBoundReceiver());
        }
        if (obj instanceof pc8) {
            return obj.equals(compute());
        }
        return false;
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // defpackage.pc8
    @nxe(version = "1.1")
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // defpackage.pc8
    @nxe(version = "1.1")
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        vb8 vb8VarCompute = compute();
        if (vb8VarCompute != this) {
            return vb8VarCompute.toString();
        }
        return "property " + getName() + sdd.b;
    }

    @nxe(version = "1.1")
    public kyc(Object obj) {
        super(obj);
        this.a = false;
    }

    @nxe(version = "1.4")
    public kyc(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = (i & 2) == 2;
    }
}
