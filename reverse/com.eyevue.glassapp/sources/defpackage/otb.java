package defpackage;

import com.eyevue.common.bean.FileListParser;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface otb {

    public interface a extends kr0<b> {
        void requestData();
    }

    public interface b extends us0 {
        void onDataFail(String msg);

        void onDataSuccess(String fileName);
    }

    public interface c extends kr0<d> {
        void requestData(String fileName);
    }

    public interface d extends us0 {
        void onDeleteFail(String msg);

        void onDeleteSuccess(String fileName);
    }

    public interface e extends kr0<f> {
        void requestData();
    }

    public interface f extends us0 {
        void onGetDataFail(String msg);

        void onGetDataSuccess(List<FileListParser.FileItem> fileItems);
    }

    public interface g extends kr0<h> {
        void requestData();
    }

    public interface h extends us0 {
        void onTimeFail(String msg);

        void onTimeSuccess(String fileName);
    }

    public interface i extends kr0<j> {
        void requestData();
    }

    public interface j extends us0 {
        void onLiveFail(String msg);

        void onLiveSuccess();
    }
}
