package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@p9f({"SMAP\nProcessDataManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProcessDataManager.kt\ncom/google/firebase/sessions/ProcessDataManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1611#2,9:124\n1863#2:133\n1864#2:135\n1620#2:136\n1734#2,3:137\n1#3:134\n1#3:140\n*S KotlinDebug\n*F\n+ 1 ProcessDataManager.kt\ncom/google/firebase/sessions/ProcessDataManagerImpl\n*L\n78#1:124,9\n78#1:133\n78#1:135\n78#1:136\n83#1:137,3\n78#1:134\n*E\n"})
@p3f
public final class zuc implements vuc {

    @dza
    public final Context a;

    @dza
    public final kk8 b;
    public final int c;

    @dza
    public final kk8 d;

    @dza
    public final kk8 e;
    public boolean f;

    @ip7
    public zuc(@dza Context context, @dza final q9h q9hVar) {
        t08.checkNotNullParameter(context, "appContext");
        t08.checkNotNullParameter(q9hVar, "uuidGenerator");
        this.a = context;
        this.b = mm8.lazy(new dm6() { // from class: wuc
            @Override // defpackage.dm6
            public final Object invoke() {
                return zuc.myProcessName_delegate$lambda$0(this.a);
            }
        });
        this.c = Process.myPid();
        this.d = mm8.lazy(new dm6() { // from class: xuc
            @Override // defpackage.dm6
            public final Object invoke() {
                return zuc.myUuid_delegate$lambda$1(q9hVar);
            }
        });
        this.e = mm8.lazy(new dm6() { // from class: yuc
            @Override // defpackage.dm6
            public final Object invoke() {
                return zuc.myProcessDetails_delegate$lambda$2(this.a);
            }
        });
    }

    private final List<bvc> getAppProcessDetails() {
        return dvc.a.getAppProcessDetails(this.a);
    }

    private final bvc getMyProcessDetails() {
        return (bvc) this.e.getValue();
    }

    private final boolean isProcessStale(bvc bvcVar, uuc uucVar) {
        if (t08.areEqual(getMyProcessName(), bvcVar.getProcessName())) {
            if (bvcVar.getPid() != uucVar.getPid() || !t08.areEqual(getMyUuid(), uucVar.getUuid())) {
                return true;
            }
        } else if (bvcVar.getPid() != uucVar.getPid()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final bvc myProcessDetails_delegate$lambda$2(zuc zucVar) {
        return dvc.a.getMyProcessDetails(zucVar.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String myProcessName_delegate$lambda$0(zuc zucVar) {
        return zucVar.getMyProcessDetails().getProcessName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String myUuid_delegate$lambda$1(q9h q9hVar) {
        String string = q9hVar.next().toString();
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // defpackage.vuc
    @dza
    public Map<String, uuc> generateProcessDataMap() {
        return vuc.a.generateProcessDataMap(this);
    }

    @Override // defpackage.vuc
    public int getMyPid() {
        return this.c;
    }

    @Override // defpackage.vuc
    @dza
    public String getMyProcessName() {
        return (String) this.b.getValue();
    }

    @Override // defpackage.vuc
    @dza
    public String getMyUuid() {
        return (String) this.d.getValue();
    }

    @Override // defpackage.vuc
    public boolean isColdStart(@dza Map<String, uuc> map) {
        t08.checkNotNullParameter(map, "processDataMap");
        if (this.f) {
            return false;
        }
        List<bvc> appProcessDetails = getAppProcessDetails();
        ArrayList<zvb> arrayList = new ArrayList();
        for (bvc bvcVar : appProcessDetails) {
            uuc uucVar = map.get(bvcVar.getProcessName());
            zvb zvbVar = uucVar != null ? new zvb(bvcVar, uucVar) : null;
            if (zvbVar != null) {
                arrayList.add(zvbVar);
            }
        }
        if (!arrayList.isEmpty()) {
            for (zvb zvbVar2 : arrayList) {
                if (!isProcessStale((bvc) zvbVar2.component1(), (uuc) zvbVar2.component2())) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // defpackage.vuc
    public boolean isMyProcessStale(@dza Map<String, uuc> map) {
        t08.checkNotNullParameter(map, "processDataMap");
        uuc uucVar = map.get(getMyProcessName());
        return (uucVar != null && uucVar.getPid() == getMyPid() && t08.areEqual(uucVar.getUuid(), getMyUuid())) ? false : true;
    }

    @Override // defpackage.vuc
    public void onSessionGenerated() {
        this.f = true;
    }

    @Override // defpackage.vuc
    @dza
    public Map<String, uuc> updateProcessDataMap(@k1b Map<String, uuc> map) {
        Map mutableMap;
        if (map != null && (mutableMap = pg9.toMutableMap(map)) != null) {
            mutableMap.put(getMyProcessName(), new uuc(Process.myPid(), getMyUuid()));
            Map<String, uuc> map2 = pg9.toMap(mutableMap);
            if (map2 != null) {
                return map2;
            }
        }
        return og9.mapOf(rtg.to(getMyProcessName(), new uuc(Process.myPid(), getMyUuid())));
    }
}
