package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@p9f({"SMAP\nCrashlyticsRemoteConfigListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CrashlyticsRemoteConfigListener.kt\ncom/google/firebase/crashlytics/internal/CrashlyticsRemoteConfigListener\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,40:1\n1557#2:41\n1628#2,3:42\n*S KotlinDebug\n*F\n+ 1 CrashlyticsRemoteConfigListener.kt\ncom/google/firebase/crashlytics/internal/CrashlyticsRemoteConfigListener\n*L\n27#1:41\n27#1:42,3\n*E\n"})
public final class s33 implements isd {

    @dza
    public final p7h a;

    public s33(@dza p7h p7hVar) {
        t08.checkNotNullParameter(p7hVar, "userMetadata");
        this.a = p7hVar;
    }

    @Override // defpackage.isd
    public void onRolloutsStateChanged(@dza hsd hsdVar) {
        t08.checkNotNullParameter(hsdVar, gsd.c);
        p7h p7hVar = this.a;
        Set<esd> rolloutAssignments = hsdVar.getRolloutAssignments();
        t08.checkNotNullExpressionValue(rolloutAssignments, "getRolloutAssignments(...)");
        Set<esd> set = rolloutAssignments;
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(set, 10));
        for (esd esdVar : set) {
            arrayList.add(fsd.create(esdVar.getRolloutId(), esdVar.getParameterKey(), esdVar.getParameterValue(), esdVar.getVariantId(), esdVar.getTemplateVersion()));
        }
        p7hVar.updateRolloutsState(arrayList);
        w59.getLogger().d("Updated Crashlytics Rollout State");
    }
}
