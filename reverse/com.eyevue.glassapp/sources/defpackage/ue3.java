package defpackage;

import android.view.View;
import androidx.databinding.DataBindingComponent;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public abstract class ue3 {
    @kya
    public List<ue3> collectDependencies() {
        return Collections.emptyList();
    }

    public abstract String convertBrIdToString(int i);

    public abstract fgh getDataBinder(DataBindingComponent dataBindingComponent, View view, int i);

    public abstract fgh getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i);

    public abstract int getLayoutId(String str);
}
