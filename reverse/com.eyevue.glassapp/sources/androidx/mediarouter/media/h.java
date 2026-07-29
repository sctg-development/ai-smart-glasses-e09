package androidx.mediarouter.media;

import android.content.IntentFilter;
import android.media.MediaRoute2Info;
import android.media.RouteDiscoveryPreference;
import android.net.Uri;
import android.os.Bundle;
import androidx.mediarouter.media.h;
import defpackage.d7a;
import defpackage.k6a;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nrf;
import defpackage.r0a;
import defpackage.smd;
import defpackage.st3;
import defpackage.tt3;
import defpackage.u7a;
import defpackage.v7a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes3.dex */
@smd(api = 30)
@nrf({"NewApi"})
public class h {
    public static final String a = "android.media.route.feature.EMPTY";
    public static final String b = "android.media.route.feature.REMOTE_GROUP_PLAYBACK";
    public static final String c = "androidx.mediarouter.media.KEY_EXTRAS";
    public static final String d = "androidx.mediarouter.media.KEY_CONTROL_FILTERS";
    public static final String e = "androidx.mediarouter.media.KEY_DEVICE_TYPE";
    public static final String f = "androidx.mediarouter.media.KEY_PLAYBACK_TYPE";
    public static final String g = "androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID";
    public static final String h = "androidx.mediarouter.media.KEY_MESSENGER";
    public static final String i = "androidx.mediarouter.media.KEY_SESSION_NAME";
    public static final String j = "androidx.mediarouter.media.KEY_GROUP_ROUTE";

    private h() {
    }

