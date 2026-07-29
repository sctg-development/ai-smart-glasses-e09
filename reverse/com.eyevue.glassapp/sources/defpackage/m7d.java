package defpackage;

import androidx.lifecycle.q;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@ge3
public interface m7d {
    @h7d(observedEntities = {rxh.class})
    @kya
    List<rxh.c> getWorkInfoPojos(@kya erf query);

    @h7d(observedEntities = {rxh.class})
    @kya
    q<List<rxh.c>> getWorkInfoPojosLiveData(@kya erf query);
}
