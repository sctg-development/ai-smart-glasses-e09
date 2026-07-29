package defpackage;

import androidx.compose.ui.focus.c;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class ze8 implements af8 {
    public static final int d = 8;

    @k1b
    public final g8f a;
    public bf8 b;
    public cb6 c;

    public ze8(@k1b g8f g8fVar) {
        this.a = g8fVar;
    }

    @Override // defpackage.af8
    /* JADX INFO: renamed from: defaultKeyboardAction-KlQnJC8 */
    public void mo120defaultKeyboardActionKlQnJC8(int i) {
        sj7.a aVar = sj7.b;
        if (sj7.m4345equalsimpl0(i, aVar.m4361getNexteUduSuo())) {
            getFocusManager().mo480moveFocus3ESFkO8(c.b.m499getNextdhqQ8s());
            return;
        }
        if (sj7.m4345equalsimpl0(i, aVar.m4363getPreviouseUduSuo())) {
            getFocusManager().mo480moveFocus3ESFkO8(c.b.m500getPreviousdhqQ8s());
            return;
        }
        if (!sj7.m4345equalsimpl0(i, aVar.m4359getDoneeUduSuo())) {
            if (sj7.m4345equalsimpl0(i, aVar.m4360getGoeUduSuo()) ? true : sj7.m4345equalsimpl0(i, aVar.m4364getSearcheUduSuo()) ? true : sj7.m4345equalsimpl0(i, aVar.m4365getSendeUduSuo()) ? true : sj7.m4345equalsimpl0(i, aVar.m4358getDefaulteUduSuo())) {
                return;
            }
            sj7.m4345equalsimpl0(i, aVar.m4362getNoneeUduSuo());
        } else {
            g8f g8fVar = this.a;
            if (g8fVar != null) {
                g8fVar.hide();
            }
        }
    }

    @dza
    public final cb6 getFocusManager() {
        cb6 cb6Var = this.c;
        if (cb6Var != null) {
            return cb6Var;
        }
        t08.throwUninitializedPropertyAccessException("focusManager");
        return null;
    }

    @dza
    public final bf8 getKeyboardActions() {
        bf8 bf8Var = this.b;
        if (bf8Var != null) {
            return bf8Var;
        }
        t08.throwUninitializedPropertyAccessException("keyboardActions");
        return null;
    }

    /* JADX INFO: renamed from: runAction-KlQnJC8, reason: not valid java name */
    public final void m5612runActionKlQnJC8(int i) {
        gm6<af8, u1h> onSend;
        sj7.a aVar = sj7.b;
        u1h u1hVar = null;
        if (sj7.m4345equalsimpl0(i, aVar.m4359getDoneeUduSuo())) {
            onSend = getKeyboardActions().getOnDone();
        } else if (sj7.m4345equalsimpl0(i, aVar.m4360getGoeUduSuo())) {
            onSend = getKeyboardActions().getOnGo();
        } else if (sj7.m4345equalsimpl0(i, aVar.m4361getNexteUduSuo())) {
            onSend = getKeyboardActions().getOnNext();
        } else if (sj7.m4345equalsimpl0(i, aVar.m4363getPreviouseUduSuo())) {
            onSend = getKeyboardActions().getOnPrevious();
        } else if (sj7.m4345equalsimpl0(i, aVar.m4364getSearcheUduSuo())) {
            onSend = getKeyboardActions().getOnSearch();
        } else if (sj7.m4345equalsimpl0(i, aVar.m4365getSendeUduSuo())) {
            onSend = getKeyboardActions().getOnSend();
        } else {
            if (!(sj7.m4345equalsimpl0(i, aVar.m4358getDefaulteUduSuo()) ? true : sj7.m4345equalsimpl0(i, aVar.m4362getNoneeUduSuo()))) {
                throw new IllegalStateException("invalid ImeAction");
            }
            onSend = null;
        }
        if (onSend != null) {
            onSend.invoke(this);
            u1hVar = u1h.a;
        }
        if (u1hVar == null) {
            mo120defaultKeyboardActionKlQnJC8(i);
        }
    }

    public final void setFocusManager(@dza cb6 cb6Var) {
        this.c = cb6Var;
    }

    public final void setKeyboardActions(@dza bf8 bf8Var) {
        this.b = bf8Var;
    }
}
