package defpackage;

import java.util.Arrays;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
@d17(emulated = true)
@vp4
public abstract class ut1 implements rqc<Character> {
    public static final int a = 65536;

    public class a extends x {
        public final /* synthetic */ String c;
        public final /* synthetic */ ut1 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(final ut1 this$0, ut1 original, final String val$description) {
            super(original);
            this.c = val$description;
            this.d = this$0;
        }

        @Override // ut1.w, defpackage.ut1
        public String toString() {
            return this.c;
        }
    }

    public static class a0 extends ut1 {
        public final String b;
        public final char[] c;
        public final char[] d;

        public a0(String description, char[] rangeStarts, char[] rangeEnds) {
            this.b = description;
            this.c = rangeStarts;
            this.d = rangeEnds;
            bqc.checkArgument(rangeStarts.length == rangeEnds.length);
            int i = 0;
            while (i < rangeStarts.length) {
                bqc.checkArgument(rangeStarts[i] <= rangeEnds[i]);
                int i2 = i + 1;
                if (i2 < rangeStarts.length) {
                    bqc.checkArgument(rangeEnds[i] < rangeStarts[i2]);
                }
                i = i2;
            }
        }

        @Override // defpackage.ut1, defpackage.rqc
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return super.apply(character);
        }

        @Override // defpackage.ut1
        public boolean matches(char c) {
            int iBinarySearch = Arrays.binarySearch(this.c, c);
            if (iBinarySearch >= 0) {
                return true;
            }
            int i = (~iBinarySearch) - 1;
            return i >= 0 && c <= this.d[i];
        }

