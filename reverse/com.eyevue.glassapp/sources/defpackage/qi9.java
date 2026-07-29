package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes7.dex */
public final class qi9 implements mi9 {

    @dza
    public final Matcher a;

    @dza
    public final CharSequence b;

    @dza
    public final ki9 c;

    @k1b
    public List<String> d;

    public static final class a extends l2<String> {
        public a() {
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return contains((String) obj);
            }
            return false;
        }

        @Override // defpackage.l2, defpackage.s0
        public int getSize() {
            return qi9.this.getMatchResult().groupCount() + 1;
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return indexOf((String) obj);
            }
            return -1;
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return lastIndexOf((String) obj);
            }
            return -1;
        }

        public /* bridge */ boolean contains(String str) {
            return super.contains(str);
        }

        @Override // defpackage.l2, java.util.List
        public String get(int i) {
            String strGroup = qi9.this.getMatchResult().group(i);
            return strGroup == null ? "" : strGroup;
        }

        public /* bridge */ int indexOf(String str) {
            return super.indexOf(str);
        }

        public /* bridge */ int lastIndexOf(String str) {
            return super.lastIndexOf(str);
        }
    }

    public static final class b extends s0<ji9> implements li9 {
        public b() {
        }

        public /* bridge */ boolean contains(ji9 ji9Var) {
            return super.contains(ji9Var);
        }

        @Override // defpackage.ki9
        public ji9 get(int i) {
            lu7 lu7VarRange = red.range(qi9.this.getMatchResult(), i);
            if (lu7VarRange.getStart().intValue() < 0) {
                return null;
            }
            String strGroup = qi9.this.getMatchResult().group(i);
            t08.checkNotNullExpressionValue(strGroup, "group(...)");
            return new ji9(strGroup, lu7VarRange);
        }

        @Override // defpackage.s0
        public int getSize() {
            return qi9.this.getMatchResult().groupCount() + 1;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // defpackage.s0, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<ji9> iterator() {
            return xge.map(d92.asSequence(t82.getIndices(this)), new gm6() { // from class: ri9
                @Override // defpackage.gm6
                public final Object invoke(Object obj) {
                    return this.a.get(((Integer) obj).intValue());
                }
            }).iterator();
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof ji9) {
                return contains((ji9) obj);
            }
            return false;
        }

        @Override // defpackage.li9
        public ji9 get(String str) {
            t08.checkNotNullParameter(str, "name");
            return bgc.a.getMatchResultNamedGroup(qi9.this.getMatchResult(), str);
        }
    }

    public qi9(@dza Matcher matcher, @dza CharSequence charSequence) {
        t08.checkNotNullParameter(matcher, "matcher");
        t08.checkNotNullParameter(charSequence, "input");
        this.a = matcher;
        this.b = charSequence;
        this.c = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MatchResult getMatchResult() {
        return this.a;
    }

    @Override // defpackage.mi9
    @dza
    public mi9.b getDestructured() {
        return mi9.a.getDestructured(this);
    }

    @Override // defpackage.mi9
    @dza
    public List<String> getGroupValues() {
        if (this.d == null) {
            this.d = new a();
        }
        List<String> list = this.d;
        t08.checkNotNull(list);
        return list;
    }

    @Override // defpackage.mi9
    @dza
    public ki9 getGroups() {
        return this.c;
    }

    @Override // defpackage.mi9
    @dza
    public lu7 getRange() {
        return red.range(getMatchResult());
    }

    @Override // defpackage.mi9
    @dza
    public String getValue() {
        String strGroup = getMatchResult().group();
        t08.checkNotNullExpressionValue(strGroup, "group(...)");
        return strGroup;
    }

    @Override // defpackage.mi9
    @k1b
    public mi9 next() {
        int iEnd = getMatchResult().end() + (getMatchResult().end() == getMatchResult().start() ? 1 : 0);
        if (iEnd > this.b.length()) {
            return null;
        }
        Matcher matcher = this.a.pattern().matcher(this.b);
        t08.checkNotNullExpressionValue(matcher, "matcher(...)");
        return red.findNext(matcher, iEnd, this.b);
    }
}
