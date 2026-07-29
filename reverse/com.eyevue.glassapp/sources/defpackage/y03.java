package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.3")
public interface y03 {

    public static final class a {
        @dza
        public static y03 plus(@dza y03 y03Var, @dza y03 y03Var2) {
            t08.checkNotNullParameter(y03Var2, "context");
            return y03Var2 == tr4.a ? y03Var : (y03) y03Var2.fold(y03Var, new wm6() { // from class: x03
                @Override // defpackage.wm6
                public final Object invoke(Object obj, Object obj2) {
                    return y03.a.plus$lambda$0((y03) obj, (y03.b) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static y03 plus$lambda$0(y03 y03Var, b bVar) {
            ob2 ob2Var;
            t08.checkNotNullParameter(y03Var, "acc");
            t08.checkNotNullParameter(bVar, "element");
            y03 y03VarMinusKey = y03Var.minusKey(bVar.getKey());
            tr4 tr4Var = tr4.a;
            if (y03VarMinusKey == tr4Var) {
                return bVar;
            }
            yy2.b bVar2 = yy2.s;
            yy2 yy2Var = (yy2) y03VarMinusKey.get(bVar2);
            if (yy2Var == null) {
                ob2Var = new ob2(y03VarMinusKey, bVar);
            } else {
                y03 y03VarMinusKey2 = y03VarMinusKey.minusKey(bVar2);
                if (y03VarMinusKey2 == tr4Var) {
                    return new ob2(bVar, yy2Var);
                }
                ob2Var = new ob2(new ob2(y03VarMinusKey2, bVar), yy2Var);
            }
            return ob2Var;
        }
    }

    public interface b extends y03 {

        public static final class a {
            public static <R> R fold(@dza b bVar, R r, @dza wm6<? super R, ? super b, ? extends R> wm6Var) {
                t08.checkNotNullParameter(wm6Var, "operation");
                return wm6Var.invoke(r, bVar);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @k1b
            public static <E extends b> E get(@dza b bVar, @dza c<E> cVar) {
                t08.checkNotNullParameter(cVar, "key");
                if (!t08.areEqual(bVar.getKey(), cVar)) {
                    return null;
                }
                t08.checkNotNull(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return bVar;
            }

            @dza
            public static y03 minusKey(@dza b bVar, @dza c<?> cVar) {
                t08.checkNotNullParameter(cVar, "key");
                return t08.areEqual(bVar.getKey(), cVar) ? tr4.a : bVar;
            }

            @dza
            public static y03 plus(@dza b bVar, @dza y03 y03Var) {
                t08.checkNotNullParameter(y03Var, "context");
                return a.plus(bVar, y03Var);
            }
        }

        @Override // defpackage.y03
        <R> R fold(R r, @dza wm6<? super R, ? super b, ? extends R> wm6Var);

        @Override // defpackage.y03
        @k1b
        <E extends b> E get(@dza c<E> cVar);

        @dza
        c<?> getKey();

        @Override // defpackage.y03
        @dza
        y03 minusKey(@dza c<?> cVar);
    }

    public interface c<E extends b> {
    }

    <R> R fold(R r, @dza wm6<? super R, ? super b, ? extends R> wm6Var);

    @k1b
    <E extends b> E get(@dza c<E> cVar);

    @dza
    y03 minusKey(@dza c<?> cVar);

    @dza
    y03 plus(@dza y03 y03Var);
}
