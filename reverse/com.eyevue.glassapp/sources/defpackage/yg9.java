package defpackage;

import org.slf4j.IMarkerFactory;
import org.slf4j.impl.StaticMarkerBinder;

/* JADX INFO: loaded from: classes7.dex */
public class yg9 {
    public static IMarkerFactory a;

    static {
        try {
            a = bwCompatibleGetMarkerFactoryFromBinder();
        } catch (Exception e) {
            c9h.report("Unexpected failure while binding MarkerFactory", e);
        } catch (NoClassDefFoundError unused) {
            a = new ut0();
        }
    }

    private yg9() {
    }

    private static IMarkerFactory bwCompatibleGetMarkerFactoryFromBinder() throws NoClassDefFoundError {
        try {
            return StaticMarkerBinder.getSingleton().getMarkerFactory();
        } catch (NoSuchMethodError unused) {
            return StaticMarkerBinder.SINGLETON.getMarkerFactory();
        }
    }

    public static vg9 getDetachedMarker(String str) {
        return a.getDetachedMarker(str);
    }

    public static IMarkerFactory getIMarkerFactory() {
        return a;
    }

    public static vg9 getMarker(String str) {
        return a.getMarker(str);
    }
}
