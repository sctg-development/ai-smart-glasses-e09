package defpackage;

import android.widget.Checkable;
import defpackage.cj9;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public interface cj9<T extends cj9<T>> extends Checkable {

    public interface a<C> {
        void onCheckedChanged(C c, boolean z);
    }

    @me7
    int getId();

    void setInternalOnCheckedChangeListener(@l1b a<T> aVar);
}
