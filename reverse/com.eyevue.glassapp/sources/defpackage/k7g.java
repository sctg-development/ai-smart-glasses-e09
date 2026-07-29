package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,97:1\n65#1:98\n77#1,4:99\n93#1,3:103\n65#1,16:106\n93#1,3:122\n65#1,16:125\n93#1,3:141\n*S KotlinDebug\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n35#1:98\n35#1:99,4\n35#1:103,3\n49#1:106,16\n49#1:122,3\n58#1:125,16\n58#1:141,3\n*E\n"})
public final class k7g {

    @p9f({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$1\n*L\n1#1,97:1\n*E\n"})
    public static final class a extends ah8 implements en6<CharSequence, Integer, Integer, Integer, u1h> {
        public static final a a = new a();

        public a() {
            super(4);
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(CharSequence charSequence, Integer num, Integer num2, Integer num3) {
            invoke(charSequence, num.intValue(), num2.intValue(), num3.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    @p9f({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$2\n*L\n1#1,97:1\n*E\n"})
    public static final class b extends ah8 implements en6<CharSequence, Integer, Integer, Integer, u1h> {
        public static final b a = new b();

        public b() {
            super(4);
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(CharSequence charSequence, Integer num, Integer num2, Integer num3) {
            invoke(charSequence, num.intValue(), num2.intValue(), num3.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    @p9f({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$3\n*L\n1#1,97:1\n*E\n"})
    public static final class c extends ah8 implements gm6<Editable, u1h> {
        public static final c a = new c();

        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Editable editable) {
            invoke2(editable);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Editable editable) {
        }
    }

    @p9f({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1\n*L\n1#1,97:1\n*E\n"})
    public static final class d implements TextWatcher {
        public final /* synthetic */ gm6<Editable, u1h> a;
        public final /* synthetic */ en6<CharSequence, Integer, Integer, Integer, u1h> b;
        public final /* synthetic */ en6<CharSequence, Integer, Integer, Integer, u1h> c;

        /* JADX WARN: Multi-variable type inference failed */
        public d(gm6<? super Editable, u1h> gm6Var, en6<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, u1h> en6Var, en6<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, u1h> en6Var2) {
            this.a = gm6Var;
            this.b = en6Var;
            this.c = en6Var2;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@k1b Editable editable) {
            this.a.invoke(editable);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@k1b CharSequence charSequence, int i, int i2, int i3) {
            this.b.invoke(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@k1b CharSequence charSequence, int i, int i2, int i3) {
            this.c.invoke(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        }
    }

    @p9f({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$1\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$2\n*L\n1#1,97:1\n71#2:98\n77#3:99\n*E\n"})
    public static final class e implements TextWatcher {
        public final /* synthetic */ gm6 a;

        public e(gm6 gm6Var) {
            this.a = gm6Var;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@k1b Editable editable) {
            this.a.invoke(editable);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@k1b CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@k1b CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    @p9f({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$3\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$2\n*L\n1#1,97:1\n78#2:98\n77#3:99\n*E\n"})
    public static final class f implements TextWatcher {
        public final /* synthetic */ en6 a;

        public f(en6 en6Var) {
            this.a = en6Var;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@k1b Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@k1b CharSequence charSequence, int i, int i2, int i3) {
            this.a.invoke(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@k1b CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    @p9f({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$3\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$1\n*L\n1#1,97:1\n78#2:98\n71#3:99\n*E\n"})
    public static final class g implements TextWatcher {
        public final /* synthetic */ en6 a;

        public g(en6 en6Var) {
            this.a = en6Var;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@k1b Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@k1b CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@k1b CharSequence charSequence, int i, int i2, int i3) {
            this.a.invoke(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        }
    }

    @dza
    public static final TextWatcher addTextChangedListener(@dza TextView textView, @dza en6<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, u1h> en6Var, @dza en6<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, u1h> en6Var2, @dza gm6<? super Editable, u1h> gm6Var) {
        d dVar = new d(gm6Var, en6Var, en6Var2);
        textView.addTextChangedListener(dVar);
        return dVar;
    }

    public static /* synthetic */ TextWatcher addTextChangedListener$default(TextView textView, en6 en6Var, en6 en6Var2, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            en6Var = a.a;
        }
        if ((i & 2) != 0) {
            en6Var2 = b.a;
        }
        if ((i & 4) != 0) {
            gm6Var = c.a;
        }
        d dVar = new d(gm6Var, en6Var, en6Var2);
        textView.addTextChangedListener(dVar);
        return dVar;
    }

    @dza
    public static final TextWatcher doAfterTextChanged(@dza TextView textView, @dza gm6<? super Editable, u1h> gm6Var) {
        e eVar = new e(gm6Var);
        textView.addTextChangedListener(eVar);
        return eVar;
    }

    @dza
    public static final TextWatcher doBeforeTextChanged(@dza TextView textView, @dza en6<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, u1h> en6Var) {
        f fVar = new f(en6Var);
        textView.addTextChangedListener(fVar);
        return fVar;
    }

    @dza
    public static final TextWatcher doOnTextChanged(@dza TextView textView, @dza en6<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, u1h> en6Var) {
        g gVar = new g(en6Var);
        textView.addTextChangedListener(gVar);
        return gVar;
    }
}
