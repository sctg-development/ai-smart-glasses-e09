package org.apache.commons.compress.harmony.unpack200;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.function.Function;
import org.apache.commons.compress.harmony.unpack200.SegmentConstantPoolArrayCache;

/* JADX INFO: loaded from: classes7.dex */
public class SegmentConstantPoolArrayCache {
    protected IdentityHashMap<String[], CachedArray> knownArrays = new IdentityHashMap<>(1000);
    protected String[] lastArray;
    protected List<Integer> lastIndexes;
    protected String lastKey;

    public class CachedArray {
        int lastKnownSize;
        String[] primaryArray;
        HashMap<String, List<Integer>> primaryTable;

        public CachedArray(String[] strArr) {
            this.primaryArray = strArr;
            this.lastKnownSize = strArr.length;
            this.primaryTable = new HashMap<>(this.lastKnownSize);
            cacheIndexes();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ List lambda$cacheIndexes$0(String str) {
            return new ArrayList();
        }

        public void cacheIndexes() {
            int i = 0;
            while (true) {
                String[] strArr = this.primaryArray;
                if (i >= strArr.length) {
                    return;
                }
                String str = strArr[i];
                this.primaryTable.computeIfAbsent(str, new Function() { // from class: wbe
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return SegmentConstantPoolArrayCache.CachedArray.lambda$cacheIndexes$0((String) obj);
                    }
                });
                this.primaryTable.get(str).add(Integer.valueOf(i));
                i++;
            }
        }

        public List<Integer> indexesForKey(String str) {
            List<Integer> list = this.primaryTable.get(str);
            return list != null ? list : Collections.emptyList();
        }

        public int lastKnownSize() {
            return this.lastKnownSize;
        }
    }

    public boolean arrayIsCached(String[] strArr) {
        CachedArray cachedArray = this.knownArrays.get(strArr);
        return cachedArray != null && cachedArray.lastKnownSize() == strArr.length;
    }

    public void cacheArray(String[] strArr) {
        if (arrayIsCached(strArr)) {
            throw new IllegalArgumentException("Trying to cache an array that already exists");
        }
        this.knownArrays.put(strArr, new CachedArray(strArr));
        this.lastArray = null;
    }

    public List<Integer> indexesForArrayKey(String[] strArr, String str) {
        if (!arrayIsCached(strArr)) {
            cacheArray(strArr);
        }
        if (this.lastArray == strArr && this.lastKey == str) {
            return this.lastIndexes;
        }
        this.lastArray = strArr;
        this.lastKey = str;
        List<Integer> listIndexesForKey = this.knownArrays.get(strArr).indexesForKey(str);
        this.lastIndexes = listIndexesForKey;
        return listIndexesForKey;
    }
}
