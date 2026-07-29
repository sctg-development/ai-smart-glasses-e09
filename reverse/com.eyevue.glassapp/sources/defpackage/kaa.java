package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes5.dex */
public class kaa implements jb4 {
    public final TreeMap<fb4, usb> a = new TreeMap<>();
    public final Map<Integer, Set<fb4>> b = new HashMap();

    private void saveOverlay(int i, wqa wqaVar) {
        usb usbVar = this.a.get(wqaVar.getKey());
        if (usbVar != null) {
            this.b.get(Integer.valueOf(usbVar.getLargestBatchId())).remove(wqaVar.getKey());
        }
        this.a.put(wqaVar.getKey(), usb.create(i, wqaVar));
        if (this.b.get(Integer.valueOf(i)) == null) {
            this.b.put(Integer.valueOf(i), new HashSet());
        }
        this.b.get(Integer.valueOf(i)).add(wqaVar.getKey());
    }

    @Override // defpackage.jb4
    @l1b
    public usb getOverlay(fb4 fb4Var) {
        return this.a.get(fb4Var);
    }

    @Override // defpackage.jb4
    public Map<fb4, usb> getOverlays(SortedSet<fb4> sortedSet) {
        HashMap map = new HashMap();
        for (fb4 fb4Var : sortedSet) {
            usb usbVar = this.a.get(fb4Var);
            if (usbVar != null) {
                map.put(fb4Var, usbVar);
            }
        }
        return map;
    }

    @Override // defpackage.jb4
    public void removeOverlaysForBatchId(int i) {
        if (this.b.containsKey(Integer.valueOf(i))) {
            Set<fb4> set = this.b.get(Integer.valueOf(i));
            this.b.remove(Integer.valueOf(i));
            Iterator<fb4> it = set.iterator();
            while (it.hasNext()) {
                this.a.remove(it.next());
            }
        }
    }

    @Override // defpackage.jb4
    public void saveOverlays(int i, Map<fb4, wqa> map) {
        for (Map.Entry<fb4, wqa> entry : map.entrySet()) {
            saveOverlay(i, (wqa) dqc.checkNotNull(entry.getValue(), "null value for key: %s", entry.getKey()));
        }
    }

    @Override // defpackage.jb4
    public Map<fb4, usb> getOverlays(iod iodVar, int i) {
        HashMap map = new HashMap();
        int length = iodVar.length() + 1;
        for (usb usbVar : this.a.tailMap(fb4.fromPath(iodVar.append(""))).values()) {
            fb4 key = usbVar.getKey();
            if (!iodVar.isPrefixOf(key.getPath())) {
                break;
            }
            if (key.getPath().length() == length && usbVar.getLargestBatchId() > i) {
                map.put(usbVar.getKey(), usbVar);
            }
        }
        return map;
    }

    @Override // defpackage.jb4
    public Map<fb4, usb> getOverlays(String str, int i, int i2) {
        TreeMap treeMap = new TreeMap();
        for (usb usbVar : this.a.values()) {
            if (usbVar.getKey().getCollectionGroup().equals(str) && usbVar.getLargestBatchId() > i) {
                Map map = (Map) treeMap.get(Integer.valueOf(usbVar.getLargestBatchId()));
                if (map == null) {
                    map = new HashMap();
                    treeMap.put(Integer.valueOf(usbVar.getLargestBatchId()), map);
                }
                map.put(usbVar.getKey(), usbVar);
            }
        }
        HashMap map2 = new HashMap();
        Iterator it = treeMap.values().iterator();
        while (it.hasNext()) {
            map2.putAll((Map) it.next());
            if (map2.size() >= i2) {
                break;
            }
        }
        return map2;
    }
}
