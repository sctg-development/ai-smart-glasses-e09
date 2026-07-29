package defpackage;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nRegex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Regex.kt\nkotlin/text/RegexKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,397:1\n1797#2,3:398\n*S KotlinDebug\n*F\n+ 1 Regex.kt\nkotlin/text/RegexKt\n*L\n19#1:398,3\n*E\n"})
public final class red {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements gm6<T, Boolean> {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)Ljava/lang/Boolean; */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.gm6
        public final Boolean invoke(Enum r3) {
            rr5 rr5Var = (rr5) r3;
            return Boolean.valueOf((this.a & rr5Var.getMask()) == rr5Var.getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final mi9 findNext(Matcher matcher, int i, CharSequence charSequence) {
        if (matcher.find(i)) {
            return new qi9(matcher, charSequence);
        }
        return null;
    }

    private static final /* synthetic */ <T extends Enum<T> & rr5> Set<T> fromInt(int i) {
        t08.reifiedOperationMarker(4, "T");
        EnumSet enumSetAllOf = EnumSet.allOf(Enum.class);
        t08.checkNotNull(enumSetAllOf);
        t08.needClassReification();
        y82.retainAll(enumSetAllOf, new a(i));
        Set<T> setUnmodifiableSet = Collections.unmodifiableSet(enumSetAllOf);
        t08.checkNotNullExpressionValue(setUnmodifiableSet, "unmodifiableSet(...)");
        return setUnmodifiableSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final mi9 matchEntire(Matcher matcher, CharSequence charSequence) {
        if (matcher.matches()) {
            return new qi9(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final lu7 range(MatchResult matchResult) {
        return y6d.until(matchResult.start(), matchResult.end());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int toInt(Iterable<? extends rr5> iterable) {
        Iterator<? extends rr5> it = iterable.iterator();
        int value = 0;
        while (it.hasNext()) {
            value |= it.next().getValue();
        }
        return value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final lu7 range(MatchResult matchResult, int i) {
        return y6d.until(matchResult.start(i), matchResult.end(i));
    }
}
