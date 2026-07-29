package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public abstract class lse<T> {

    @fpd({fpd.a.LIBRARY})
    public static class a extends lse<Void> {
        @Override // defpackage.lse
        public /* bridge */ /* synthetic */ Void addShortcuts(List list) {
            return addShortcuts2((List<ise>) list);
        }

        @Override // defpackage.lse
        public /* bridge */ /* synthetic */ Void removeShortcuts(List list) {
            return removeShortcuts2((List<String>) list);
        }

        @Override // defpackage.lse
        /* JADX INFO: renamed from: addShortcuts, reason: avoid collision after fix types in other method */
        public Void addShortcuts2(List<ise> list) {
            return null;
        }

        @Override // defpackage.lse
        public Void removeAllShortcuts() {
            return null;
        }

        @Override // defpackage.lse
        /* JADX INFO: renamed from: removeShortcuts, reason: avoid collision after fix types in other method */
        public Void removeShortcuts2(List<String> list) {
            return null;
        }
    }

    @c00
    public abstract T addShortcuts(List<ise> list);

    @ayh
    public List<ise> getShortcuts() throws Exception {
        return new ArrayList();
    }

    @c00
    public abstract T removeAllShortcuts();

    @c00
    public abstract T removeShortcuts(List<String> list);
}
