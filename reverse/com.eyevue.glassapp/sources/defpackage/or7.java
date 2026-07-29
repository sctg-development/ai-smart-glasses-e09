package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class or7 implements nr7 {

    @dza
    public final wm6<CharSequence, CharSequence, CharSequence> b;

    /* JADX WARN: Multi-variable type inference failed */
    public or7(@dza wm6<? super CharSequence, ? super CharSequence, ? extends CharSequence> wm6Var) {
        this.b = wm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ or7 copy$default(or7 or7Var, wm6 wm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            wm6Var = or7Var.b;
        }
        return or7Var.copy(wm6Var);
    }

    @dza
    public final wm6<CharSequence, CharSequence, CharSequence> component1() {
        return this.b;
    }

    @dza
    public final or7 copy(@dza wm6<? super CharSequence, ? super CharSequence, ? extends CharSequence> wm6Var) {
        return new or7(wm6Var);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof or7) && t08.areEqual(this.b, ((or7) obj).b);
    }

    @dza
    public final wm6<CharSequence, CharSequence, CharSequence> getTransformation() {
        return this.b;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    @dza
    public String toString() {
        return "InputTransformation.byValue(transformation=" + this.b + ')';
    }

    @Override // defpackage.nr7
    public void transformInput(@dza d2g d2gVar) {
        f2g f2gVarM1206toTextFieldCharSequenceudt6zUU$foundation_release$default = d2g.m1206toTextFieldCharSequenceudt6zUU$foundation_release$default(d2gVar, 0L, null, 3, null);
        CharSequence charSequenceInvoke = this.b.invoke(d2gVar.getOriginalValue$foundation_release(), f2gVarM1206toTextFieldCharSequenceudt6zUU$foundation_release$default);
        if (charSequenceInvoke == f2gVarM1206toTextFieldCharSequenceudt6zUU$foundation_release$default) {
            return;
        }
        if (charSequenceInvoke == d2gVar.getOriginalValue$foundation_release()) {
            d2gVar.revertAllChanges();
        } else {
            d2gVar.setTextIfChanged$foundation_release(charSequenceInvoke);
        }
    }
}
