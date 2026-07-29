package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import defpackage.c00;
import defpackage.fpd;
import defpackage.fwg;
import defpackage.iaf;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nu7;
import defpackage.o3h;
import defpackage.smd;
import defpackage.yq4;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@c00
@smd(19)
@fpd({fpd.a.LIBRARY})
public final class d {
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 3;
    public static final int i = 16;

    @kya
    public final androidx.emoji2.text.c.m a;

    @kya
    public final androidx.emoji2.text.f b;

    @kya
    public androidx.emoji2.text.c.f c;
    public final boolean d;

    @l1b
    public final int[] e;

    @smd(19)
    public static final class a {
        public static final int a = -1;

        private a() {
        }

        public static int a(CharSequence charSequence, int i, int i2) {
            int length = charSequence.length();
            if (i < 0 || length < i || i2 < 0) {
                return -1;
            }
            while (true) {
                boolean z = false;
                while (i2 != 0) {
                    i--;
                    if (i < 0) {
                        return z ? -1 : 0;
                    }
                    char cCharAt = charSequence.charAt(i);
                    if (z) {
                        if (!Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        i2--;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i2--;
                    } else {
                        if (Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        z = true;
                    }
                }
                return i;
            }
        }

        public static int b(CharSequence charSequence, int i, int i2) {
            int length = charSequence.length();
            if (i < 0 || length < i || i2 < 0) {
                return -1;
            }
            while (true) {
                boolean z = false;
                while (i2 != 0) {
                    if (i >= length) {
                        if (z) {
                            return -1;
                        }
                        return length;
                    }
                    char cCharAt = charSequence.charAt(i);
                    if (z) {
                        if (!Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i2--;
                        i++;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i2--;
                        i++;
                    } else {
                        if (Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i++;
                        z = true;
                    }
                }
                return i;
            }
        }
    }

    public static class b implements c<o3h> {

        @l1b
        public o3h a;
        public final androidx.emoji2.text.c.m b;

        public b(@l1b o3h o3hVar, androidx.emoji2.text.c.m mVar) {
            this.a = o3hVar;
            this.b = mVar;
        }

        @Override // androidx.emoji2.text.d.c
        public boolean handleEmoji(@kya CharSequence charSequence, int i, int i2, fwg fwgVar) {
            if (fwgVar.isPreferredSystemRender()) {
                return true;
            }
            if (this.a == null) {
                this.a = new o3h(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.a.setSpan(this.b.createSpan(fwgVar), i, i2, 33);
            return true;
        }

        @Override // androidx.emoji2.text.d.c
        public o3h getResult() {
            return this.a;
        }
    }

    public interface c<T> {
        T getResult();

        boolean handleEmoji(@kya CharSequence charSequence, int i, int i2, fwg fwgVar);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.d$d, reason: collision with other inner class name */
    public static class C0127d implements c<C0127d> {
        public final int a;
        public int b = -1;
        public int c = -1;

        public C0127d(int i) {
            this.a = i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.emoji2.text.d.c
        public C0127d getResult() {
            return this;
        }

        @Override // androidx.emoji2.text.d.c
        public boolean handleEmoji(@kya CharSequence charSequence, int i, int i2, fwg fwgVar) {
            int i3 = this.a;
            if (i > i3 || i3 >= i2) {
                return i2 <= i3;
            }
            this.b = i;
            this.c = i2;
            return false;
        }
    }

    public static class e implements c<e> {
        public final String a;

        public e(String str) {
            this.a = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.emoji2.text.d.c
        public e getResult() {
            return this;
        }

        @Override // androidx.emoji2.text.d.c
        public boolean handleEmoji(@kya CharSequence charSequence, int i, int i2, fwg fwgVar) {
            if (!TextUtils.equals(charSequence.subSequence(i, i2), this.a)) {
                return true;
            }
            fwgVar.setExclusion(true);
            return false;
        }
    }

    public static final class f {
        public static final int i = 1;
        public static final int j = 2;
        public int a = 1;
        public final androidx.emoji2.text.f.a b;
        public androidx.emoji2.text.f.a c;
        public androidx.emoji2.text.f.a d;
        public int e;
        public int f;
        public final boolean g;
        public final int[] h;

        public f(androidx.emoji2.text.f.a aVar, boolean z, int[] iArr) {
            this.b = aVar;
            this.c = aVar;
            this.g = z;
            this.h = iArr;
        }

        private static boolean isEmojiStyle(int i2) {
            return i2 == 65039;
        }

        private static boolean isTextStyle(int i2) {
            return i2 == 65038;
        }

        private int reset() {
            this.a = 1;
            this.c = this.b;
            this.f = 0;
            return 1;
        }

        private boolean shouldUseEmojiPresentationStyleForSingleCodepoint() {
            if (this.c.b().isDefaultEmoji() || isEmojiStyle(this.e)) {
                return true;
            }
            if (this.g) {
                if (this.h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.h, this.c.b().getCodepointAt(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        public int a(int i2) {
            androidx.emoji2.text.f.a aVarA = this.c.a(i2);
            int iReset = 2;
            if (this.a != 2) {
                if (aVarA == null) {
                    iReset = reset();
                } else {
                    this.a = 2;
                    this.c = aVarA;
                    this.f = 1;
                }
            } else if (aVarA != null) {
                this.c = aVarA;
                this.f++;
            } else if (isTextStyle(i2)) {
                iReset = reset();
            } else if (!isEmojiStyle(i2)) {
                if (this.c.b() != null) {
                    iReset = 3;
                    if (this.f != 1 || shouldUseEmojiPresentationStyleForSingleCodepoint()) {
                        this.d = this.c;
                        reset();
                    } else {
                        iReset = reset();
                    }
                } else {
                    iReset = reset();
                }
            }
            this.e = i2;
            return iReset;
        }

        public fwg b() {
            return this.c.b();
        }

        public fwg c() {
            return this.d.b();
        }

        public boolean d() {
            return this.a == 2 && this.c.b() != null && (this.f > 1 || shouldUseEmojiPresentationStyleForSingleCodepoint());
        }
    }

    public d(@kya androidx.emoji2.text.f fVar, @kya androidx.emoji2.text.c.m mVar, @kya androidx.emoji2.text.c.f fVar2, boolean z, @l1b int[] iArr, @kya Set<int[]> set) {
        this.a = mVar;
        this.b = fVar;
        this.c = fVar2;
        this.d = z;
        this.e = iArr;
        initExclusions(set);
    }

    private static boolean delete(@kya Editable editable, @kya KeyEvent keyEvent, boolean z) {
        yq4[] yq4VarArr;
        if (hasModifiers(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!hasInvalidSelection(selectionStart, selectionEnd) && (yq4VarArr = (yq4[]) editable.getSpans(selectionStart, selectionEnd, yq4.class)) != null && yq4VarArr.length > 0) {
            for (yq4 yq4Var : yq4VarArr) {
                int spanStart = editable.getSpanStart(yq4Var);
                int spanEnd = editable.getSpanEnd(yq4Var);
                if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e(@kya InputConnection inputConnection, @kya Editable editable, @nu7(from = 0) int i2, @nu7(from = 0) int i3, boolean z) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i2 >= 0 && i3 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (hasInvalidSelection(selectionStart, selectionEnd)) {
                return false;
            }
            if (z) {
                iMax = a.a(editable, selectionStart, Math.max(i2, 0));
                iMin = a.b(editable, selectionEnd, Math.max(i3, 0));
                if (iMax == -1 || iMin == -1) {
                    return false;
                }
            } else {
                iMax = Math.max(selectionStart - i2, 0);
                iMin = Math.min(selectionEnd + i3, editable.length());
            }
            yq4[] yq4VarArr = (yq4[]) editable.getSpans(iMax, iMin, yq4.class);
            if (yq4VarArr != null && yq4VarArr.length > 0) {
                for (yq4 yq4Var : yq4VarArr) {
                    int spanStart = editable.getSpanStart(yq4Var);
                    int spanEnd = editable.getSpanEnd(yq4Var);
                    iMax = Math.min(spanStart, iMax);
                    iMin = Math.max(spanEnd, iMin);
                }
                int iMax2 = Math.max(iMax, 0);
                int iMin2 = Math.min(iMin, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(iMax2, iMin2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    public static boolean f(@kya Editable editable, int i2, @kya KeyEvent keyEvent) {
        boolean zDelete;
        if (i2 != 67) {
            zDelete = i2 != 112 ? false : delete(editable, keyEvent, true);
        } else {
            zDelete = delete(editable, keyEvent, false);
        }
        if (!zDelete) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    private boolean hasGlyph(CharSequence charSequence, int i2, int i3, fwg fwgVar) {
        if (fwgVar.getHasGlyph() == 0) {
            fwgVar.setHasGlyph(this.c.hasGlyph(charSequence, i2, i3, fwgVar.getSdkAdded()));
        }
        return fwgVar.getHasGlyph() == 2;
    }

    private static boolean hasInvalidSelection(int i2, int i3) {
        return i2 == -1 || i3 == -1 || i2 != i3;
    }

    private static boolean hasModifiers(@kya KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    private void initExclusions(@kya Set<int[]> set) {
        if (set.isEmpty()) {
            return;
        }
        for (int[] iArr : set) {
            String str = new String(iArr, 0, iArr.length);
            process(str, 0, str.length(), 1, true, new e(str));
        }
    }

    private <T> T process(@kya CharSequence charSequence, @nu7(from = 0) int i2, @nu7(from = 0) int i3, @nu7(from = 0) int i4, boolean z, c<T> cVar) {
        int iCharCount;
        f fVar = new f(this.b.b(), this.d, this.e);
        int i5 = 0;
        boolean zHandleEmoji = true;
        int iCodePointAt = Character.codePointAt(charSequence, i2);
        loop0: while (true) {
            iCharCount = i2;
            while (true) {
                if (i2 >= i3 || i5 >= i4 || !zHandleEmoji) {
                    break loop0;
                }
                int iA = fVar.a(iCodePointAt);
                if (iA == 1) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                    if (iCharCount < i3) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                    i2 = iCharCount;
                } else if (iA == 2) {
                    i2 += Character.charCount(iCodePointAt);
                    if (i2 < i3) {
                        iCodePointAt = Character.codePointAt(charSequence, i2);
                    }
                } else if (iA != 3) {
                }
            }
            if (z || !hasGlyph(charSequence, iCharCount, i2, fVar.c())) {
                zHandleEmoji = cVar.handleEmoji(charSequence, iCharCount, i2, fVar.c());
                i5++;
            }
        }
        if (fVar.d() && i5 < i4 && zHandleEmoji && (z || !hasGlyph(charSequence, iCharCount, i2, fVar.b()))) {
            cVar.handleEmoji(charSequence, iCharCount, i2, fVar.b());
        }
        return cVar.getResult();
    }

    public int a(@kya CharSequence charSequence, @nu7(from = 0) int i2) {
        if (i2 < 0 || i2 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            yq4[] yq4VarArr = (yq4[]) spanned.getSpans(i2, i2 + 1, yq4.class);
            if (yq4VarArr.length > 0) {
                return spanned.getSpanEnd(yq4VarArr[0]);
            }
        }
        return ((C0127d) process(charSequence, Math.max(0, i2 - 16), Math.min(charSequence.length(), i2 + 16), Integer.MAX_VALUE, true, new C0127d(i2))).c;
    }

    public int b(@kya CharSequence charSequence) {
        return c(charSequence, this.b.a());
    }

    public int c(@kya CharSequence charSequence, int i2) {
        f fVar = new f(this.b.b(), this.d, this.e);
        int length = charSequence.length();
        int iCharCount = 0;
        int i3 = 0;
        int i4 = 0;
        while (iCharCount < length) {
            int iCodePointAt = Character.codePointAt(charSequence, iCharCount);
            int iA = fVar.a(iCodePointAt);
            fwg fwgVarB = fVar.b();
            if (iA == 1) {
                iCharCount += Character.charCount(iCodePointAt);
                i4 = 0;
            } else if (iA == 2) {
                iCharCount += Character.charCount(iCodePointAt);
            } else if (iA == 3) {
                fwgVarB = fVar.c();
                if (fwgVarB.getCompatAdded() <= i2) {
                    i3++;
                }
            }
            if (fwgVarB != null && fwgVarB.getCompatAdded() <= i2) {
                i4++;
            }
        }
        if (i3 != 0) {
            return 2;
        }
        if (!fVar.d() || fVar.b().getCompatAdded() > i2) {
            return i4 == 0 ? 0 : 2;
        }
        return 1;
    }

    public int d(@kya CharSequence charSequence, @nu7(from = 0) int i2) {
        if (i2 < 0 || i2 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            yq4[] yq4VarArr = (yq4[]) spanned.getSpans(i2, i2 + 1, yq4.class);
            if (yq4VarArr.length > 0) {
                return spanned.getSpanStart(yq4VarArr[0]);
            }
        }
        return ((C0127d) process(charSequence, Math.max(0, i2 - 16), Math.min(charSequence.length(), i2 + 16), Integer.MAX_VALUE, true, new C0127d(i2))).b;
    }

    public CharSequence g(@kya CharSequence charSequence, @nu7(from = 0) int i2, @nu7(from = 0) int i3, @nu7(from = 0) int i4, boolean z) {
        o3h o3hVar;
        yq4[] yq4VarArr;
        boolean z2 = charSequence instanceof iaf;
        if (z2) {
            ((iaf) charSequence).beginBatchEdit();
        }
        if (!z2) {
            try {
                o3hVar = charSequence instanceof Spannable ? new o3h((Spannable) charSequence) : (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i2 + (-1), i3 + 1, yq4.class) > i3) ? null : new o3h(charSequence);
            } finally {
                if (z2) {
                    ((iaf) charSequence).endBatchEdit();
                }
            }
        }
        if (o3hVar != null && (yq4VarArr = (yq4[]) o3hVar.getSpans(i2, i3, yq4.class)) != null && yq4VarArr.length > 0) {
            for (yq4 yq4Var : yq4VarArr) {
                int spanStart = o3hVar.getSpanStart(yq4Var);
                int spanEnd = o3hVar.getSpanEnd(yq4Var);
                if (spanStart != i3) {
                    o3hVar.removeSpan(yq4Var);
                }
                i2 = Math.min(spanStart, i2);
                i3 = Math.max(spanEnd, i3);
            }
        }
        int i5 = i3;
        if (i2 != i5 && i2 < charSequence.length()) {
            if (i4 != Integer.MAX_VALUE && o3hVar != null) {
                i4 -= ((yq4[]) o3hVar.getSpans(0, o3hVar.length(), yq4.class)).length;
            }
            o3h o3hVar2 = (o3h) process(charSequence, i2, i5, i4, z, new b(o3hVar, this.a));
            return o3hVar2 != null ? o3hVar2.a() : charSequence;
        }
        return charSequence;
    }
}
