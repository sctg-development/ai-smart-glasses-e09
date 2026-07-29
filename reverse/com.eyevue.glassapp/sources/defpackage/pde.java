package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class pde {

    public static final class a implements x1g {
        public long a;
        public long b;
        public final /* synthetic */ dm6<ri8> c;
        public final /* synthetic */ cee d;
        public final /* synthetic */ long e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(dm6<? extends ri8> dm6Var, cee ceeVar, long j) {
            this.c = dm6Var;
            this.d = ceeVar;
            this.e = j;
            kib.a aVar = kib.b;
            this.a = aVar.m2915getZeroF1C5BW0();
            this.b = aVar.m2915getZeroF1C5BW0();
        }

        public final long getDragTotalDistance() {
            return this.b;
        }

        public final long getLastPosition() {
            return this.a;
        }

        @Override // defpackage.x1g
        public void onCancel() {
            if (fee.hasSelection(this.d, this.e)) {
                this.d.notifySelectionUpdateEnd();
            }
        }

        @Override // defpackage.x1g
        /* JADX INFO: renamed from: onDown-k-4lQ0M */
        public void mo2554onDownk4lQ0M(long j) {
        }

        @Override // defpackage.x1g
        /* JADX INFO: renamed from: onDrag-k-4lQ0M */
        public void mo2555onDragk4lQ0M(long j) {
            ri8 ri8VarInvoke = this.c.invoke();
            if (ri8VarInvoke != null) {
                cee ceeVar = this.d;
                long j2 = this.e;
                if (ri8VarInvoke.isAttached() && fee.hasSelection(ceeVar, j2)) {
                    long jM2904plusMKHz9U = kib.m2904plusMKHz9U(this.b, j);
                    this.b = jM2904plusMKHz9U;
                    long jM2904plusMKHz9U2 = kib.m2904plusMKHz9U(this.a, jM2904plusMKHz9U);
                    if (ceeVar.mo1021notifySelectionUpdatenjBpvok(ri8VarInvoke, jM2904plusMKHz9U2, this.a, false, lde.a.getWord(), true)) {
                        this.a = jM2904plusMKHz9U2;
                        this.b = kib.b.m2915getZeroF1C5BW0();
                    }
                }
            }
        }

        @Override // defpackage.x1g
        /* JADX INFO: renamed from: onStart-k-4lQ0M */
        public void mo2556onStartk4lQ0M(long j) {
            ri8 ri8VarInvoke = this.c.invoke();
            if (ri8VarInvoke != null) {
                cee ceeVar = this.d;
                if (!ri8VarInvoke.isAttached()) {
                    return;
                }
                ceeVar.mo1022notifySelectionUpdateStartubNVwUQ(ri8VarInvoke, j, lde.a.getWord(), true);
                this.a = j;
            }
            if (fee.hasSelection(this.d, this.e)) {
                this.b = kib.b.m2915getZeroF1C5BW0();
            }
        }

        @Override // defpackage.x1g
        public void onStop() {
            if (fee.hasSelection(this.d, this.e)) {
                this.d.notifySelectionUpdateEnd();
            }
        }

        @Override // defpackage.x1g
        public void onUp() {
        }

        public final void setDragTotalDistance(long j) {
            this.b = j;
        }

        public final void setLastPosition(long j) {
            this.a = j;
        }
    }

    public static final class b implements yja {
        public long a = kib.b.m2915getZeroF1C5BW0();
        public final /* synthetic */ dm6<ri8> b;
        public final /* synthetic */ cee c;
        public final /* synthetic */ long d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(dm6<? extends ri8> dm6Var, cee ceeVar, long j) {
            this.b = dm6Var;
            this.c = ceeVar;
            this.d = j;
        }

        public final long getLastPosition() {
            return this.a;
        }

        @Override // defpackage.yja
        /* JADX INFO: renamed from: onDrag-3MmeM6k */
        public boolean mo2557onDrag3MmeM6k(long j, @dza lde ldeVar) {
            ri8 ri8VarInvoke = this.b.invoke();
            if (ri8VarInvoke == null) {
                return true;
            }
            cee ceeVar = this.c;
            long j2 = this.d;
            if (!ri8VarInvoke.isAttached() || !fee.hasSelection(ceeVar, j2)) {
                return false;
            }
            if (!ceeVar.mo1021notifySelectionUpdatenjBpvok(ri8VarInvoke, j, this.a, false, ldeVar, false)) {
                return true;
            }
            this.a = j;
            return true;
        }

        @Override // defpackage.yja
        public void onDragDone() {
            this.c.notifySelectionUpdateEnd();
        }

        @Override // defpackage.yja
        /* JADX INFO: renamed from: onExtend-k-4lQ0M */
        public boolean mo2558onExtendk4lQ0M(long j) {
            ri8 ri8VarInvoke = this.b.invoke();
            if (ri8VarInvoke == null) {
                return false;
            }
            cee ceeVar = this.c;
            long j2 = this.d;
            if (!ri8VarInvoke.isAttached()) {
                return false;
            }
            if (ceeVar.mo1021notifySelectionUpdatenjBpvok(ri8VarInvoke, j, this.a, false, lde.a.getNone(), false)) {
                this.a = j;
            }
            return fee.hasSelection(ceeVar, j2);
        }

        @Override // defpackage.yja
        /* JADX INFO: renamed from: onExtendDrag-k-4lQ0M */
        public boolean mo2559onExtendDragk4lQ0M(long j) {
            ri8 ri8VarInvoke = this.b.invoke();
            if (ri8VarInvoke == null) {
                return true;
            }
            cee ceeVar = this.c;
            long j2 = this.d;
            if (!ri8VarInvoke.isAttached() || !fee.hasSelection(ceeVar, j2)) {
                return false;
            }
            if (!ceeVar.mo1021notifySelectionUpdatenjBpvok(ri8VarInvoke, j, this.a, false, lde.a.getNone(), false)) {
                return true;
            }
            this.a = j;
            return true;
        }

        @Override // defpackage.yja
        /* JADX INFO: renamed from: onStart-3MmeM6k */
        public boolean mo2560onStart3MmeM6k(long j, @dza lde ldeVar) {
            ri8 ri8VarInvoke = this.b.invoke();
            if (ri8VarInvoke == null) {
                return false;
            }
            cee ceeVar = this.c;
            long j2 = this.d;
            if (!ri8VarInvoke.isAttached()) {
                return false;
            }
            ceeVar.mo1022notifySelectionUpdateStartubNVwUQ(ri8VarInvoke, j, ldeVar, false);
            this.a = j;
            return fee.hasSelection(ceeVar, j2);
        }

        public final void setLastPosition(long j) {
            this.a = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e makeSelectionModifier(cee ceeVar, long j, dm6<? extends ri8> dm6Var) {
        a aVar = new a(dm6Var, ceeVar, j);
        return qde.selectionGestureInput(e.m0, new b(dm6Var, ceeVar, j), aVar);
    }
}
