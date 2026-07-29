package defpackage;

import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.widget.TextView;

/* JADX INFO: loaded from: classes6.dex */
public class eka extends a3 {

    @l1b
    public final MovementMethod a;

    public eka(@l1b MovementMethod movementMethod) {
        this.a = movementMethod;
    }

    @kya
    @Deprecated
    public static eka create() {
        return create(LinkMovementMethod.getInstance());
    }

    @kya
    public static eka link() {
        return create(LinkMovementMethod.getInstance());
    }

    @kya
    public static eka none() {
        return new eka(null);
    }

    @Override // defpackage.a3, defpackage.lh9
    public void beforeSetText(@kya TextView textView, @kya Spanned spanned) {
        MovementMethod movementMethod = textView.getMovementMethod();
        MovementMethod movementMethod2 = this.a;
        if (movementMethod != movementMethod2) {
            textView.setMovementMethod(movementMethod2);
        }
    }

    @Override // defpackage.a3, defpackage.lh9
    public void configure(@kya lh9.b bVar) {
        ((h03) bVar.require(h03.class)).hasExplicitMovementMethod(true);
    }

    @kya
    public static eka create(@kya MovementMethod movementMethod) {
        return new eka(movementMethod);
    }
}
