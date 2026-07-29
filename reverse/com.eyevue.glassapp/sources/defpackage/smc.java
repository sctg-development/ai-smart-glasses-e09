package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.customview.poolingcontainer.R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "PoolingContainer")
public final class smc {
    public static final int a = R.id.pooling_container_listener_holder_tag;
    public static final int b = R.id.is_pooling_container_tag;

    @nrf({"ExecutorRegistration"})
    public static final void addPoolingContainerListener(@dza View view, @dza tmc tmcVar) {
        t08.checkNotNullParameter(view, "<this>");
        t08.checkNotNullParameter(tmcVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        getPoolingContainerListenerHolder(view).addListener(tmcVar);
    }

    public static final void callPoolingContainerOnRelease(@dza View view) {
        t08.checkNotNullParameter(view, "<this>");
        Iterator<View> it = ygh.getAllViews(view).iterator();
        while (it.hasNext()) {
            getPoolingContainerListenerHolder(it.next()).onRelease();
        }
    }

    public static final void callPoolingContainerOnReleaseForChildren(@dza ViewGroup viewGroup) {
        t08.checkNotNullParameter(viewGroup, "<this>");
        Iterator<View> it = kgh.getChildren(viewGroup).iterator();
        while (it.hasNext()) {
            getPoolingContainerListenerHolder(it.next()).onRelease();
        }
    }

    private static final umc getPoolingContainerListenerHolder(View view) {
        int i = a;
        umc umcVar = (umc) view.getTag(i);
        if (umcVar != null) {
            return umcVar;
        }
        umc umcVar2 = new umc();
        view.setTag(i, umcVar2);
        return umcVar2;
    }

    public static final boolean isPoolingContainer(@dza View view) {
        t08.checkNotNullParameter(view, "<this>");
        Object tag = view.getTag(b);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean isWithinPoolingContainer(@dza View view) {
        t08.checkNotNullParameter(view, "<this>");
        for (Object obj : ygh.getAncestors(view)) {
            if ((obj instanceof View) && isPoolingContainer((View) obj)) {
                return true;
            }
        }
        return false;
    }

    @nrf({"ExecutorRegistration"})
    public static final void removePoolingContainerListener(@dza View view, @dza tmc tmcVar) {
        t08.checkNotNullParameter(view, "<this>");
        t08.checkNotNullParameter(tmcVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        getPoolingContainerListenerHolder(view).removeListener(tmcVar);
    }

    public static final void setPoolingContainer(@dza View view, boolean z) {
        t08.checkNotNullParameter(view, "<this>");
        view.setTag(b, Boolean.valueOf(z));
    }
}
