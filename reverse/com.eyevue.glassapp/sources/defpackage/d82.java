package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@kp4
public abstract class d82<V, C> extends ui<V, C> {

    @tv1
    @jm8
    public List<b<V>> Z;

    public static final class a<V> extends d82<V, List<V>> {
        public a(gk7<? extends lx8<? extends V>> futures, boolean allMustSucceed) {
            super(futures, allMustSucceed);
            A();
        }

        @Override // defpackage.d82
        public List<V> combine(List<b<V>> values) {
            ArrayList arrayListNewArrayListWithCapacity = dy8.newArrayListWithCapacity(values.size());
            Iterator<b<V>> it = values.iterator();
            while (it.hasNext()) {
                b<V> next = it.next();
                arrayListNewArrayListWithCapacity.add(next != null ? next.a : null);
            }
            return Collections.unmodifiableList(arrayListNewArrayListWithCapacity);
        }
    }

    public static final class b<V> {

        @hzb
        public final V a;

        public b(@hzb V value) {
            this.a = value;
        }
    }

    public d82(gk7<? extends lx8<? extends V>> futures, boolean allMustSucceed) {
        super(futures, allMustSucceed, true);
        List<b<V>> listEmptyList = futures.isEmpty() ? Collections.emptyList() : dy8.newArrayListWithCapacity(futures.size());
        for (int i = 0; i < futures.size(); i++) {
            listEmptyList.add(null);
        }
        this.Z = listEmptyList;
    }

    @Override // defpackage.ui
    public void B(ui.a reason) {
        super.B(reason);
        this.Z = null;
    }

    public abstract C combine(List<b<V>> values);

    @Override // defpackage.ui
    public final void y(int index, @hzb V returnValue) {
        List<b<V>> list = this.Z;
        if (list != null) {
            list.set(index, new b<>(returnValue));
        }
    }

    @Override // defpackage.ui
    public final void z() {
        List<b<V>> list = this.Z;
        if (list != null) {
            set(combine(list));
        }
    }
}
