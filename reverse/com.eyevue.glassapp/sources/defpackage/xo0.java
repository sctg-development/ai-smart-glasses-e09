package defpackage;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import defpackage.fgh;

/* JADX INFO: loaded from: classes4.dex */
public class xo0<BD extends fgh> extends BaseViewHolder {

    @k1b
    public final BD a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo0(@dza View view) {
        super(view);
        t08.checkParameterIsNotNull(view, "view");
        this.a = (BD) ve3.bind(view);
    }

    @k1b
    public final BD getDataBinding() {
        return this.a;
    }
}
