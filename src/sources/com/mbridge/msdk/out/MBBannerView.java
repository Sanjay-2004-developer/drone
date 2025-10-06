package com.mbridge.msdk.out;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.mbbanner.common.p366d.C7807a;
import com.mbridge.msdk.mbbanner.p362a.C7787a;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MBBannerView extends RelativeLayout implements BaseExtraInterfaceForHandler {
    private String bidToken;
    private C7787a controller;
    private boolean hadAttached;
    private boolean isVisible;
    private BannerAdListener mBannerAdListener;
    private MBridgeIds mBridgeIds;
    private String unitId;

    public MBBannerView(Context context) {
        this(context, null);
    }

    public MBBannerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MBBannerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.hadAttached = false;
        this.isVisible = false;
        C7535b.m25216d().m25221a(context);
    }

    public void init(BannerSize bannerSize, String str, String str2) {
        this.unitId = str2;
        this.mBridgeIds = new MBridgeIds(str, str2);
        String m26295g = C7717af.m26295g(str2);
        if (!TextUtils.isEmpty(m26295g)) {
            C7717af.m26261a(str2, m26295g);
        }
        C7787a c7787a = new C7787a(this, bannerSize, str, str2);
        this.controller = c7787a;
        c7787a.m26651c(this.isVisible);
        this.controller.m26649b(this.hadAttached);
    }

    public String getRequestId() {
        C7787a c7787a = this.controller;
        return c7787a != null ? c7787a.m26641a() : "";
    }

    public String getCreativeIdWithUnitId() {
        C7787a c7787a = this.controller;
        return c7787a != null ? c7787a.m26648b() : "";
    }

    public void updateBannerSize(BannerSize bannerSize) {
        C7787a c7787a = this.controller;
        if (c7787a != null) {
            c7787a.m26645a(bannerSize);
        }
    }

    public void setRefreshTime(int i2) {
        C7787a c7787a = this.controller;
        if (c7787a == null || i2 < 0) {
            return;
        }
        c7787a.m26642a(i2);
    }

    public void setAllowShowCloseBtn(boolean z) {
        C7787a c7787a = this.controller;
        if (c7787a != null) {
            c7787a.m26647a(z);
        }
    }

    public void load() {
        String md5 = SameMD5.getMD5(C7717af.m26279c());
        try {
            this.mBridgeIds.setLocalRequestId(md5);
            C7807a.m26792a("2000123", this.unitId, md5, "banner_load", 296);
        } catch (Exception unused) {
        }
        C7787a c7787a = this.controller;
        if (c7787a != null) {
            c7787a.m26649b(this.hadAttached);
            this.controller.m26646a("", md5);
        } else {
            BannerAdListener bannerAdListener = this.mBannerAdListener;
            if (bannerAdListener != null) {
                bannerAdListener.onLoadFailed(this.mBridgeIds, "banner controler init error，please check it");
            }
        }
    }

    public void loadFromBid(String str) {
        this.bidToken = str;
        String reportLoadEvent = reportLoadEvent(str);
        if (this.controller != null) {
            if (!TextUtils.isEmpty(str)) {
                this.controller.m26649b(this.hadAttached);
                this.controller.m26642a(0);
                this.controller.m26646a(str, reportLoadEvent);
                return;
            } else {
                BannerAdListener bannerAdListener = this.mBannerAdListener;
                if (bannerAdListener != null) {
                    bannerAdListener.onLoadFailed(this.mBridgeIds, "banner token is null or empty，please check it");
                    return;
                }
                return;
            }
        }
        BannerAdListener bannerAdListener2 = this.mBannerAdListener;
        if (bannerAdListener2 != null) {
            bannerAdListener2.onLoadFailed(this.mBridgeIds, "banner controler init error，please check it");
        }
    }

    private String reportLoadEvent(String str) {
        String str2 = "";
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] split = str.split("_");
                if (split != null && split.length >= 3) {
                    str = split[2];
                }
            } else {
                str = SameMD5.getMD5(C7717af.m26279c());
            }
            str2 = str;
            this.mBridgeIds.setLocalRequestId(str2);
            C7807a.m26792a("2000123", this.unitId, str2, "hb_banner_load", 296);
            return str2;
        } catch (Throwable th) {
            th.printStackTrace();
            return str2;
        }
    }

    public void setBannerAdListener(BannerAdListener bannerAdListener) {
        this.mBannerAdListener = bannerAdListener;
        C7787a c7787a = this.controller;
        if (c7787a != null) {
            c7787a.m26644a(bannerAdListener);
        }
    }

    public void release() {
        if (this.mBannerAdListener != null) {
            this.mBannerAdListener = null;
        }
        C7787a c7787a = this.controller;
        if (c7787a != null) {
            c7787a.m26644a((BannerAdListener) null);
            this.controller.m26650c();
        }
        C7535b.m25216d().m25223a(this.unitId);
        removeAllViews();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        updateAttachedState(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        updateAttachedState(false);
        try {
            C7697m.m26065a().m26085a("2000151", this.mBridgeIds, new HashMap());
        } catch (Exception unused) {
        }
    }

    private void updateAttachedState(boolean z) {
        this.hadAttached = z;
        C7787a c7787a = this.controller;
        if (c7787a != null) {
            c7787a.m26649b(z);
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        this.isVisible = i2 == 0;
        if (this.controller != null) {
            if (i2 == 0) {
                delayedNotify();
            } else {
                if (C7532b.f20158c) {
                    return;
                }
                this.controller.m26651c(false);
            }
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        this.isVisible = i2 == 0;
        if (this.controller != null) {
            if (i2 == 0) {
                delayedNotify();
            } else {
                if (C7532b.f20158c) {
                    return;
                }
                this.controller.m26651c(false);
            }
        }
    }

    private void delayedNotify() {
        postDelayed(new Runnable() { // from class: com.mbridge.msdk.out.MBBannerView.1
            @Override // java.lang.Runnable
            public void run() {
                if (MBBannerView.this.controller == null || C7532b.f20158c) {
                    return;
                }
                MBBannerView.this.controller.m26651c(true);
            }
        }, 200L);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        C7787a c7787a = this.controller;
        if (c7787a != null) {
            c7787a.m26643a(i2, i3, i4, i5);
        }
    }

    public void onPause() {
        if (this.controller == null || !TextUtils.isEmpty(this.bidToken)) {
            return;
        }
        this.controller.m26653e();
    }

    public void onResume() {
        if (this.controller == null || !TextUtils.isEmpty(this.bidToken) || C7532b.f20158c) {
            return;
        }
        this.controller.m26654f();
    }

    @Override // com.mbridge.msdk.out.BaseExtraInterfaceForHandler
    public void setExtraInfo(JSONObject jSONObject) {
        C7535b.m25216d().m25224a(this.unitId, jSONObject);
    }
}
