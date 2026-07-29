package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public interface xg1 {
    View getView();

    boolean isEmpty();

    void refreshText();

    void regNegativeListener(View.OnClickListener onClickListener);

    void regNeutralListener(View.OnClickListener onClickListener);

    void regPositiveListener(View.OnClickListener onClickListener);
}
