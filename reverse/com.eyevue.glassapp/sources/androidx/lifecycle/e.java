package androidx.lifecycle;

import defpackage.js8;
import defpackage.kya;
import defpackage.tqh;
import defpackage.xgb;
import defpackage.yoa;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class e<T> extends yoa<T> {
    public static final int m = -1;

    public class a extends q<T>.c {
        public a(js8 js8Var, xgb<? super T> xgbVar) {
            super(js8Var, xgbVar);
        }

        @Override // androidx.lifecycle.q.c, androidx.lifecycle.q.d
        public boolean d() {
            return this.e.getLifecycle().getCurrentState().isAtLeast(e.this.f());
        }
    }

    private Object callMethodPutIfAbsent(Object obj, Object obj2) throws Exception {
        Object fieldObservers = getFieldObservers();
        Method declaredMethod = fieldObservers.getClass().getDeclaredMethod("putIfAbsent", Object.class, Object.class);
        declaredMethod.setAccessible(true);
        return declaredMethod.invoke(fieldObservers, obj, obj2);
    }

    private Object getFieldObservers() throws Exception {
        Field declaredField = q.class.getDeclaredField(tqh.r);
        declaredField.setAccessible(true);
        return declaredField.get(this);
    }

    public j.b f() {
        return j.b.CREATED;
    }

    @Override // androidx.lifecycle.q
    public int getVersion() {
        return super.getVersion();
    }

    @Override // androidx.lifecycle.q
    public void observe(@kya js8 js8Var, @kya xgb<? super T> xgbVar) {
        if (js8Var.getLifecycle().getCurrentState() == j.b.DESTROYED) {
            return;
        }
        try {
            a aVar = new a(js8Var, xgbVar);
            q.c cVar = (q.c) callMethodPutIfAbsent(xgbVar, aVar);
            if (cVar != null && !cVar.c(js8Var)) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            }
            if (cVar != null) {
                return;
            }
            js8Var.getLifecycle().addObserver(aVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