    @kya
    public static List<String> b(@l1b List<MediaRoute2Info> list) {
        return list == null ? new ArrayList() : (List) list.stream().filter(new k6a()).map(new Function() { // from class: g8a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((MediaRoute2Info) obj).getId();
            }
        }).collect(Collectors.toList());
    }

    public static String c(String str) {
        str.hashCode();
        switch (str) {
            case "android.media.route.feature.REMOTE_PLAYBACK":
                return r0a.c;
            case "android.media.route.feature.LIVE_AUDIO":
                return r0a.a;
            case "android.media.route.feature.LIVE_VIDEO":
                return r0a.b;
            default:
                return str;
        }
    }

    @kya
    public static List<IntentFilter> d(@l1b Collection<String> collection) {
        return collection == null ? new ArrayList() : (List) collection.stream().distinct().map(new Function() { // from class: f8a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return h.lambda$toControlFilters$0((String) obj);
            }
        }).collect(Collectors.toList());
    }

    @kya
    public static RouteDiscoveryPreference e(@l1b d7a d7aVar) {
        if (d7aVar == null || !d7aVar.isValid()) {
            tt3.a();
            return st3.a(new ArrayList(), false).build();
        }
        return st3.a((List) d7aVar.getSelector().getControlCategories().stream().map(new Function() { // from class: h8a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return h.g((String) obj);
            }
        }).collect(Collectors.toList()), d7aVar.isActiveScan()).build();
    }

    public static Collection<String> f(List<IntentFilter> list) {
        HashSet hashSet = new HashSet();
        for (IntentFilter intentFilter : list) {
            int iCountCategories = intentFilter.countCategories();
            for (int i2 = 0; i2 < iCountCategories; i2++) {
                hashSet.add(g(intentFilter.getCategory(i2)));
            }
        }
        return hashSet;
    }

    public static String g(String str) {
        str.hashCode();
        switch (str) {
            case "android.media.intent.category.REMOTE_PLAYBACK":
                return "android.media.route.feature.REMOTE_PLAYBACK";
            case "android.media.intent.category.LIVE_AUDIO":
                return "android.media.route.feature.LIVE_AUDIO";
            case "android.media.intent.category.LIVE_VIDEO":
                return "android.media.route.feature.LIVE_VIDEO";
            default:
                return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IntentFilter lambda$toControlFilters$0(String str) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addCategory(c(str));
        return intentFilter;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x006e  */
    /* JADX WARN: Code duplicated, block: B:17:0x00b7  */
    @l1b
    public static MediaRoute2Info toFwkMediaRoute2Info(@l1b c cVar) {
        if (cVar == null) {
            return null;
        }
        v7a.a();
        MediaRoute2Info.Builder iconUri = u7a.a(cVar.getId(), cVar.getName()).setDescription(cVar.getDescription()).setConnectionState(cVar.getConnectionState()).setVolumeHandling(cVar.getVolumeHandling()).setVolume(cVar.getVolume()).setVolumeMax(cVar.getVolumeMax()).addFeatures(f(cVar.getControlFilters())).setIconUri(cVar.getIconUri());
        int deviceType = cVar.getDeviceType();
        if (deviceType != 1) {
            if (deviceType == 2) {
            }
            if (!cVar.getGroupMemberIds().isEmpty()) {
                iconUri.addFeature(b);
            }
            Bundle bundle = new Bundle();
            bundle.putBundle(c, cVar.getExtras());
            bundle.putParcelableArrayList(d, new ArrayList<>(cVar.getControlFilters()));
            bundle.putInt(e, cVar.getDeviceType());
            bundle.putInt(f, cVar.getPlaybackType());
            bundle.putString(g, cVar.getId());
            iconUri.setExtras(bundle);
            if (cVar.getControlFilters().isEmpty()) {
                iconUri.addFeature(a);
            }
            return iconUri.build();
        }
        iconUri.addFeature("android.media.route.feature.REMOTE_VIDEO_PLAYBACK");
        iconUri.addFeature("android.media.route.feature.REMOTE_AUDIO_PLAYBACK");
        if (!cVar.getGroupMemberIds().isEmpty()) {
            iconUri.addFeature(b);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBundle(c, cVar.getExtras());
        bundle2.putParcelableArrayList(d, new ArrayList<>(cVar.getControlFilters()));
        bundle2.putInt(e, cVar.getDeviceType());
        bundle2.putInt(f, cVar.getPlaybackType());
        bundle2.putString(g, cVar.getId());
        iconUri.setExtras(bundle2);
        if (cVar.getControlFilters().isEmpty()) {
            iconUri.addFeature(a);
        }
        return iconUri.build();
    }

    @l1b
    public static c toMediaRouteDescriptor(@l1b MediaRoute2Info mediaRoute2Info) {
        if (mediaRoute2Info == null) {
            return null;
        }
        c.a canDisconnect = new c.a(mediaRoute2Info.getId(), mediaRoute2Info.getName().toString()).setConnectionState(mediaRoute2Info.getConnectionState()).setVolumeHandling(mediaRoute2Info.getVolumeHandling()).setVolumeMax(mediaRoute2Info.getVolumeMax()).setVolume(mediaRoute2Info.getVolume()).setExtras(mediaRoute2Info.getExtras()).setEnabled(true).setCanDisconnect(false);
        CharSequence description = mediaRoute2Info.getDescription();
        if (description != null) {
            canDisconnect.setDescription(description.toString());
        }
        Uri iconUri = mediaRoute2Info.getIconUri();
        if (iconUri != null) {
            canDisconnect.setIconUri(iconUri);
        }
        Bundle extras = mediaRoute2Info.getExtras();
        if (extras == null || !extras.containsKey(c) || !extras.containsKey(e) || !extras.containsKey(d)) {
            return null;
        }
        canDisconnect.setExtras(extras.getBundle(c));
        canDisconnect.setDeviceType(extras.getInt(e, 0));
        canDisconnect.setPlaybackType(extras.getInt(f, 1));
        ArrayList parcelableArrayList = extras.getParcelableArrayList(d);
        if (parcelableArrayList != null) {
            canDisconnect.addControlFilters(parcelableArrayList);
        }
        return canDisconnect.build();
    }
}