        @Override // defpackage.ut1
        public String toString() {
            return this.b;
        }
    }

    public static final class b extends ut1 {
        public final ut1 b;
        public final ut1 c;

        public b(ut1 a, ut1 b) {
            this.b = (ut1) bqc.checkNotNull(a);
            this.c = (ut1) bqc.checkNotNull(b);
        }

        @Override // defpackage.ut1, defpackage.rqc
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return super.apply(character);
        }

        @Override // defpackage.ut1
        @g17
        public void c(BitSet table) {
            BitSet bitSet = new BitSet();
            this.b.c(bitSet);
            BitSet bitSet2 = new BitSet();
            this.c.c(bitSet2);
            bitSet.and(bitSet2);
            table.or(bitSet);
        }

        @Override // defpackage.ut1
        public boolean matches(char c) {
            return this.b.matches(c) && this.c.matches(c);
        }

        @Override // defpackage.ut1
        public String toString() {
            return "CharMatcher.and(" + this.b + ", " + this.c + wja.d;
        }
    }

    public static final class b0 extends a0 {
        public static final ut1 e = new b0();

        private b0() {
            super("CharMatcher.singleWidth()", "\u0000־א׳\u0600ݐ\u0e00Ḁ℀ﭐﹰ｡".toCharArray(), "ӹ־ת״ۿݿ\u0e7f₯℺﷿\ufeffￜ".toCharArray());
        }
    }

    public static final class c extends v {
        public static final ut1 c = new c();

        private c() {
            super("CharMatcher.any()");
        }

        @Override // defpackage.ut1
        public ut1 and(ut1 other) {
            return (ut1) bqc.checkNotNull(other);
        }

        @Override // defpackage.ut1
        public String collapseFrom(CharSequence sequence, char replacement) {
            return sequence.length() == 0 ? "" : String.valueOf(replacement);
        }

        @Override // defpackage.ut1
        public int countIn(CharSequence sequence) {
            return sequence.length();
        }

        @Override // defpackage.ut1
        public int indexIn(CharSequence sequence) {
            return sequence.length() == 0 ? -1 : 0;
        }

        @Override // defpackage.ut1
        public int lastIndexIn(CharSequence sequence) {
            return sequence.length() - 1;
        }

        @Override // defpackage.ut1
        public boolean matches(char c2) {
            return true;
        }

        @Override // defpackage.ut1
        public boolean matchesAllOf(CharSequence sequence) {
            bqc.checkNotNull(sequence);
            return true;
        }

        @Override // defpackage.ut1
        public boolean matchesNoneOf(CharSequence sequence) {
            return sequence.length() == 0;
        }

        @Override // ut1.i, defpackage.ut1
        public ut1 negate() {
            return ut1.none();
        }

        @Override // defpackage.ut1
        public ut1 or(ut1 other) {
            bqc.checkNotNull(other);
            return this;
        }

        @Override // defpackage.ut1
        public String removeFrom(CharSequence sequence) {
            bqc.checkNotNull(sequence);
            return "";
        }

        @Override // defpackage.ut1
        public String replaceFrom(CharSequence sequence, char replacement) {
            char[] cArr = new char[sequence.length()];
            Arrays.fill(cArr, replacement);
            return new String(cArr);
        }

        @Override // defpackage.ut1
        public String trimFrom(CharSequence sequence) {
            bqc.checkNotNull(sequence);
            return "";
        }

        @Override // defpackage.ut1
        public int indexIn(CharSequence sequence, int start) {
            int length = sequence.length();
            bqc.checkPositionIndex(start, length);
            if (start == length) {
                return -1;
            }
            return start;
        }

        @Override // defpackage.ut1
        public String replaceFrom(CharSequence sequence, CharSequence replacement) {
            StringBuilder sb = new StringBuilder(sequence.length() * replacement.length());
            for (int i = 0; i < sequence.length(); i++) {
                sb.append(replacement);
            }
            return sb.toString();
        }
    }

    @nkh
    public static final class c0 extends v {
        public static final String c = "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000";
        public static final int d = 1682554634;
        public static final int e = Integer.numberOfLeadingZeros(31);
        public static final ut1 f = new c0();

        public c0() {
            super("CharMatcher.whitespace()");
        }

        @Override // defpackage.ut1
        @g17
        public void c(BitSet table) {
            for (int i = 0; i < 32; i++) {
                table.set(c.charAt(i));
            }
        }

        @Override // defpackage.ut1
        public boolean matches(char c2) {
            return c.charAt((d * c2) >>> e) == c2;
        }
    }

    public static final class d extends ut1 {
        public final char[] b;

        public d(CharSequence chars) {
            char[] charArray = chars.toString().toCharArray();
            this.b = charArray;
            Arrays.sort(charArray);
        }

        @Override // defpackage.ut1, defpackage.rqc
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return super.apply(character);
        }

        @Override // defpackage.ut1
        @g17
        public void c(BitSet table) {
            for (char c : this.b) {
                table.set(c);
            }
        }

        @Override // defpackage.ut1
        public boolean matches(char c) {
            return Arrays.binarySearch(this.b, c) >= 0;
        }

        @Override // defpackage.ut1
        public String toString() {
            StringBuilder sb = new StringBuilder("CharMatcher.anyOf(\"");
            for (char c : this.b) {
                sb.append(ut1.showCharacter(c));
            }
            sb.append("\")");
            return sb.toString();
        }
    }

    public static final class e extends v {
        public static final ut1 c = new e();

        public e() {
            super("CharMatcher.ascii()");
        }

        @Override // defpackage.ut1
        public boolean matches(char c2) {
            return c2 <= 127;
        }
    }

    @g17
    public static final class f extends v {
        public final BitSet c;

        public /* synthetic */ f(BitSet bitSet, String str, a aVar) {
            this(bitSet, str);
        }

        @Override // defpackage.ut1
        public void c(BitSet bitSet) {
            bitSet.or(this.c);
        }

        @Override // defpackage.ut1
        public boolean matches(char c) {
            return this.c.get(c);
        }

        private f(BitSet table, String description) {
            super(description);
            this.c = table.length() + 64 < table.size() ? (BitSet) table.clone() : table;
        }
    }

    public static final class g extends ut1 {
        public static final ut1 b = new g();

        private g() {
        }

        @Override // defpackage.ut1, defpackage.rqc
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return super.apply(character);
        }

        @Override // defpackage.ut1
        public boolean matches(char c) {
            if (c != ' ' && c != 133 && c != 5760) {
                if (c == 8199) {
                    return false;
                }
                if (c != 8287 && c != 12288 && c != 8232 && c != 8233) {
                    switch (c) {
                        case '\t':
                        case '\n':
                        case 11:
                        case '\f':
                        case '\r':
                            break;
                        default:
                            return c >= 8192 && c <= 8202;
                    }
                }
            }
            return true;
        }

        @Override // defpackage.ut1
        public String toString() {
            return "CharMatcher.breakingWhitespace()";
        }
    }

    public static final class h extends a0 {
        public static final String e = "0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０";
        public static final ut1 f = new h();

        private h() {
            super("CharMatcher.digit()", zeroes(), nines());
        }

        private static char[] nines() {
            char[] cArr = new char[37];
            for (int i = 0; i < 37; i++) {
                cArr[i] = (char) (e.charAt(i) + '\t');
            }
            return cArr;
        }

        private static char[] zeroes() {
            return e.toCharArray();
        }
    }

    public static abstract class i extends ut1 {
        @Override // defpackage.ut1, defpackage.rqc
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return super.apply(character);
        }

        @Override // defpackage.ut1
        public ut1 negate() {
            return new x(this);
        }

        @Override // defpackage.ut1
        public final ut1 precomputed() {
            return this;
        }
    }

    public static final class j extends ut1 {
        public final rqc<? super Character> b;

        public j(rqc<? super Character> predicate) {
            this.b = (rqc) bqc.checkNotNull(predicate);
        }

        @Override // defpackage.ut1
        public boolean matches(char c) {
            return this.b.apply(Character.valueOf(c));
        }

        @Override // defpackage.ut1
        public String toString() {
            return "CharMatcher.forPredicate(" + this.b + wja.d;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.ut1, defpackage.rqc
        public boolean apply(Character character) {
            return this.b.apply(bqc.checkNotNull(character));
        }
    }

    public static final class k extends i {
        public final char b;
        public final char c;

        public k(char startInclusive, char endInclusive) {
            bqc.checkArgument(endInclusive >= startInclusive);
            this.b = startInclusive;
            this.c = endInclusive;
        }

        @Override // defpackage.ut1
        @g17
        public void c(BitSet table) {
            table.set(this.b, this.c + 1);
        }

        @Override // defpackage.ut1
        public boolean matches(char c) {
            return this.b <= c && c <= this.c;
        }

        @Override // defpackage.ut1
        public String toString() {
            return "CharMatcher.inRange('" + ut1.showCharacter(this.b) + "', '" + ut1.showCharacter(this.c) + "')";
        }
    }

    public static final class l extends a0 {
        public static final String e = "\u0000\u007f\u00ad\u0600\u061c\u06dd\u070f\u0890\u08e2\u1680\u180e\u2000\u2028\u205f\u2066\u3000\ud800\ufeff\ufff9";
        public static final String f = "  \u00ad\u0605\u061c\u06dd\u070f\u0891\u08e2\u1680\u180e\u200f \u2064\u206f\u3000\uf8ff\ufeff\ufffb";
        public static final ut1 m = new l();

        private l() {
            super("CharMatcher.invisible()", e.toCharArray(), f.toCharArray());
        }
    }

    public static final class m extends i {
        public final char b;

        public m(char match) {
            this.b = match;
        }

        @Override // defpackage.ut1
        public ut1 and(ut1 other) {
            return other.matches(this.b) ? this : ut1.none();
        }

        @Override // defpackage.ut1
        @g17
        public void c(BitSet table) {
            table.set(this.b);
        }

        @Override // defpackage.ut1
        public boolean matches(char c) {
            return c == this.b;
        }

        @Override // ut1.i, defpackage.ut1
        public ut1 negate() {
            return ut1.isNot(this.b);
        }

        @Override // defpackage.ut1
        public ut1 or(ut1 other) {
            return other.matches(this.b) ? other : super.or(other);
        }

        @Override // defpackage.ut1
        public String replaceFrom(CharSequence sequence, char replacement) {
            return sequence.toString().replace(this.b, replacement);
        }

        @Override // defpackage.ut1
        public String toString() {
            return "CharMatcher.is('" + ut1.showCharacter(this.b) + "')";
        }
    }

    public static final class n extends i {
        public final char b;
        public final char c;

        public n(char match1, char match2) {
            this.b = match1;
            this.c = match2;
        }

        @Override // defpackage.ut1
        @g17
        public void c(BitSet table) {
            table.set(this.b);
            table.set(this.c);
        }

        @Override // defpackage.ut1
        public boolean matches(char c) {
            return c == this.b || c == this.c;
        }

        @Override // defpackage.ut1
        public String toString() {
            return "CharMatcher.anyOf(\"" + ut1.showCharacter(this.b) + ut1.showCharacter(this.c) + "\")";
        }
    }

    public static final class o extends i {
        public final char b;

        public o(char match) {
            this.b = match;
        }

        @Override // defpackage.ut1
        public ut1 and(ut1 other) {
            return other.matches(this.b) ? super.and(other) : other;
        }

        @Override // defpackage.ut1
        @g17
        public void c(BitSet table) {
            table.set(0, this.b);
            table.set(this.b + 1, 65536);
        }

        @Override // defpackage.ut1
        public boolean matches(char c) {
            return c != this.b;
        }

        @Override // ut1.i, defpackage.ut1
        public ut1 negate() {
            return ut1.is(this.b);
        }

        @Override // defpackage.ut1
        public ut1 or(ut1 other) {
            return other.matches(this.b) ? ut1.any() : this;
        }

        @Override // defpackage.ut1
        public String toString() {
            return "CharMatcher.isNot('" + ut1.showCharacter(this.b) + "')";
        }
    }

    public static final class p extends ut1 {
        public static final ut1 b = new p();

        private p() {
        }

        @Override // defpackage.ut1, defpackage.rqc
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return super.apply(character);
        }

        @Override // defpackage.ut1
        public boolean matches(char c) {
            return Character.isDigit(c);
        }

        @Override // defpackage.ut1
        public String toString() {
            return "CharMatcher.javaDigit()";
        }
    }

    public static final class q extends v {
        public static final ut1 c = new q();

        private q() {
            super("CharMatcher.javaIsoControl()");
        }

        @Override // defpackage.ut1
        public boolean matches(char c2) {
            return c2 <= 31 || (c2 >= 127 && c2 <= 159);
        }
    }

    public static final class r extends ut1 {
        public static final ut1 b = new r();

        private r() {
        }

        @Override // defpackage.ut1, defpackage.rqc
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return super.apply(character);
        }

        @Override // defpackage.ut1
        public boolean matches(char c) {
            return Character.isLetter(c);
        }

        @Override // defpackage.ut1
        public String toString() {
            return "CharMatcher.javaLetter()";
        }
    }

    public static final class s extends ut1 {
        public static final ut1 b = new s();

        private s() {
        }

        @Override // defpackage.ut1, defpackage.rqc
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return super.apply(character);
        }

        @Override // defpackage.ut1
        public boolean matches(char c) {
            return Character.isLetterOrDigit(c);
        }

        @Override // defpackage.ut1
        public String toString() {
            return "CharMatcher.javaLetterOrDigit()";
        }
    }

    public static final class t extends ut1 {
        public static final ut1 b = new t();

        private t() {
        }

        @Override // defpackage.ut1, defpackage.rqc
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return super.apply(character);
        }

        @Override // defpackage.ut1
        public boolean matches(char c) {
            return Character.isLowerCase(c);
        }

        @Override // defpackage.ut1
        public String toString() {
            return "CharMatcher.javaLowerCase()";
        }
    }

    public static final class u extends ut1 {
        public static final ut1 b = new u();

        private u() {
        }

        @Override // defpackage.ut1, defpackage.rqc
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return super.apply(character);
        }

        @Override // defpackage.ut1
        public boolean matches(char c) {
            return Character.isUpperCase(c);
        }

        @Override // defpackage.ut1
        public String toString() {
            return "CharMatcher.javaUpperCase()";
        }
    }

    public static abstract class v extends i {
        public final String b;

        public v(String description) {
            this.b = (String) bqc.checkNotNull(description);
        }

        @Override // defpackage.ut1
        public final String toString() {
            return this.b;
        }
    }

    public static class w extends ut1 {
        public final ut1 b;

        public w(ut1 original) {
            this.b = (ut1) bqc.checkNotNull(original);
        }

        @Override // defpackage.ut1, defpackage.rqc
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return super.apply(character);
        }

        @Override // defpackage.ut1
        @g17
        public void c(BitSet table) {
            BitSet bitSet = new BitSet();
            this.b.c(bitSet);
            bitSet.flip(0, 65536);
            table.or(bitSet);
        }

        @Override // defpackage.ut1
        public int countIn(CharSequence sequence) {
            return sequence.length() - this.b.countIn(sequence);
        }

        @Override // defpackage.ut1
        public boolean matches(char c) {
            return !this.b.matches(c);
        }

        @Override // defpackage.ut1
        public boolean matchesAllOf(CharSequence sequence) {
            return this.b.matchesNoneOf(sequence);
        }

        @Override // defpackage.ut1
        public boolean matchesNoneOf(CharSequence sequence) {
            return this.b.matchesAllOf(sequence);
        }

        @Override // defpackage.ut1
        public ut1 negate() {
            return this.b;
        }

        @Override // defpackage.ut1
        public String toString() {
            return this.b + ".negate()";
        }
    }

    public static class x extends w {
        public x(ut1 original) {
            super(original);
        }

        @Override // defpackage.ut1
        public final ut1 precomputed() {
            return this;
        }
    }

    public static final class y extends v {
        public static final ut1 c = new y();

        private y() {
            super("CharMatcher.none()");
        }

        @Override // defpackage.ut1
        public ut1 and(ut1 other) {
            bqc.checkNotNull(other);
            return this;
        }

        @Override // defpackage.ut1
        public String collapseFrom(CharSequence sequence, char replacement) {
            return sequence.toString();
        }

        @Override // defpackage.ut1
        public int countIn(CharSequence sequence) {
            bqc.checkNotNull(sequence);
            return 0;
        }

        @Override // defpackage.ut1
        public int indexIn(CharSequence sequence) {
            bqc.checkNotNull(sequence);
            return -1;
        }

        @Override // defpackage.ut1
        public int lastIndexIn(CharSequence sequence) {
            bqc.checkNotNull(sequence);
            return -1;
        }

        @Override // defpackage.ut1
        public boolean matches(char c2) {
            return false;
        }

        @Override // defpackage.ut1
        public boolean matchesAllOf(CharSequence sequence) {
            return sequence.length() == 0;
        }

        @Override // defpackage.ut1
        public boolean matchesNoneOf(CharSequence sequence) {
            bqc.checkNotNull(sequence);
            return true;
        }

        @Override // ut1.i, defpackage.ut1
        public ut1 negate() {
            return ut1.any();
        }

        @Override // defpackage.ut1
        public ut1 or(ut1 other) {
            return (ut1) bqc.checkNotNull(other);
        }

        @Override // defpackage.ut1
        public String removeFrom(CharSequence sequence) {
            return sequence.toString();
        }

        @Override // defpackage.ut1
        public String replaceFrom(CharSequence sequence, char replacement) {
            return sequence.toString();
        }

        @Override // defpackage.ut1
        public String trimFrom(CharSequence sequence) {
            return sequence.toString();
        }

        @Override // defpackage.ut1
        public String trimLeadingFrom(CharSequence sequence) {
            return sequence.toString();
        }

        @Override // defpackage.ut1
        public String trimTrailingFrom(CharSequence sequence) {
            return sequence.toString();
        }

        @Override // defpackage.ut1
        public int indexIn(CharSequence sequence, int start) {
            bqc.checkPositionIndex(start, sequence.length());
            return -1;
        }

        @Override // defpackage.ut1
        public String replaceFrom(CharSequence sequence, CharSequence replacement) {
            bqc.checkNotNull(replacement);
            return sequence.toString();
        }
    }

    public static final class z extends ut1 {
        public final ut1 b;
        public final ut1 c;

        public z(ut1 a, ut1 b) {
            this.b = (ut1) bqc.checkNotNull(a);
            this.c = (ut1) bqc.checkNotNull(b);
        }

        @Override // defpackage.ut1, defpackage.rqc
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return super.apply(character);
        }

        @Override // defpackage.ut1
        @g17
        public void c(BitSet table) {
            this.b.c(table);
            this.c.c(table);
        }

        @Override // defpackage.ut1
        public boolean matches(char c) {
            return this.b.matches(c) || this.c.matches(c);
        }

        @Override // defpackage.ut1
        public String toString() {
            return "CharMatcher.or(" + this.b + ", " + this.c + wja.d;
        }
    }

    public static ut1 any() {
        return c.c;
    }

    public static ut1 anyOf(final CharSequence sequence) {
        int length = sequence.length();
        if (length == 0) {
            return none();
        }
        if (length != 1) {
            return length != 2 ? new d(sequence) : isEither(sequence.charAt(0), sequence.charAt(1));
        }
        return is(sequence.charAt(0));
    }

    public static ut1 ascii() {
        return e.c;
    }

    public static ut1 breakingWhitespace() {
        return g.b;
    }

    @Deprecated
    public static ut1 digit() {
        return h.f;
    }

    private String finishCollapseFrom(CharSequence sequence, int start, int end, char replacement, StringBuilder builder, boolean inMatchingGroup) {
        while (start < end) {
            char cCharAt = sequence.charAt(start);
            if (!matches(cCharAt)) {
                builder.append(cCharAt);
                inMatchingGroup = false;
            } else if (!inMatchingGroup) {
                builder.append(replacement);
                inMatchingGroup = true;
            }
            start++;
        }
        return builder.toString();
    }

    public static ut1 forPredicate(final rqc<? super Character> predicate) {
        return predicate instanceof ut1 ? (ut1) predicate : new j(predicate);
    }

    public static ut1 inRange(final char startInclusive, final char endInclusive) {
        return new k(startInclusive, endInclusive);
    }

    @Deprecated
    public static ut1 invisible() {
        return l.m;
    }

    public static ut1 is(final char match) {
        return new m(match);
    }

    private static n isEither(char c1, char c2) {
        return new n(c1, c2);
    }

    public static ut1 isNot(final char match) {
        return new o(match);
    }

    @g17
    private static boolean isSmall(int totalCharacters, int tableLength) {
        return totalCharacters <= 1023 && tableLength > totalCharacters * 64;
    }

    @Deprecated
    public static ut1 javaDigit() {
        return p.b;
    }

    public static ut1 javaIsoControl() {
        return q.c;
    }

    @Deprecated
    public static ut1 javaLetter() {
        return r.b;
    }

    @Deprecated
    public static ut1 javaLetterOrDigit() {
        return s.b;
    }

    @Deprecated
    public static ut1 javaLowerCase() {
        return t.b;
    }

    @Deprecated
    public static ut1 javaUpperCase() {
        return u.b;
    }

    public static ut1 none() {
        return y.c;
    }

    public static ut1 noneOf(CharSequence sequence) {
        return anyOf(sequence).negate();
    }

    @g17
    private static ut1 precomputedPositive(int totalCharacters, BitSet table, String description) {
        if (totalCharacters == 0) {
            return none();
        }
        if (totalCharacters == 1) {
            return is((char) table.nextSetBit(0));
        }
        if (totalCharacters != 2) {
            return isSmall(totalCharacters, table.length()) ? j5f.e(table, description) : new f(table, description, null);
        }
        char cNextSetBit = (char) table.nextSetBit(0);
        return isEither(cNextSetBit, (char) table.nextSetBit(cNextSetBit + 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String showCharacter(char c2) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = g2.p;
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            cArr[5 - i2] = "0123456789ABCDEF".charAt(c2 & 15);
            c2 = (char) (c2 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    @Deprecated
    public static ut1 singleWidth() {
        return b0.e;
    }

    public static ut1 whitespace() {
        return c0.f;
    }

    public ut1 and(ut1 other) {
        return new b(this, other);
    }

    @g17
    public ut1 b() {
        String strSubstring;
        BitSet bitSet = new BitSet();
        c(bitSet);
        int iCardinality = bitSet.cardinality();
        if (iCardinality * 2 <= 65536) {
            return precomputedPositive(iCardinality, bitSet, toString());
        }
        bitSet.flip(0, 65536);
        int i2 = 65536 - iCardinality;
        String string = toString();
        if (string.endsWith(".negate()")) {
            strSubstring = string.substring(0, string.length() - 9);
        } else {
            strSubstring = string + ".negate()";
        }
        return new a(this, precomputedPositive(i2, bitSet, strSubstring), string);
    }

    @g17
    public void c(BitSet table) {
        for (int i2 = 65535; i2 >= 0; i2--) {
            if (matches((char) i2)) {
                table.set(i2);
            }
        }
    }

    public String collapseFrom(CharSequence sequence, char replacement) {
        int length = sequence.length();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = sequence.charAt(i2);
            if (matches(cCharAt)) {
                if (cCharAt != replacement || (i2 != length - 1 && matches(sequence.charAt(i2 + 1)))) {
                    StringBuilder sb = new StringBuilder(length);
                    sb.append(sequence, 0, i2);
                    sb.append(replacement);
                    return finishCollapseFrom(sequence, i2 + 1, length, replacement, sb, true);
                }
                i2++;
            }
            i2++;
        }
        return sequence.toString();
    }

    public int countIn(CharSequence sequence) {
        int i2 = 0;
        for (int i3 = 0; i3 < sequence.length(); i3++) {
            if (matches(sequence.charAt(i3))) {
                i2++;
            }
        }
        return i2;
    }

    public int indexIn(CharSequence sequence) {
        return indexIn(sequence, 0);
    }

    public int lastIndexIn(CharSequence sequence) {
        for (int length = sequence.length() - 1; length >= 0; length--) {
            if (matches(sequence.charAt(length))) {
                return length;
            }
        }
        return -1;
    }

    public abstract boolean matches(char c2);

    public boolean matchesAllOf(CharSequence sequence) {
        for (int length = sequence.length() - 1; length >= 0; length--) {
            if (!matches(sequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }

    public boolean matchesAnyOf(CharSequence sequence) {
        return !matchesNoneOf(sequence);
    }

    public boolean matchesNoneOf(CharSequence sequence) {
        return indexIn(sequence) == -1;
    }

    public ut1 negate() {
        return new w(this);
    }

    public ut1 or(ut1 other) {
        return new z(this, other);
    }

    public ut1 precomputed() {
        return pfc.g(this);
    }

    public String removeFrom(CharSequence sequence) {
        String string = sequence.toString();
        int iIndexIn = indexIn(string);
        if (iIndexIn == -1) {
            return string;
        }
        char[] charArray = string.toCharArray();
        int i2 = 1;
        while (true) {
            iIndexIn++;
            while (iIndexIn != charArray.length) {
                if (matches(charArray[iIndexIn])) {
                    i2++;
                } else {
                    charArray[iIndexIn - i2] = charArray[iIndexIn];
                    iIndexIn++;
                }
            }
            return new String(charArray, 0, iIndexIn - i2);
        }
    }

    public String replaceFrom(CharSequence sequence, char replacement) {
        String string = sequence.toString();
        int iIndexIn = indexIn(string);
        if (iIndexIn == -1) {
            return string;
        }
        char[] charArray = string.toCharArray();
        charArray[iIndexIn] = replacement;
        while (true) {
            iIndexIn++;
            if (iIndexIn >= charArray.length) {
                return new String(charArray);
            }
            if (matches(charArray[iIndexIn])) {
                charArray[iIndexIn] = replacement;
            }
        }
    }

    public String retainFrom(CharSequence sequence) {
        return negate().removeFrom(sequence);
    }

    public String toString() {
        return super.toString();
    }

    public String trimAndCollapseFrom(CharSequence sequence, char replacement) {
        int length = sequence.length();
        int i2 = length - 1;
        int i3 = 0;
        while (i3 < length && matches(sequence.charAt(i3))) {
            i3++;
        }
        int i4 = i2;
        while (i4 > i3 && matches(sequence.charAt(i4))) {
            i4--;
        }
        if (i3 == 0 && i4 == i2) {
            return collapseFrom(sequence, replacement);
        }
        int i5 = i4 + 1;
        return finishCollapseFrom(sequence, i3, i5, replacement, new StringBuilder(i5 - i3), false);
    }

    public String trimFrom(CharSequence sequence) {
        int length = sequence.length();
        int i2 = 0;
        while (i2 < length && matches(sequence.charAt(i2))) {
            i2++;
        }
        int i3 = length - 1;
        while (i3 > i2 && matches(sequence.charAt(i3))) {
            i3--;
        }
        return sequence.subSequence(i2, i3 + 1).toString();
    }

    public String trimLeadingFrom(CharSequence sequence) {
        int length = sequence.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!matches(sequence.charAt(i2))) {
                return sequence.subSequence(i2, length).toString();
            }
        }
        return "";
    }

    public String trimTrailingFrom(CharSequence sequence) {
        for (int length = sequence.length() - 1; length >= 0; length--) {
            if (!matches(sequence.charAt(length))) {
                return sequence.subSequence(0, length + 1).toString();
            }
        }
        return "";
    }

    @Override // defpackage.rqc
    @Deprecated
    public boolean apply(Character character) {
        return matches(character.charValue());
    }

    public int indexIn(CharSequence sequence, int start) {
        int length = sequence.length();
        bqc.checkPositionIndex(start, length);
        while (start < length) {
            if (matches(sequence.charAt(start))) {
                return start;
            }
            start++;
        }
        return -1;
    }

    public String replaceFrom(CharSequence sequence, CharSequence replacement) {
        int length = replacement.length();
        if (length == 0) {
            return removeFrom(sequence);
        }
        int i2 = 0;
        if (length == 1) {
            return replaceFrom(sequence, replacement.charAt(0));
        }
        String string = sequence.toString();
        int iIndexIn = indexIn(string);
        if (iIndexIn == -1) {
            return string;
        }
        int length2 = string.length();
        StringBuilder sb = new StringBuilder(((length2 * 3) / 2) + 16);
        do {
            sb.append((CharSequence) string, i2, iIndexIn);
            sb.append(replacement);
            i2 = iIndexIn + 1;
            iIndexIn = indexIn(string, i2);
        } while (iIndexIn != -1);
        sb.append((CharSequence) string, i2, length2);
        return sb.toString();
    }
}
