package com.mbridge.msdk.splash.signal;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7549k;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.mbsignalcommon.base.C7864d;
import com.mbridge.msdk.mbsignalcommon.communication.C7868b;
import com.mbridge.msdk.mbsignalcommon.windvane.C7877a;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p312c.C7356h;
import com.mbridge.msdk.splash.p387a.C8115a;
import com.mbridge.msdk.splash.p391d.InterfaceC8125a;
import com.mbridge.msdk.splash.p392e.C8129a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SplashSignalCommunicationImpl.java */
/* renamed from: com.mbridge.msdk.splash.signal.b */
/* loaded from: classes3.dex */
public final class C8139b implements InterfaceC8138a {

    /* renamed from: b */
    private WeakReference<Context> f22924b;

    /* renamed from: c */
    private List<CampaignEx> f22925c;

    /* renamed from: d */
    private String f22926d;

    /* renamed from: e */
    private String f22927e;

    /* renamed from: f */
    private int f22928f;

    /* renamed from: g */
    private int f22929g;

    /* renamed from: i */
    private int f22931i;

    /* renamed from: j */
    private InterfaceC8125a f22932j;

    /* renamed from: k */
    private SplashExpandDialog f22933k;

    /* renamed from: a */
    private String f22923a = "SplashSignalCommunicationImpl";

    /* renamed from: h */
    private int f22930h = 5;

    public C8139b(Context context, String str, String str2) {
        this.f22927e = str;
        this.f22926d = str2;
        this.f22924b = new WeakReference<>(context);
    }

    /* renamed from: a */
    public final void m27818a(Context context) {
        this.f22924b = new WeakReference<>(context);
    }

    /* renamed from: a */
    public final void m27817a(int i2) {
        this.f22929g = i2;
    }

    /* renamed from: b */
    public final void m27823b(int i2) {
        this.f22930h = i2;
    }

    /* renamed from: c */
    public final void m27825c(int i2) {
        this.f22931i = i2;
    }

    /* renamed from: a */
    public final void m27819a(InterfaceC8125a interfaceC8125a) {
        if (interfaceC8125a != null) {
            this.f22932j = interfaceC8125a;
        }
    }

    /* renamed from: a */
    public final InterfaceC8125a m27816a() {
        return this.f22932j;
    }

    /* renamed from: a */
    public final void m27821a(List<CampaignEx> list) {
        this.f22925c = list;
    }

    /* renamed from: b */
    public final List<CampaignEx> m27822b() {
        return this.f22925c;
    }

