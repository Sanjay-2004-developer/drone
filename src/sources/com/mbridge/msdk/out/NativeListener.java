package com.mbridge.msdk.out;

import java.util.List;

/* loaded from: classes3.dex */
public class NativeListener {

    public interface FilpListener {
        void filpEvent(int i2);
    }

    public interface NativeAdListener {
        void onAdClick(Campaign campaign);

        void onAdFramesLoaded(List<Frame> list);

        void onAdLoadError(String str);

        void onAdLoaded(List<Campaign> list, int i2);

        void onLoggingImpression(int i2);
    }

    public interface NativeTrackingListener extends BaseTrackingListener {
        void onDismissLoading(Campaign campaign);

        void onDownloadFinish(Campaign campaign);

        void onDownloadProgress(int i2);

        void onDownloadStart(Campaign campaign);

        boolean onInterceptDefaultLoadingDialog();

        void onShowLoading(Campaign campaign);
    }

    public interface TrackingExListener extends NativeTrackingListener {
        void onLeaveApp();
    }

    public static class Template {
        private int adNum;

        /* renamed from: id */
        private int f22144id;

        public Template(int i2, int i3) {
            this.f22144id = i2;
            this.adNum = i3;
        }

        public int getId() {
            return this.f22144id;
        }

        public void setId(int i2) {
            this.f22144id = i2;
        }

        public int getAdNum() {
            return this.adNum;
        }

        public void setAdNum(int i2) {
            this.adNum = i2;
        }
    }
}
