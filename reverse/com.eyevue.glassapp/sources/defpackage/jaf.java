package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class jaf implements Appendable, CharSequence {
    public final StringBuilder a;
    public final Deque<a> b;

    public static class a {
        public final Object a;
        public int b;
        public int c;
        public final int d;

        public a(@kya Object obj, int i, int i2, int i3) {
            this.a = obj;
            this.b = i;
            this.c = i2;
            this.d = i3;
        }
    }

    public static class b extends SpannableStringBuilder {
        public b(CharSequence charSequence) {
            super(charSequence);
        }
    }

    public jaf() {
        this("");
    }

    @mkh
    public static boolean a(int i, int i2, int i3) {
        return i3 > i2 && i2 >= 0 && i3 <= i;
    }

    private void copySpans(int i, @l1b CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            boolean z = spanned instanceof b;
            Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
            int length = spans != null ? spans.length : 0;
            if (length > 0) {
                if (!z) {
                    for (int i2 = 0; i2 < length; i2++) {
                        Object obj = spans[i2];
                        setSpan(obj, spanned.getSpanStart(obj) + i, spanned.getSpanEnd(obj) + i, spanned.getSpanFlags(obj));
                    }
                    return;
                }
                for (int i3 = length - 1; i3 >= 0; i3--) {
                    Object obj2 = spans[i3];
                    setSpan(obj2, spanned.getSpanStart(obj2) + i, spanned.getSpanEnd(obj2) + i, spanned.getSpanFlags(obj2));
                }
            }
        }
    }

    public static void setSpans(@kya jaf jafVar, @l1b Object obj, int i, int i2) {
        if (obj == null || !a(jafVar.length(), i, i2)) {
            return;
        }
        setSpansInternal(jafVar, obj, i, i2);
    }

    private static void setSpansInternal(@kya jaf jafVar, @l1b Object obj, int i, int i2) {
        if (obj != null) {
            if (!obj.getClass().isArray()) {
                jafVar.setSpan(obj, i, i2, 33);
                return;
            }
            for (Object obj2 : (Object[]) obj) {
                setSpansInternal(jafVar, obj2, i, i2);
            }
        }
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.a.charAt(i);
    }

    public void clear() {
        this.a.setLength(0);
        this.b.clear();
    }

    @kya
    public List<a> getSpans(int i, int i2) {
        int i3;
        int length = length();
        if (!a(length, i, i2)) {
            return Collections.emptyList();
        }
        if (i == 0 && length == i2) {
            ArrayList arrayList = new ArrayList(this.b);
            Collections.reverse(arrayList);
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(0);
        Iterator<a> itDescendingIterator = this.b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            a next = itDescendingIterator.next();
            int i4 = next.b;
            if ((i4 >= i && i4 < i2) || (((i3 = next.c) <= i2 && i3 > i) || (i4 < i && i3 > i2))) {
                arrayList2.add(next);
            }
        }
        return Collections.unmodifiableList(arrayList2);
    }

    public char lastChar() {
        return this.a.charAt(length() - 1);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.a.length();
    }

    @kya
    public CharSequence removeFromEnd(int i) {
        a next;
        int i2;
        int length = length();
        b bVar = new b(this.a.subSequence(i, length));
        Iterator<a> it = this.b.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            int i3 = next.b;
            if (i3 >= i && (i2 = next.c) <= length) {
                bVar.setSpan(next.a, i3 - i, i2 - i, 33);
                it.remove();
            }
        }
        this.a.replace(i, length, "");
        return bVar;
    }

    @kya
    public jaf setSpan(@kya Object obj, int i) {
        return setSpan(obj, i, length());
    }

    @kya
    public SpannableStringBuilder spannableStringBuilder() {
        b bVar = new b(this.a);
        for (a aVar : this.b) {
            bVar.setSpan(aVar.a, aVar.b, aVar.c, aVar.d);
        }
        return bVar;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        List<a> spans = getSpans(i, i2);
        if (spans.isEmpty()) {
            return this.a.subSequence(i, i2);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.a.subSequence(i, i2));
        int length = spannableStringBuilder.length();
        for (a aVar : spans) {
            int iMax = Math.max(0, aVar.b - i);
            spannableStringBuilder.setSpan(aVar.a, iMax, Math.min(length, (aVar.c - aVar.b) + iMax), aVar.d);
        }
        return spannableStringBuilder;
    }

    @kya
    public CharSequence text() {
        return spannableStringBuilder();
    }

    @Override // java.lang.CharSequence
    @kya
    public String toString() {
        return this.a.toString();
    }

    public jaf(@kya CharSequence charSequence) {
        this.b = new ArrayDeque(8);
        this.a = new StringBuilder(charSequence);
        copySpans(0, charSequence);
    }

    @kya
    public jaf setSpan(@kya Object obj, int i, int i2) {
        return setSpan(obj, i, i2, 33);
    }

    @kya
    public jaf setSpan(@kya Object obj, int i, int i2, int i3) {
        this.b.push(new a(obj, i, i2, i3));
        return this;
    }

    @kya
    public jaf append(@kya String str) {
        this.a.append(str);
        return this;
    }

    @Override // java.lang.Appendable
    @kya
    public jaf append(char c) {
        this.a.append(c);
        return this;
    }

    @Override // java.lang.Appendable
    @kya
    public jaf append(@kya CharSequence charSequence) {
        copySpans(length(), charSequence);
        this.a.append(charSequence);
        return this;
    }

    @Override // java.lang.Appendable
    @kya
    public jaf append(CharSequence charSequence, int i, int i2) {
        CharSequence charSequenceSubSequence = charSequence.subSequence(i, i2);
        copySpans(length(), charSequenceSubSequence);
        this.a.append(charSequenceSubSequence);
        return this;
    }

    @kya
    public jaf append(@kya CharSequence charSequence, @kya Object obj) {
        int length = length();
        append(charSequence);
        setSpan(obj, length);
        return this;
    }

    @kya
    public jaf append(@kya CharSequence charSequence, @kya Object obj, int i) {
        int length = length();
        append(charSequence);
        setSpan(obj, length, length(), i);
        return this;
    }
}
