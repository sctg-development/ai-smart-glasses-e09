package defpackage;

import com.blankj.utilcode.util.f;
import com.eyevue.common.bean.FileListParser;
import com.eyevue.common.bean.PhotoApBean;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes4.dex */
public class f24 implements otb.e {
    public static final String c = "DevicePhotoListPresenter";
    public final otb.f a;
    public final e24 b = new e24();

    public class a implements esh {
        public a() {
        }

        @Override // defpackage.esh
        public void addNetDisposable(p84 disposable) {
            if (f24.this.a != null) {
                f24.this.a.addNetDisposable(disposable);
            }
        }

        @Override // defpackage.esh
        public void onLoadError(String var2) {
            if (f24.this.a != null) {
                f24.this.a.onGetDataFail("");
            }
            f.e(f24.c, "getDevicePhotoList onLoadError: " + var2);
        }

        @Override // defpackage.esh
        public void onLoadSuccess(String result) {
            List<FileListParser.FileItem> arrayList = new ArrayList<>();
            if (iv6.r) {
                Iterator<PhotoApBean.InfoDTO> it = ((PhotoApBean) f07.fromJson(result, PhotoApBean.class)).getInfo().iterator();
                while (it.hasNext()) {
                    for (PhotoApBean.InfoDTO.FilesDTO filesDTO : it.next().getFiles()) {
                        arrayList.add(new FileListParser.FileItem(filesDTO.getName(), filesDTO.getName(), filesDTO.getSize().intValue(), Long.parseLong(filesDTO.getCreatetimestr()), f24.extractNumberFromPath(filesDTO.getName())));
                    }
                }
                f.e(f24.c, "ap数据::::" + f07.toJson(arrayList));
            } else {
                try {
                    arrayList = FileListParser.parseXml(result);
                } catch (IOException | XmlPullParserException e) {
                    e.printStackTrace();
                }
            }
            if (f24.this.a != null) {
                if (arrayList == null || arrayList.isEmpty()) {
                    f24.this.a.onGetDataFail("");
                } else {
                    f24.this.a.onGetDataSuccess(arrayList);
                }
            }
        }
    }

    public f24(otb.f devicePhotoListView) {
        this.a = devicePhotoListView;
    }

    public static String extractNumberFromPath(String fullPath) {
        if (fullPath == null || fullPath.isEmpty()) {
            return "";
        }
        int iLastIndexOf = fullPath.lastIndexOf(rc4.b);
        if (iLastIndexOf != -1) {
            fullPath = fullPath.substring(iLastIndexOf + 1);
        }
        int iLastIndexOf2 = fullPath.lastIndexOf(".");
        return iLastIndexOf2 == -1 ? fullPath : fullPath.substring(0, iLastIndexOf2);
    }

    private void loadData() {
        this.b.getDevicePhotoList(new a());
    }

    @Override // otb.e
    public void requestData() {
        loadData();
    }
}
