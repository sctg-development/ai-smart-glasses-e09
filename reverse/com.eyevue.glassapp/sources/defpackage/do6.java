package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class do6 extends hm1 implements xn6, bc8 {
    private final int arity;

    @nxe(version = "1.4")
    private final int flags;

    public do6(int i) {
        this(i, hm1.NO_RECEIVER, null, null, null, 0);
    }

    @Override // defpackage.hm1
    @nxe(version = "1.1")
    public vb8 computeReflected() {
        return sdd.function(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof do6) {
            do6 do6Var = (do6) obj;
            return getName().equals(do6Var.getName()) && getSignature().equals(do6Var.getSignature()) && this.flags == do6Var.flags && this.arity == do6Var.arity && t08.areEqual(getBoundReceiver(), do6Var.getBoundReceiver()) && t08.areEqual(getOwner(), do6Var.getOwner());
        }
        if (obj instanceof bc8) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // defpackage.xn6
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // defpackage.bc8
    @nxe(version = "1.1")
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // defpackage.bc8
    @nxe(version = "1.1")
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // defpackage.bc8
    @nxe(version = "1.1")
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // defpackage.bc8
    @nxe(version = "1.1")
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // defpackage.hm1, defpackage.vb8
    @nxe(version = "1.1")
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        vb8 vb8VarCompute = compute();
        if (vb8VarCompute != this) {
            return vb8VarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + sdd.b;
    }

    @nxe(version = "1.1")
    public do6(int i, Object obj) {
        this(i, obj, null, null, null, 0);
    }

    @Override // defpackage.hm1
    @nxe(version = "1.1")
    public bc8 getReflected() {
        return (bc8) super.getReflected();
    }

    @nxe(version = "1.4")
    public do6(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = i2 >> 1;
    }
}
