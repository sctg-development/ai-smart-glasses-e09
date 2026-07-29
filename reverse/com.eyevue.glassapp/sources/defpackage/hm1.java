package defpackage;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public abstract class hm1 implements vb8, Serializable {

    @nxe(version = "1.1")
    public static final Object NO_RECEIVER = a.a;

    @nxe(version = "1.4")
    private final boolean isTopLevel;

    @nxe(version = "1.4")
    private final String name;

    @nxe(version = "1.4")
    private final Class owner;

    @nxe(version = "1.1")
    protected final Object receiver;
    private transient vb8 reflected;

    @nxe(version = "1.4")
    private final String signature;

    @nxe(version = "1.2")
    public static class a implements Serializable {
        public static final a a = new a();

        private a() {
        }

        private Object readResolve() throws ObjectStreamException {
            return a;
        }
    }

    public hm1() {
        this(NO_RECEIVER);
    }

    @Override // defpackage.vb8
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // defpackage.vb8
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    @nxe(version = "1.1")
    public vb8 compute() {
        vb8 vb8Var = this.reflected;
        if (vb8Var != null) {
            return vb8Var;
        }
        vb8 vb8VarComputeReflected = computeReflected();
        this.reflected = vb8VarComputeReflected;
        return vb8VarComputeReflected;
    }

    public abstract vb8 computeReflected();

    @Override // defpackage.ub8
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    @nxe(version = "1.1")
    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // defpackage.vb8
    public String getName() {
        return this.name;
    }

    public ac8 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? sdd.getOrCreateKotlinPackage(cls) : sdd.getOrCreateKotlinClass(cls);
    }

    @Override // defpackage.vb8
    public List<oc8> getParameters() {
        return getReflected().getParameters();
    }

    @nxe(version = "1.1")
    public vb8 getReflected() {
        vb8 vb8VarCompute = compute();
        if (vb8VarCompute != this) {
            return vb8VarCompute;
        }
        throw new eg8();
    }

    @Override // defpackage.vb8
    public uc8 getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // defpackage.vb8
    @nxe(version = "1.1")
    public List<wc8> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // defpackage.vb8
    @nxe(version = "1.1")
    public ad8 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // defpackage.vb8
    @nxe(version = "1.1")
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // defpackage.vb8
    @nxe(version = "1.1")
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // defpackage.vb8
    @nxe(version = "1.1")
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // defpackage.vb8
    @nxe(version = "1.3")
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    @nxe(version = "1.1")
    public hm1(Object obj) {
        this(obj, null, null, null, false);
    }

    @nxe(version = "1.4")
    public hm1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }
}
