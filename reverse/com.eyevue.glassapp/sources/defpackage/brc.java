package defpackage;

import androidx.lifecycle.q;

/* JADX INFO: loaded from: classes3.dex */
@ge3
public interface brc {
    @e3d("SELECT long_value FROM Preference where `key`=:key")
    @l1b
    Long getLongValue(@kya String key);

    @e3d("SELECT long_value FROM Preference where `key`=:key")
    @kya
    q<Long> getObservableLongValue(@kya String key);

    @wr7(onConflict = 1)
    void insertPreference(@kya arc preference);
}
