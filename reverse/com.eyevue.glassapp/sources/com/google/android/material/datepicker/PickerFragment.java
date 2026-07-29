package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import defpackage.snb;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes4.dex */
abstract class PickerFragment<S> extends Fragment {
    public final LinkedHashSet<snb<S>> a = new LinkedHashSet<>();

    public void a() {
        this.a.clear();
    }

    public boolean addOnSelectionChangedListener(snb<S> snbVar) {
        return this.a.add(snbVar);
    }

    public boolean b(snb<S> snbVar) {
        return this.a.remove(snbVar);
    }

    public abstract DateSelector<S> getDateSelector();
}
