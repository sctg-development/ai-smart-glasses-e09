package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface p29 extends LocationListener {
    @Override // android.location.LocationListener
    default void onFlushComplete(int i) {
    }

    @Override // android.location.LocationListener
    default void onLocationChanged(@kya List<Location> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            onLocationChanged(list.get(i));
        }
    }

    @Override // android.location.LocationListener
    default void onProviderDisabled(@kya String str) {
    }

    @Override // android.location.LocationListener
    default void onProviderEnabled(@kya String str) {
    }

    @Override // android.location.LocationListener
    default void onStatusChanged(@kya String str, int i, @l1b Bundle bundle) {
    }
}
