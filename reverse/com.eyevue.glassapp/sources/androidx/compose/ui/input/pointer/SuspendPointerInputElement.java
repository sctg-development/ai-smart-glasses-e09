package androidx.compose.ui.input.pointer;

import defpackage.bsf;
import defpackage.ddf;
import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.t08;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.wm6;
import defpackage.zkc;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class SuspendPointerInputElement extends gha<bsf> {
    public static final int m = 0;

    @k1b
    public final Object c;

    @k1b
    public final Object d;

    @k1b
    public final Object[] e;

    @dza
    public final wm6<zkc, uy2<? super u1h>, Object> f;

    public /* synthetic */ SuspendPointerInputElement(Object obj, Object obj2, Object[] objArr, wm6 wm6Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : obj, (i & 2) != 0 ? null : obj2, (i & 4) != 0 ? null : objArr, wm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuspendPointerInputElement)) {
            return false;
        }
        SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) obj;
        if (!t08.areEqual(this.c, suspendPointerInputElement.c) || !t08.areEqual(this.d, suspendPointerInputElement.d)) {
            return false;
        }
        Object[] objArr = this.e;
        if (objArr != null) {
            Object[] objArr2 = suspendPointerInputElement.e;
            if (objArr2 == null || !Arrays.equals(objArr, objArr2)) {
                return false;
            }
        } else if (suspendPointerInputElement.e != null) {
            return false;
        }
        return this.f == suspendPointerInputElement.f;
    }

    @k1b
    public final Object getKey1() {
        return this.c;
    }

    @k1b
    public final Object getKey2() {
        return this.d;
    }

    @k1b
    public final Object[] getKeys() {
        return this.e;
    }

    @dza
    public final wm6<zkc, uy2<? super u1h>, Object> getPointerInputHandler() {
        return this.f;
    }

    @Override // defpackage.gha
    public int hashCode() {
        Object obj = this.c;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.d;
        int iHashCode2 = (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.e;
        return ((iHashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31) + this.f.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("pointerInput");
        ms7Var.getProperties().set("key1", this.c);
        ms7Var.getProperties().set("key2", this.d);
        ms7Var.getProperties().set("keys", this.e);
        ms7Var.getProperties().set("pointerInputHandler", this.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SuspendPointerInputElement(@k1b Object obj, @k1b Object obj2, @k1b Object[] objArr, @dza wm6<? super zkc, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        this.c = obj;
        this.d = obj2;
        this.e = objArr;
        this.f = wm6Var;
    }

    @Override // defpackage.gha
    @dza
    public bsf create() {
        return new bsf(this.c, this.d, this.e, this.f);
    }

    @Override // defpackage.gha
    public void update(@dza bsf bsfVar) {
        bsfVar.update$ui_release(this.c, this.d, this.e, this.f);
    }
}
