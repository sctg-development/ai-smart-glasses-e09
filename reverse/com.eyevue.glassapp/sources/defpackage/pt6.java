package defpackage;

import android.adservices.topics.EncryptedTopic;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
@nrf({"ClassVerificationFailure"})
public final class pt6 {

    @dza
    public static final pt6 a = new pt6();

    private pt6() {
    }

    @umd.a({@umd(extension = 1000000, version = 4), @umd(extension = 31, version = 9)})
    @dza
    public final et6 convertResponse$ads_adservices_release(@dza GetTopicsResponse getTopicsResponse) {
        t08.checkNotNullParameter(getTopicsResponse, "response");
        ArrayList arrayList = new ArrayList();
        Iterator it = getTopicsResponse.getTopics().iterator();
        while (it.hasNext()) {
            Topic topicA = gt6.a(it.next());
            arrayList.add(new dfg(topicA.getTaxonomyVersion(), topicA.getModelVersion(), topicA.getTopicId()));
        }
        return new et6(arrayList);
    }

    @s55.b
    @umd.a({@umd(extension = 1000000, version = 11), @umd(extension = 31, version = 11)})
    @dza
    public final et6 convertResponseWithEncryptedTopics$ads_adservices_release(@dza GetTopicsResponse getTopicsResponse) {
        t08.checkNotNullParameter(getTopicsResponse, "response");
        ArrayList arrayList = new ArrayList();
        Iterator it = getTopicsResponse.getTopics().iterator();
        while (it.hasNext()) {
            Topic topicA = gt6.a(it.next());
            arrayList.add(new dfg(topicA.getTaxonomyVersion(), topicA.getModelVersion(), topicA.getTopicId()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = getTopicsResponse.getEncryptedTopics().iterator();
        while (it2.hasNext()) {
            EncryptedTopic encryptedTopicA = lt6.a(it2.next());
            byte[] encryptedTopic = encryptedTopicA.getEncryptedTopic();
            t08.checkNotNullExpressionValue(encryptedTopic, "encryptedTopic.encryptedTopic");
            String keyIdentifier = encryptedTopicA.getKeyIdentifier();
            t08.checkNotNullExpressionValue(keyIdentifier, "encryptedTopic.keyIdentifier");
            byte[] encapsulatedKey = encryptedTopicA.getEncapsulatedKey();
            t08.checkNotNullExpressionValue(encapsulatedKey, "encryptedTopic.encapsulatedKey");
            arrayList2.add(new ot4(encryptedTopic, keyIdentifier, encapsulatedKey));
        }
        return new et6(arrayList, arrayList2);
    }
}
