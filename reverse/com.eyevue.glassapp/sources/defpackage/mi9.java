package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface mi9 {

    public static final class a {
        @dza
        public static b getDestructured(@dza mi9 mi9Var) {
            return new b(mi9Var);
        }
    }

    public static final class b {

        @dza
        public final mi9 a;

        public b(@dza mi9 mi9Var) {
            t08.checkNotNullParameter(mi9Var, "match");
            this.a = mi9Var;
        }

        @bq7
        private final String component1() {
            return getMatch().getGroupValues().get(1);
        }

        @bq7
        private final String component10() {
            return getMatch().getGroupValues().get(10);
        }

        @bq7
        private final String component2() {
            return getMatch().getGroupValues().get(2);
        }

        @bq7
        private final String component3() {
            return getMatch().getGroupValues().get(3);
        }

        @bq7
        private final String component4() {
            return getMatch().getGroupValues().get(4);
        }

        @bq7
        private final String component5() {
            return getMatch().getGroupValues().get(5);
        }

        @bq7
        private final String component6() {
            return getMatch().getGroupValues().get(6);
        }

        @bq7
        private final String component7() {
            return getMatch().getGroupValues().get(7);
        }

        @bq7
        private final String component8() {
            return getMatch().getGroupValues().get(8);
        }

        @bq7
        private final String component9() {
            return getMatch().getGroupValues().get(9);
        }

        @dza
        public final mi9 getMatch() {
            return this.a;
        }

        @dza
        public final List<String> toList() {
            return this.a.getGroupValues().subList(1, this.a.getGroupValues().size());
        }
    }

    @dza
    b getDestructured();

    @dza
    List<String> getGroupValues();

    @dza
    ki9 getGroups();

    @dza
    lu7 getRange();

    @dza
    String getValue();

    @k1b
    mi9 next();
}
