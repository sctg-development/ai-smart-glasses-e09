package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ukf {
    @q8d
    @dza
    @rk2
    public static final String pluralStringResource(@rjc int i, int i2, @k1b jm2 jm2Var, int i3) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1784741530, i3, -1, "androidx.compose.ui.res.pluralStringResource (StringResources.android.kt:73)");
        }
        String quantityString = dpd.resources(jm2Var, 0).getQuantityString(i, i2);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return quantityString;
    }

    @q8d
    @dza
    @rk2
    public static final String[] stringArrayResource(@z60 int i, @k1b jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1562162650, i2, -1, "androidx.compose.ui.res.stringArrayResource (StringResources.android.kt:59)");
        }
        String[] stringArray = dpd.resources(jm2Var, 0).getStringArray(i);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return stringArray;
    }

    @q8d
    @dza
    @rk2
    public static final String stringResource(@tkf int i, @k1b jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1223887937, i2, -1, "androidx.compose.ui.res.stringResource (StringResources.android.kt:32)");
        }
        String string = dpd.resources(jm2Var, 0).getString(i);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return string;
    }

    @q8d
    @dza
    @rk2
    public static final String pluralStringResource(@rjc int i, int i2, @dza Object[] objArr, @k1b jm2 jm2Var, int i3) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(523207213, i3, -1, "androidx.compose.ui.res.pluralStringResource (StringResources.android.kt:88)");
        }
        String quantityString = dpd.resources(jm2Var, 0).getQuantityString(i, i2, Arrays.copyOf(objArr, objArr.length));
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return quantityString;
    }

    @q8d
    @dza
    @rk2
    public static final String stringResource(@tkf int i, @dza Object[] objArr, @k1b jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(2071230100, i2, -1, "androidx.compose.ui.res.stringResource (StringResources.android.kt:46)");
        }
        String string = dpd.resources(jm2Var, 0).getString(i, Arrays.copyOf(objArr, objArr.length));
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return string;
    }
}
