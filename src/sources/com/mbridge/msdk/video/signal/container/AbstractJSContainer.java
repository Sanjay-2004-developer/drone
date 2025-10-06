package com.mbridge.msdk.video.signal.container;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.widget.FrameLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.video.signal.InterfaceC8394a;
import com.mbridge.msdk.video.signal.InterfaceC8409b;
import com.mbridge.msdk.video.signal.InterfaceC8410c;
import com.mbridge.msdk.video.signal.InterfaceC8503e;
import com.mbridge.msdk.video.signal.InterfaceC8504f;
import com.mbridge.msdk.video.signal.InterfaceC8508h;
import com.mbridge.msdk.video.signal.InterfaceC8509i;
import com.mbridge.msdk.video.signal.factory.C8505a;
import com.mbridge.msdk.video.signal.factory.IJSFactory;
import com.mbridge.msdk.video.signal.p419a.C8404j;
import com.mbridge.msdk.videocommon.C8511a;
import com.mbridge.msdk.videocommon.p421b.C8515c;
import com.mbridge.msdk.videocommon.p423d.C8521c;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AbstractJSContainer extends FrameLayout implements IJSFactory {

    /* renamed from: a */
    private int f24295a;

    /* renamed from: b */
    private int f24296b;

    /* renamed from: j */
    protected Activity f24297j;

    /* renamed from: k */
    protected String f24298k;

    /* renamed from: l */
    protected String f24299l;

    /* renamed from: m */
    protected C8521c f24300m;

    /* renamed from: n */
    protected String f24301n;

    /* renamed from: o */
    protected C8515c f24302o;

    /* renamed from: p */
    protected String f24303p;

    /* renamed from: q */
    protected int f24304q;

    /* renamed from: r */
    protected boolean f24305r;

    /* renamed from: s */
    protected boolean f24306s;

    /* renamed from: t */
    protected int f24307t;

    /* renamed from: u */
    protected int f24308u;

    /* renamed from: v */
    protected int f24309v;

    /* renamed from: w */
    protected boolean f24310w;

    /* renamed from: x */
    protected IJSFactory f24311x;

    public AbstractJSContainer(Context context) {
        super(context);
        this.f24295a = 0;
        this.f24296b = 1;
        this.f24304q = 2;
        this.f24305r = false;
        this.f24306s = false;
        this.f24310w = false;
        this.f24311x = new C8505a();
    }

    public AbstractJSContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24295a = 0;
        this.f24296b = 1;
        this.f24304q = 2;
        this.f24305r = false;
        this.f24306s = false;
        this.f24310w = false;
        this.f24311x = new C8505a();
    }

    public void registerJsFactory(IJSFactory iJSFactory) {
        this.f24311x = iJSFactory;
    }

    public void onResume() {
        if (C7532b.f20158c) {
            return;
        }
        if (getJSCommon().mo28518b()) {
            getActivityProxy().mo28500b();
        }
        getActivityProxy().mo28498a(0);
    }

    public void onPause() {
        if (getJSCommon().mo28518b()) {
            getActivityProxy().mo28497a();
        }
        getActivityProxy().mo28498a(1);
    }

    public void onStop() {
        if (getJSCommon().mo28518b()) {
            getActivityProxy().mo28501c();
        }
        getActivityProxy().mo28498a(3);
    }

    public void onRestart() {
        if (getJSCommon().mo28518b()) {
            getActivityProxy().mo28503e();
        }
        getActivityProxy().mo28498a(4);
    }

    public void onStart() {
        if (getJSCommon().mo28518b()) {
            getActivityProxy().mo28502d();
        }
        getActivityProxy().mo28498a(2);
    }

    public void onDestroy() {
        if (getJSCommon().mo28518b()) {
            getActivityProxy().mo28504f();
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        if (getJSCommon().mo28518b()) {
            getActivityProxy().mo28499a(configuration);
        }
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8394a getActivityProxy() {
        return this.f24311x.getActivityProxy();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8410c getJSCommon() {
        return this.f24311x.getJSCommon();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8509i getJSVideoModule() {
        return this.f24311x.getJSVideoModule();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8504f getJSNotifyProxy() {
        return this.f24311x.getJSNotifyProxy();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8503e getJSContainerModule() {
        return this.f24311x.getJSContainerModule();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8508h getIJSRewardVideoV1() {
        return this.f24311x.getIJSRewardVideoV1();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public InterfaceC8409b getJSBTModule() {
        return this.f24311x.getJSBTModule();
    }

    /* renamed from: a */
    protected final void m28672a(Object obj) {
        C7883g.m27078a().m27081a(obj, m28669a(this.f24295a));
    }

    /* renamed from: a */
    protected final void m28673a(Object obj, String str) {
        C7883g.m27078a().m27083b(obj, Base64.encodeToString(str.getBytes(), 2));
    }

    /* renamed from: a */
    private String m28669a(int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i2);
            String jSONObject2 = jSONObject.toString();
            return !TextUtils.isEmpty(jSONObject2) ? Base64.encodeToString(jSONObject2.getBytes(), 2) : "";
        } catch (Throwable unused) {
            C7712aa.m26198d("AbstractJSContainer", "code to string is error");
            return "";
        }
    }

    public void setRewardId(String str) {
        this.f24303p = str;
    }

    public void setUserId(String str) {
        this.f24301n = str;
    }

    public void setUnitId(String str) {
        this.f24298k = str;
    }

    public String getUnitId() {
        return this.f24298k;
    }

    public String getPlacementId() {
        return this.f24299l;
    }

    public void setPlacementId(String str) {
        this.f24299l = str;
    }

    public void setActivity(Activity activity) {
        this.f24297j = activity;
    }

    public void setReward(C8515c c8515c) {
        this.f24302o = c8515c;
    }

    public void setMute(int i2) {
        this.f24304q = i2;
    }

    public void setIV(boolean z) {
        this.f24305r = z;
    }

    public void setBidCampaign(boolean z) {
        this.f24306s = z;
    }

    public void setIVRewardEnable(int i2, int i3, int i4) {
        this.f24307t = i2;
        this.f24308u = i3;
        this.f24309v = i4;
    }

    public void setBigOffer(boolean z) {
        this.f24310w = z;
    }

    public void setRewardUnitSetting(C8521c c8521c) {
        this.f24300m = c8521c;
    }

    /* renamed from: a */
    protected void mo28039a(String str) {
        C7712aa.m26198d("AbstractJSContainer", str);
        Activity activity = this.f24297j;
        if (activity != null) {
            activity.finish();
        }
    }

    /* renamed from: b */
    protected final C8404j m28674b(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return null;
        }
        C8511a.a m28679a = C8511a.m28679a(this.f24305r ? 287 : 94, campaignEx);
        if (m28679a != null && m28679a.m28695c()) {
            WindVaneWebView m28690a = m28679a.m28690a();
            if (m28690a.getObject() instanceof C8404j) {
                return (C8404j) m28690a.getObject();
            }
        }
        return null;
    }

    /* renamed from: c */
    protected final int m28676c(CampaignEx campaignEx) {
        C8404j m28674b = m28674b(campaignEx);
        if (m28674b != null) {
            return m28674b.m28534l();
        }
        return 0;
    }

    /* renamed from: a */
    protected final void m28671a(C8521c c8521c, CampaignEx campaignEx) {
        CampaignEx.C7587c rewardTemplateMode;
        if (m28676c(campaignEx) == 1) {
            return;
        }
        if (((campaignEx == null || (rewardTemplateMode = campaignEx.getRewardTemplateMode()) == null) ? false : m28670b(rewardTemplateMode.m25410c())) || c8521c == null) {
            return;
        }
        m28670b(this.f24300m.m28794c());
    }

    /* renamed from: b */
    private boolean m28670b(int i2) {
        boolean z = true;
        try {
            if (i2 == 1) {
                this.f24297j.setRequestedOrientation(12);
            } else {
                if (i2 != 2) {
                    z = false;
                    return z;
                }
                this.f24297j.setRequestedOrientation(11);
            }
            return z;
        } catch (Throwable th) {
            C7712aa.m26196b("AbstractJSContainer", th.getMessage(), th);
            return false;
        }
    }

    /* renamed from: b */
    protected final String m28675b() {
        C8521c c8521c;
        if (TextUtils.isEmpty(this.f24299l) && (c8521c = this.f24300m) != null && !TextUtils.isEmpty(c8521c.m28778A())) {
            return this.f24300m.m28778A();
        }
        return this.f24299l;
    }
}
