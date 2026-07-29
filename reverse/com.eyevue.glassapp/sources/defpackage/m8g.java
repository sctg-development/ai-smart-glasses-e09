package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class m8g {

    @dza
    @cb8
    public static final usf a = new usf("NO_THREAD_ELEMENTS");

    @dza
    public static final wm6<Object, y03.b, Object> b = new wm6() { // from class: j8g
        @Override // defpackage.wm6
        public final Object invoke(Object obj, Object obj2) {
            return m8g.countAll$lambda$0(obj, (y03.b) obj2);
        }
    };

    @dza
    public static final wm6<h8g<?>, y03.b, h8g<?>> c = new wm6() { // from class: k8g
        @Override // defpackage.wm6
        public final Object invoke(Object obj, Object obj2) {
            return m8g.findOne$lambda$1((h8g) obj, (y03.b) obj2);
        }
    };

    @dza
    public static final wm6<j9g, y03.b, j9g> d = new wm6() { // from class: l8g
        @Override // defpackage.wm6
        public final Object invoke(Object obj, Object obj2) {
            return m8g.updateState$lambda$2((j9g) obj, (y03.b) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object countAll$lambda$0(Object obj, y03.b bVar) {
        if (!(bVar instanceof h8g)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h8g<?> findOne$lambda$1(h8g<?> h8gVar, y03.b bVar) {
        if (h8gVar != null) {
            return h8gVar;
        }
        if (bVar instanceof h8g) {
            return (h8g) bVar;
        }
        return null;
    }

    public static final void restoreThreadContext(@dza y03 y03Var, @k1b Object obj) {
        if (obj == a) {
            return;
        }
        if (obj instanceof j9g) {
            ((j9g) obj).restore(y03Var);
            return;
        }
        Object objFold = y03Var.fold(null, c);
        t08.checkNotNull(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((h8g) objFold).restoreThreadContext(y03Var, obj);
    }

    @dza
    public static final Object threadContextElements(@dza y03 y03Var) {
        Object objFold = y03Var.fold(0, b);
        t08.checkNotNull(objFold);
        return objFold;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j9g updateState$lambda$2(j9g j9gVar, y03.b bVar) {
        if (bVar instanceof h8g) {
            h8g<?> h8gVar = (h8g) bVar;
            j9gVar.append(h8gVar, h8gVar.updateThreadContext(j9gVar.a));
        }
        return j9gVar;
    }

    @k1b
    public static final Object updateThreadContext(@dza y03 y03Var, @k1b Object obj) {
        if (obj == null) {
            obj = threadContextElements(y03Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return y03Var.fold(new j9g(y03Var, ((Number) obj).intValue()), d);
        }
        t08.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((h8g) obj).updateThreadContext(y03Var);
    }
}
