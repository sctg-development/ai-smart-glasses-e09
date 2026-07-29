package com.google.android.gms.location;

import android.content.Intent;
import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.internal.Constants;
import com.google.android.gms.internal.location.zzdh;
import defpackage.kya;
import defpackage.l1b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class GeofencingEvent {
    private final int zza;

    @Geofence.GeofenceTransition
    private final int zzb;

    @l1b
    private final List zzc;

    @l1b
    private final Location zzd;

    private GeofencingEvent(int i, @Geofence.GeofenceTransition int i2, @l1b List list, @l1b Location location) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = list;
        this.zzd = location;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @l1b
    public static GeofencingEvent fromIntent(@kya Intent intent) {
        ArrayList arrayList;
        if (intent == null) {
            return null;
        }
        int intExtra = intent.getIntExtra(Constants.KEY_GMS_ERROR_CODE, -1);
        int intExtra2 = intent.getIntExtra("com.google.android.location.intent.extra.transition", -1);
        if (intExtra2 == -1) {
            intExtra2 = -1;
        } else if (intExtra2 != 1 && intExtra2 != 2) {
            if (intExtra2 == 4) {
                intExtra2 = 4;
            } else {
                intExtra2 = -1;
            }
        }
        ArrayList arrayList2 = (ArrayList) intent.getSerializableExtra("com.google.android.location.intent.extra.geofence_list");
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(arrayList2.size());
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                byte[] bArr = (byte[]) arrayList2.get(i);
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.unmarshall(bArr, 0, bArr.length);
                parcelObtain.setDataPosition(0);
                zzdh zzdhVarCreateFromParcel = zzdh.CREATOR.createFromParcel(parcelObtain);
                parcelObtain.recycle();
                arrayList.add(zzdhVarCreateFromParcel);
            }
        }
        Location location = (Location) intent.getParcelableExtra("com.google.android.location.intent.extra.triggering_location");
        if (arrayList == null && intExtra == -1) {
            return null;
        }
        return new GeofencingEvent(intExtra, intExtra2, arrayList, location);
    }

    public int getErrorCode() {
        return this.zza;
    }

    @Geofence.GeofenceTransition
    public int getGeofenceTransition() {
        return this.zzb;
    }

    @l1b
    public List<Geofence> getTriggeringGeofences() {
        return this.zzc;
    }

    @l1b
    public Location getTriggeringLocation() {
        return this.zzd;
    }

    public boolean hasError() {
        return this.zza != -1;
    }
}