    /* renamed from: a */
    public final void m27820a(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            C8115a c8115a = new C8115a(C7535b.m25216d().m25238g());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("dev_close_state", this.f22928f);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put(C7198a.h.f17559G, c8115a.m27556a());
            jSONObject.put("campaignList", CampaignEx.parseCamplistToJson(this.f22925c));
            C7356h m24399e = C7354f.m24384a().m24399e(C7535b.m25216d().m25239h(), this.f22926d);
            if (m24399e == null) {
                m24399e = C7356h.m24420d(this.f22926d);
            }
            if (!TextUtils.isEmpty(this.f22927e)) {
                m24399e.m24435g(this.f22927e);
            }
            m24399e.m24426a(this.f22926d);
            m24399e.m24428b(this.f22930h);
            m24399e.m24425a(this.f22929g);
            jSONObject.put("unitSetting", m24399e.m24447t());
            String m24396c = C7354f.m24384a().m24396c(C7535b.m25216d().m25239h());
            if (!TextUtils.isEmpty(m24396c)) {
                jSONObject.put("appSetting", new JSONObject(m24396c));
            }
            jSONObject.put("sdk_info", C7864d.f21860a);
            C7712aa.m26198d(this.f22923a, C7198a.a.f17408e + jSONObject.toString());
            C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            C7712aa.m26196b(this.f22923a, C7198a.a.f17408e, th);
        }
    }

    /* renamed from: b */
    public final void m27824b(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int optInt = new JSONObject(str).optInt("state");
            InterfaceC8125a interfaceC8125a = this.f22932j;
            if (interfaceC8125a != null) {
                interfaceC8125a.mo27713a(optInt);
            }
        } catch (Throwable th) {
            C7712aa.m26196b(this.f22923a, "toggleCloseBtn", th);
        }
    }

    /* renamed from: c */
    public final void m27826c(Object obj, String str) {
        InterfaceC8125a interfaceC8125a = this.f22932j;
        if (interfaceC8125a != null) {
            interfaceC8125a.mo27716a(obj, str);
        }
    }

    /* renamed from: d */
    public final void m27827d(Object obj, String str) {
        C7712aa.m26198d(this.f22923a, CampaignEx.JSON_NATIVE_VIDEO_CLICK);
        try {
            if (this.f22925c == null || TextUtils.isEmpty(str)) {
                return;
            }
            CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(new JSONObject(str));
            InterfaceC8125a interfaceC8125a = this.f22932j;
            if (interfaceC8125a != null) {
                interfaceC8125a.mo27715a(parseCampaignWithBackData);
            }
        } catch (Throwable th) {
            C7712aa.m26196b(this.f22923a, CampaignEx.JSON_NATIVE_VIDEO_CLICK, th);
        }
    }

    /* renamed from: e */
    public final void m27828e(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        C7712aa.m26198d(this.f22923a, "openURL:" + str);
        if (TextUtils.isEmpty(str)) {
            C7868b.m27036a(obj, "params is null");
            return;
        }
        Context m25238g = C7535b.m25216d().m25238g();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (m25238g == null) {
            try {
                if ((obj instanceof C7877a) && (windVaneWebView = ((C7877a) obj).f21918a) != null) {
                    m25238g = windVaneWebView.getContext();
                }
            } catch (Exception e2) {
                C7712aa.m26198d(this.f22923a, e2.getMessage());
            }
        }
        if (m25238g == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("url");
            int optInt = jSONObject.optInt("type");
            if (optInt == 1) {
                C7361b.m24532a(m25238g, optString);
            } else if (optInt == 2) {
                C7361b.m24534b(m25238g, optString);
            }
        } catch (JSONException e3) {
            C7712aa.m26198d(this.f22923a, e3.getMessage());
        } catch (Throwable th) {
            C7712aa.m26198d(this.f22923a, th.getMessage());
        }
    }

    /* renamed from: f */
    public final void m27829f(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int i2 = new JSONObject(str).getInt("countdown");
            InterfaceC8125a interfaceC8125a = this.f22932j;
            if (interfaceC8125a != null) {
                interfaceC8125a.mo27719b(i2);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public final void open(String str) {
        InterfaceC8125a interfaceC8125a = this.f22932j;
        if (interfaceC8125a != null) {
            interfaceC8125a.mo27718a(true, str);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public final void close() {
        C7712aa.m26198d(this.f22923a, "close");
        try {
            InterfaceC8125a interfaceC8125a = this.f22932j;
            if (interfaceC8125a != null) {
                interfaceC8125a.mo27712a();
            }
        } catch (Throwable th) {
            C7712aa.m26196b(this.f22923a, "close", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public final void unload() {
        close();
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public final CampaignEx getMraidCampaign() {
        List<CampaignEx> list = this.f22925c;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.f22925c.get(0);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public final void useCustomClose(boolean z) {
        int i2 = z ? 2 : 1;
        try {
            InterfaceC8125a interfaceC8125a = this.f22932j;
            if (interfaceC8125a != null) {
                interfaceC8125a.mo27713a(i2);
            }
        } catch (Throwable th) {
            C7712aa.m26196b(this.f22923a, "useCustomClose", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public final void expand(String str, boolean z) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("url", str);
            bundle.putBoolean("shouldUseCustomClose", z);
            WeakReference<Context> weakReference = this.f22924b;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            SplashExpandDialog splashExpandDialog = this.f22933k;
            if (splashExpandDialog == null || !splashExpandDialog.isShowing()) {
                SplashExpandDialog splashExpandDialog2 = new SplashExpandDialog(this.f22924b.get(), bundle, this.f22932j);
                this.f22933k = splashExpandDialog2;
                splashExpandDialog2.setCampaignList(this.f22926d, this.f22925c);
                this.f22933k.show();
                InterfaceC8125a interfaceC8125a = this.f22932j;
                if (interfaceC8125a != null) {
                    interfaceC8125a.mo27717a(true);
                }
                C8129a.m27798a(this.f22926d, getMraidCampaign(), str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b(this.f22923a, "expand", th);
        }
    }

    /* renamed from: g */
    public final void m27830g(Object obj, String str) {
        C7712aa.m26192a(this.f22923a, "sendImpressions:" + str);
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            final ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String string = jSONArray.getString(i2);
                for (CampaignEx campaignEx : this.f22925c) {
                    if (campaignEx.getId().equals(string)) {
                        C7608d.m25660a(this.f22926d, campaignEx, "splash");
                        arrayList.add(string);
                    }
                }
            }
            new Thread(new Runnable() { // from class: com.mbridge.msdk.splash.signal.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C7549k m25353a = C7549k.m25353a(C7546h.m25341a(C7535b.m25216d().m25238g()));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            m25353a.m25359b((String) it.next());
                        }
                    } catch (Exception unused) {
                        C7712aa.m26198d(C8139b.this.f22923a, "campain can't insert db");
                    }
                }
            }).start();
        } catch (Throwable th) {
            C7712aa.m26196b(this.f22923a, "sendImpressions", th);
        }
    }

    /* renamed from: h */
    public final void m27831h(Object obj, String str) {
        C7712aa.m26192a(this.f22923a, "reportUrls:" + str);
        if (TextUtils.isEmpty(str)) {
            C7868b.m27036a(obj, "params is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                int optInt = jSONObject.optInt("type");
                String m26251a = C7717af.m26251a(jSONObject.optString("url"), "&tun=", C7748w.m26470y() + "");
                int optInt2 = jSONObject.optInt("report");
                if (optInt2 == 0) {
                    Context m25238g = C7535b.m25216d().m25238g();
                    List<CampaignEx> list = this.f22925c;
                    C7357a.m24457a(m25238g, list != null ? list.get(0) : null, "", m26251a, false, optInt != 0);
                } else {
                    Context m25238g2 = C7535b.m25216d().m25238g();
                    List<CampaignEx> list2 = this.f22925c;
                    C7357a.m24458a(m25238g2, list2 != null ? list2.get(0) : null, "", m26251a, false, optInt != 0, optInt2);
                }
            }
            C7883g.m27078a().m27081a(obj, C8140c.m27836a(0));
        } catch (Throwable th) {
            C7712aa.m26196b(this.f22923a, "reportUrls", th);
        }
    }

    /* renamed from: i */
    public final void m27832i(Object obj, String str) {
        try {
            if (obj instanceof C7877a) {
                C7883g.m27078a().m27079a(((C7877a) obj).f21918a);
            }
        } catch (Throwable th) {
            C7712aa.m26196b(this.f22923a, "onSignalCommunication", th);
        }
    }

    /* renamed from: j */
    public final void m27833j(Object obj, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", 0);
            jSONObject.put("message", "Call pause count down success.");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("countdown", this.f22931i);
            jSONObject.put("data", jSONObject2);
            C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            C7712aa.m26198d(this.f22923a, e2.getMessage());
        }
        InterfaceC8125a interfaceC8125a = this.f22932j;
        if (interfaceC8125a != null) {
            interfaceC8125a.mo27714a(1, -1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m27834k(java.lang.Object r3, java.lang.String r4) {
        /*
            r2 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            r1 = 0
            if (r0 != 0) goto L2c
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L22
            r0.<init>(r4)     // Catch: java.lang.Exception -> L22
            java.lang.String r4 = "countdown"
            int r4 = r0.optInt(r4)     // Catch: java.lang.Exception -> L22
            com.mbridge.msdk.mbsignalcommon.windvane.g r0 = com.mbridge.msdk.mbsignalcommon.windvane.C7883g.m27078a()     // Catch: java.lang.Exception -> L1f
            java.lang.String r1 = com.mbridge.msdk.splash.signal.C8140c.m27836a(r1)     // Catch: java.lang.Exception -> L1f
            r0.m27081a(r3, r1)     // Catch: java.lang.Exception -> L1f
            r1 = r4
            goto L2c
        L1f:
            r3 = move-exception
            r1 = r4
            goto L23
        L22:
            r3 = move-exception
        L23:
            java.lang.String r4 = r2.f22923a
            java.lang.String r3 = r3.getMessage()
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r4, r3)
        L2c:
            com.mbridge.msdk.splash.d.a r3 = r2.f22932j
            if (r3 == 0) goto L34
            r4 = 2
            r3.mo27714a(r4, r1)
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.splash.signal.C8139b.m27834k(java.lang.Object, java.lang.String):void");
    }
}
