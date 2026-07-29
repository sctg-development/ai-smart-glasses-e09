package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
public final class jh {
    @dza
    public static final View getItemView(@dza ViewGroup viewGroup, @zj8 int i) {
        t08.checkParameterIsNotNull(viewGroup, "$this$getItemView");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false);
        t08.checkExpressionValueIsNotNull(viewInflate, "LayoutInflater.from(this…layoutResId, this, false)");
        return viewInflate;
    }
}
