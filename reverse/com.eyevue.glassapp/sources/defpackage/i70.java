package defpackage;

import com.google.firebase.Timestamp;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class i70 implements gng {
    public final List<fah> a;

    public static class a extends i70 {
        public a(List<fah> list) {
            super(list);
        }

        @Override // defpackage.i70
        public fah a(@l1b fah fahVar) {
            k70.b bVarB = i70.b(fahVar);
            for (fah fahVar2 : getElements()) {
                int i = 0;
                while (i < bVarB.getValuesCount()) {
                    if (wah.equals(bVarB.getValues(i), fahVar2)) {
                        bVarB.removeValues(i);
                    } else {
                        i++;
                    }
                }
            }
            return fah.newBuilder().setArrayValue(bVarB).build();
        }
    }

    public static class b extends i70 {
        public b(List<fah> list) {
            super(list);
        }

        @Override // defpackage.i70
        public fah a(@l1b fah fahVar) {
            k70.b bVarB = i70.b(fahVar);
            for (fah fahVar2 : getElements()) {
                if (!wah.contains(bVarB, fahVar2)) {
                    bVarB.addValues(fahVar2);
                }
            }
            return fah.newBuilder().setArrayValue(bVarB).build();
        }
    }

    public i70(List<fah> list) {
        this.a = Collections.unmodifiableList(list);
    }

    public static k70.b b(@l1b fah fahVar) {
        return wah.isArray(fahVar) ? fahVar.getArrayValue().toBuilder() : k70.newBuilder();
    }

    public abstract fah a(@l1b fah fahVar);

    @Override // defpackage.gng
    public fah applyToLocalView(@l1b fah fahVar, Timestamp timestamp) {
        return a(fahVar);
    }

    @Override // defpackage.gng
    public fah applyToRemoteDocument(@l1b fah fahVar, fah fahVar2) {
        return a(fahVar);
    }

    @Override // defpackage.gng
    @l1b
    public fah computeBaseValue(@l1b fah fahVar) {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((i70) obj).a);
    }

    public List<fah> getElements() {
        return this.a;
    }

    public int hashCode() {
        return (getClass().hashCode() * 31) + this.a.hashCode();
    }
}
