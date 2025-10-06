package com.mbridge.msdk.click;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.scheme.applet.AppletSchemeCallBack;
import com.mbridge.msdk.scheme.applet.AppletsModel;

/* compiled from: DefaultAppletSchemeCallBack.java */
/* renamed from: com.mbridge.msdk.click.f */
/* loaded from: classes3.dex */
public final class C7368f extends AppletSchemeCallBack {

    /* renamed from: a */
    private final NativeListener.NativeTrackingListener f19218a;

    /* renamed from: b */
    private final CampaignEx f19219b;

    /* renamed from: c */
    private final AppletsModel f19220c;

    /* renamed from: d */
    private final C7357a f19221d;

    @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
    protected final void onRequestStart() {
    }

    public C7368f(NativeListener.NativeTrackingListener nativeTrackingListener, CampaignEx campaignEx, AppletsModel appletsModel, C7357a c7357a) {
        this.f19218a = nativeTrackingListener;
        this.f19219b = campaignEx;
        this.f19220c = appletsModel;
        this.f19221d = c7357a;
    }

    @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
    protected final void onRequestSuccess(String str) {
        CampaignEx campaignEx = this.f19219b;
        if (campaignEx == null || this.f19220c == null) {
            return;
        }
        try {
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f19218a;
            if (nativeTrackingListener != null) {
                try {
                    nativeTrackingListener.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        C7712aa.m26198d("DefaultAppletSchemeCallBack", e2.getMessage());
                    }
                }
            }
            this.f19220c.setUserClick(false);
            this.f19220c.setRequestingFinish();
            this.f19219b.setDeepLinkUrl(str);
            C7357a c7357a = this.f19221d;
            if (c7357a != null) {
                try {
                    c7357a.m24483a(this.f19219b);
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C7712aa.m26198d("DefaultAppletSchemeCallBack", e3.getMessage());
                    }
                }
            }
        } catch (Exception e4) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26198d("DefaultAppletSchemeCallBack", e4.getMessage());
            }
        }
    }

    @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
    protected final void onRequestFailed(int i2, String str, String str2) {
        CampaignEx campaignEx = this.f19219b;
        if (campaignEx == null || this.f19220c == null) {
            return;
        }
        try {
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f19218a;
            if (nativeTrackingListener != null) {
                try {
                    nativeTrackingListener.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        C7712aa.m26198d("DefaultAppletSchemeCallBack", e2.getMessage());
                    }
                }
            }
            this.f19220c.setUserClick(false);
            this.f19220c.setRequestingFinish();
            this.f19219b.setClickURL(str2);
            C7357a c7357a = this.f19221d;
            if (c7357a != null) {
                try {
                    c7357a.m24483a(this.f19219b);
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C7712aa.m26198d("DefaultAppletSchemeCallBack", e3.getMessage());
                    }
                }
            }
        } catch (Exception e4) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26198d("DefaultAppletSchemeCallBack", e4.getMessage());
            }
        }
    }
}
