package com.mbridge.msdk.click;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.scheme.applet.AppletSchemeCallBack;
import com.mbridge.msdk.scheme.applet.AppletsModel;

/* compiled from: DefaultAppletSchemeCallBack.java */
/* loaded from: classes3.dex */
public final class f extends AppletSchemeCallBack {

    /* renamed from: a, reason: collision with root package name */
    private final NativeListener.NativeTrackingListener f12461a;

    /* renamed from: b, reason: collision with root package name */
    private final CampaignEx f12462b;

    /* renamed from: c, reason: collision with root package name */
    private final AppletsModel f12463c;

    /* renamed from: d, reason: collision with root package name */
    private final a f12464d;

    @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
    protected final void onRequestStart() {
    }

    public f(NativeListener.NativeTrackingListener nativeTrackingListener, CampaignEx campaignEx, AppletsModel appletsModel, a aVar) {
        this.f12461a = nativeTrackingListener;
        this.f12462b = campaignEx;
        this.f12463c = appletsModel;
        this.f12464d = aVar;
    }

    @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
    protected final void onRequestSuccess(String str) {
        CampaignEx campaignEx = this.f12462b;
        if (campaignEx == null || this.f12463c == null) {
            return;
        }
        try {
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f12461a;
            if (nativeTrackingListener != null) {
                try {
                    nativeTrackingListener.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        aa.d("DefaultAppletSchemeCallBack", e2.getMessage());
                    }
                }
            }
            this.f12463c.setUserClick(false);
            this.f12463c.setRequestingFinish();
            this.f12462b.setDeepLinkUrl(str);
            a aVar = this.f12464d;
            if (aVar != null) {
                try {
                    aVar.a(this.f12462b);
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        aa.d("DefaultAppletSchemeCallBack", e3.getMessage());
                    }
                }
            }
        } catch (Exception e4) {
            if (MBridgeConstans.DEBUG) {
                aa.d("DefaultAppletSchemeCallBack", e4.getMessage());
            }
        }
    }

    @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
    protected final void onRequestFailed(int i2, String str, String str2) {
        CampaignEx campaignEx = this.f12462b;
        if (campaignEx == null || this.f12463c == null) {
            return;
        }
        try {
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f12461a;
            if (nativeTrackingListener != null) {
                try {
                    nativeTrackingListener.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        aa.d("DefaultAppletSchemeCallBack", e2.getMessage());
                    }
                }
            }
            this.f12463c.setUserClick(false);
            this.f12463c.setRequestingFinish();
            this.f12462b.setClickURL(str2);
            a aVar = this.f12464d;
            if (aVar != null) {
                try {
                    aVar.a(this.f12462b);
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        aa.d("DefaultAppletSchemeCallBack", e3.getMessage());
                    }
                }
            }
        } catch (Exception e4) {
            if (MBridgeConstans.DEBUG) {
                aa.d("DefaultAppletSchemeCallBack", e4.getMessage());
            }
        }
    }
}
