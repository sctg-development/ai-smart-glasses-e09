package com.draggable.library.extension.entities;

import com.draggable.library.core.DraggableParamsInfo;
import defpackage.dza;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.t08;
import defpackage.wja;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class DraggableImageInfo implements Serializable {

    @dza
    private DraggableParamsInfo draggableInfo;
    private final boolean imageCanDown;
    private final long imageSize;

    @dza
    private String originImg;

    @dza
    private String thumbnailImg;

    public DraggableImageInfo() {
        this(null, null, null, 0L, false, 31, null);
    }

    @dza
    public static /* synthetic */ DraggableImageInfo copy$default(DraggableImageInfo draggableImageInfo, String str, String str2, DraggableParamsInfo draggableParamsInfo, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = draggableImageInfo.originImg;
        }
        if ((i & 2) != 0) {
            str2 = draggableImageInfo.thumbnailImg;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            draggableParamsInfo = draggableImageInfo.draggableInfo;
        }
        DraggableParamsInfo draggableParamsInfo2 = draggableParamsInfo;
        if ((i & 8) != 0) {
            j = draggableImageInfo.imageSize;
        }
        long j2 = j;
        if ((i & 16) != 0) {
            z = draggableImageInfo.imageCanDown;
        }
        return draggableImageInfo.copy(str, str3, draggableParamsInfo2, j2, z);
    }

    public final void adjustImageUrl() {
        if (this.originImg.length() <= 0 || this.thumbnailImg.length() <= 0) {
            if (this.originImg.length() != 0 || this.thumbnailImg.length() <= 0) {
                this.thumbnailImg = this.originImg;
            } else {
                this.originImg = this.thumbnailImg;
            }
        }
    }

    @dza
    public final String component1() {
        return this.originImg;
    }

    @dza
    public final String component2() {
        return this.thumbnailImg;
    }

    @dza
    public final DraggableParamsInfo component3() {
        return this.draggableInfo;
    }

    public final long component4() {
        return this.imageSize;
    }

    public final boolean component5() {
        return this.imageCanDown;
    }

    @dza
    public final DraggableImageInfo copy(@dza String str, @dza String str2, @dza DraggableParamsInfo draggableParamsInfo, long j, boolean z) {
        t08.checkParameterIsNotNull(str, "originImg");
        t08.checkParameterIsNotNull(str2, "thumbnailImg");
        t08.checkParameterIsNotNull(draggableParamsInfo, "draggableInfo");
        return new DraggableImageInfo(str, str2, draggableParamsInfo, j, z);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DraggableImageInfo)) {
            return false;
        }
        DraggableImageInfo draggableImageInfo = (DraggableImageInfo) obj;
        return t08.areEqual(this.originImg, draggableImageInfo.originImg) && t08.areEqual(this.thumbnailImg, draggableImageInfo.thumbnailImg) && t08.areEqual(this.draggableInfo, draggableImageInfo.draggableInfo) && this.imageSize == draggableImageInfo.imageSize && this.imageCanDown == draggableImageInfo.imageCanDown;
    }

    @dza
    public final DraggableParamsInfo getDraggableInfo() {
        return this.draggableInfo;
    }

    public final boolean getImageCanDown() {
        return this.imageCanDown;
    }

    public final long getImageSize() {
        return this.imageSize;
    }

    @dza
    public final String getOriginImg() {
        return this.originImg;
    }

    @dza
    public final String getThumbnailImg() {
        return this.thumbnailImg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        String str = this.originImg;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.thumbnailImg;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        DraggableParamsInfo draggableParamsInfo = this.draggableInfo;
        int iHashCode3 = (iHashCode2 + (draggableParamsInfo != null ? draggableParamsInfo.hashCode() : 0)) * 31;
        long j = this.imageSize;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        boolean z = this.imageCanDown;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return i + r1;
    }

    public final void setDraggableInfo(@dza DraggableParamsInfo draggableParamsInfo) {
        t08.checkParameterIsNotNull(draggableParamsInfo, "<set-?>");
        this.draggableInfo = draggableParamsInfo;
    }

    public final void setOriginImg(@dza String str) {
        t08.checkParameterIsNotNull(str, "<set-?>");
        this.originImg = str;
    }

    public final void setThumbnailImg(@dza String str) {
        t08.checkParameterIsNotNull(str, "<set-?>");
        this.thumbnailImg = str;
    }

    @dza
    public String toString() {
        return "DraggableImageInfo(originImg=" + this.originImg + ", thumbnailImg=" + this.thumbnailImg + ", draggableInfo=" + this.draggableInfo + ", imageSize=" + this.imageSize + ", imageCanDown=" + this.imageCanDown + wja.d;
    }

    public DraggableImageInfo(@dza String str, @dza String str2, @dza DraggableParamsInfo draggableParamsInfo, long j, boolean z) {
        t08.checkParameterIsNotNull(str, "originImg");
        t08.checkParameterIsNotNull(str2, "thumbnailImg");
        t08.checkParameterIsNotNull(draggableParamsInfo, "draggableInfo");
        this.originImg = str;
        this.thumbnailImg = str2;
        this.draggableInfo = draggableParamsInfo;
        this.imageSize = j;
        this.imageCanDown = z;
    }

    public /* synthetic */ DraggableImageInfo(String str, String str2, DraggableParamsInfo draggableParamsInfo, long j, boolean z, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) == 0 ? str2 : "", (i & 4) != 0 ? new DraggableParamsInfo(0, 0, 0, 0, 0.0f, 31, null) : draggableParamsInfo, (i & 8) != 0 ? 0L : j, (i & 16) != 0 ? true : z);
    }
}
