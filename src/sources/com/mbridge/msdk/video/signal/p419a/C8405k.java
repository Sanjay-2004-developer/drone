package com.mbridge.msdk.video.signal.p419a;

import com.mbridge.msdk.video.module.MBridgeContainerView;

/* compiled from: JSContainerModule.java */
/* renamed from: com.mbridge.msdk.video.signal.a.k */
/* loaded from: classes4.dex */
public final class C8405k extends C8398d {

    /* renamed from: a */
    private MBridgeContainerView f24011a;

    public C8405k(MBridgeContainerView mBridgeContainerView) {
        this.f24011a = mBridgeContainerView;
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8398d, com.mbridge.msdk.video.signal.InterfaceC8503e
    public final boolean showAlertWebView() {
        super.showAlertWebView();
        MBridgeContainerView mBridgeContainerView = this.f24011a;
        if (mBridgeContainerView != null) {
            return mBridgeContainerView.showAlertWebView();
        }
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8398d, com.mbridge.msdk.video.signal.InterfaceC8503e
    public final void showVideoClickView(int i2) {
        super.showVideoClickView(i2);
        MBridgeContainerView mBridgeContainerView = this.f24011a;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.showVideoClickView(i2);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8398d, com.mbridge.msdk.video.signal.InterfaceC8503e
    public final void showEndcard(int i2) {
        super.showEndcard(i2);
        try {
            MBridgeContainerView mBridgeContainerView = this.f24011a;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.showEndcard(i2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8398d, com.mbridge.msdk.video.signal.InterfaceC8503e
    public final void showVideoEndCover() {
        super.showVideoEndCover();
        try {
            MBridgeContainerView mBridgeContainerView = this.f24011a;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.showVideoEndCover();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8398d, com.mbridge.msdk.video.signal.InterfaceC8507g
    public final void toggleCloseBtn(int i2) {
        super.toggleCloseBtn(i2);
        try {
            MBridgeContainerView mBridgeContainerView = this.f24011a;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.toggleCloseBtn(i2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8398d, com.mbridge.msdk.video.signal.InterfaceC8503e
    public final boolean endCardShowing() {
        try {
            MBridgeContainerView mBridgeContainerView = this.f24011a;
            if (mBridgeContainerView != null) {
                return mBridgeContainerView.endCardShowing();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return super.endCardShowing();
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8398d, com.mbridge.msdk.video.signal.InterfaceC8503e
    public final boolean miniCardShowing() {
        try {
            MBridgeContainerView mBridgeContainerView = this.f24011a;
            if (mBridgeContainerView != null) {
                return mBridgeContainerView.miniCardShowing();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return super.miniCardShowing();
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8398d, com.mbridge.msdk.video.signal.InterfaceC8503e
    public final void readyStatus(int i2) {
        try {
            MBridgeContainerView mBridgeContainerView = this.f24011a;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.readyStatus(i2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.readyStatus(i2);
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8398d, com.mbridge.msdk.video.signal.InterfaceC8503e
    public final void showMiniCard(int i2, int i3, int i4, int i5, int i6) {
        super.showMiniCard(i2, i3, i4, i5, i6);
        try {
            MBridgeContainerView mBridgeContainerView = this.f24011a;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.showMiniCard(i2, i3, i4, i5, i6);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8398d, com.mbridge.msdk.video.signal.InterfaceC8503e
    public final void resizeMiniCard(int i2, int i3, int i4) {
        super.resizeMiniCard(i2, i3, i4);
        try {
            MBridgeContainerView mBridgeContainerView = this.f24011a;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.resizeMiniCard(i2, i3, i4);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8398d, com.mbridge.msdk.video.signal.InterfaceC8503e
    public final void configurationChanged(int i2, int i3, int i4) {
        super.configurationChanged(i2, i3, i4);
        try {
            MBridgeContainerView mBridgeContainerView = this.f24011a;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.configurationChanged(i2, i3, i4);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8398d, com.mbridge.msdk.video.signal.InterfaceC8503e
    public final void hideAlertWebview() {
        super.hideAlertWebview();
        MBridgeContainerView mBridgeContainerView = this.f24011a;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.hideAlertWebview();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8398d, com.mbridge.msdk.video.signal.InterfaceC8503e
    public final void ivRewardAdsWithoutVideo(String str) {
        super.ivRewardAdsWithoutVideo(str);
        MBridgeContainerView mBridgeContainerView = this.f24011a;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.ivRewardAdsWithoutVideo(str);
        }
    }
}
