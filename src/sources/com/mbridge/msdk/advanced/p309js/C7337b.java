package com.mbridge.msdk.advanced.p309js;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.advanced.common.C7325a;
import com.mbridge.msdk.advanced.p306b.InterfaceC7320a;
import com.mbridge.msdk.advanced.p307c.C7324a;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7549k;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.mbsignalcommon.base.C7864d;
import com.mbridge.msdk.mbsignalcommon.communication.AbstractC7867a;
import com.mbridge.msdk.mbsignalcommon.communication.C7868b;
import com.mbridge.msdk.mbsignalcommon.windvane.C7877a;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p312c.C7356h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NativeAdvancedSignalCommunicationImpl.java */
/* renamed from: com.mbridge.msdk.advanced.js.b */
/* loaded from: classes3.dex */
public final class C7337b extends AbstractC7867a {

    /* renamed from: c */
    private WeakReference<Context> f18868c;

    /* renamed from: d */
    private List<CampaignEx> f18869d;

    /* renamed from: e */
    private String f18870e;

    /* renamed from: f */
    private String f18871f;

    /* renamed from: g */
    private int f18872g;

    /* renamed from: h */
    private int f18873h;

    /* renamed from: j */
    private InterfaceC7320a f18875j;

    /* renamed from: k */
    private NativeAdvancedExpandDialog f18876k;

    /* renamed from: b */
    private String f18867b = "NativeAdvancedSignalCommunicationImpl";

    /* renamed from: i */
    private int f18874i = 5;

    public C7337b(Context context, String str, String str2) {
        this.f18871f = str;
        this.f18870e = str2;
        this.f18868c = new WeakReference<>(context);
    }

    /* renamed from: a */
    public final void m24172a(int i2) {
        this.f18873h = i2;
    }

    /* renamed from: b */
    public final void m24176b(int i2) {
        this.f18874i = i2;
    }

    /* renamed from: a */
    public final void m24173a(InterfaceC7320a interfaceC7320a) {
        if (interfaceC7320a != null) {
            this.f18875j = interfaceC7320a;
        }
    }

    /* renamed from: a */
    public final void m24175a(List<CampaignEx> list) {
        this.f18869d = list;
    }

    /* renamed from: a */
    public final List<CampaignEx> m24171a() {
        return this.f18869d;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC7867a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: a */
    public final void mo24174a(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            C7325a c7325a = new C7325a(C7535b.m25216d().m25238g());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("dev_close_state", this.f18872g);
            jSONObject2.put("customURLScheme", 1);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put(C7198a.h.f17559G, c7325a.m24135a());
            jSONObject.put("campaignList", CampaignEx.parseCamplistToJson(this.f18869d));
            C7356h m24401f = C7354f.m24384a().m24401f(C7535b.m25216d().m25239h(), this.f18870e);
            if (m24401f == null) {
                m24401f = C7356h.m24419c(this.f18870e);
            }
            if (!TextUtils.isEmpty(this.f18871f)) {
                m24401f.m24435g(this.f18871f);
            }
            m24401f.m24426a(this.f18870e);
            m24401f.m24428b(this.f18874i);
            m24401f.m24425a(this.f18873h);
            jSONObject.put("unitSetting", m24401f.m24447t());
            String m24396c = C7354f.m24384a().m24396c(C7535b.m25216d().m25239h());
            if (!TextUtils.isEmpty(m24396c)) {
                jSONObject.put("appSetting", new JSONObject(m24396c));
            }
            jSONObject.put("sdk_info", C7864d.f21860a);
            C7712aa.m26198d(this.f18867b, C7198a.a.f17408e + jSONObject.toString());
            C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            C7712aa.m26196b(this.f18867b, C7198a.a.f17408e, th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC7867a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: b */
    public final void mo24177b(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(new JSONObject(str).getJSONObject("pt"));
            InterfaceC7320a interfaceC7320a = this.f18875j;
            if (interfaceC7320a != null) {
                interfaceC7320a.mo24067a(parseCampaignWithBackData);
            }
        } catch (Throwable th) {
            C7712aa.m26196b(this.f18867b, CampaignEx.JSON_NATIVE_VIDEO_CLICK, th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC7867a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: c */
    public final void mo24178c(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        try {
            if (!(obj instanceof C7877a) || (windVaneWebView = ((C7877a) obj).f21918a) == null) {
                return;
            }
            try {
                windVaneWebView.getWebViewListener().mo24035a(windVaneWebView, new JSONObject(str).getInt("isReady"));
            } catch (Exception unused) {
                windVaneWebView.getWebViewListener().mo24035a(windVaneWebView, 2);
            }
        } catch (Throwable th) {
            C7712aa.m26192a(this.f18867b, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC7867a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: d */
    public final void mo24179d(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int optInt = new JSONObject(str).optInt("state");
            InterfaceC7320a interfaceC7320a = this.f18875j;
            if (interfaceC7320a != null) {
                interfaceC7320a.mo24066a(optInt);
            }
        } catch (Throwable th) {
            C7712aa.m26196b(this.f18867b, "toggleCloseBtn", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC7867a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: e */
    public final void mo24180e(Object obj, String str) {
        if (this.f18875j != null) {
            C7336a.m24168a(obj);
            this.f18875j.mo24068a(obj, str);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC7867a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: f */
    public final void mo24181f(Object obj, String str) {
        try {
            if (obj instanceof C7877a) {
                C7883g.m27078a().m27079a(((C7877a) obj).f21918a);
            }
        } catch (Throwable th) {
            C7712aa.m26196b(this.f18867b, "onSignalCommunicationConnect", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC7867a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: g */
    public final void mo24182g(Object obj, String str) {
        C7712aa.m26198d(this.f18867b, "install");
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(new JSONObject(str).optJSONObject("pt"));
            InterfaceC7320a interfaceC7320a = this.f18875j;
            if (interfaceC7320a != null) {
                interfaceC7320a.mo24067a(parseCampaignWithBackData);
            }
        } catch (Throwable th) {
            C7712aa.m26196b(this.f18867b, "install", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC7867a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: h */
    public final void mo24183h(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int i2 = new JSONObject(str).getInt("countdown");
            InterfaceC7320a interfaceC7320a = this.f18875j;
            if (interfaceC7320a != null) {
                interfaceC7320a.mo24071b(i2);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public final void open(String str) {
        InterfaceC7320a interfaceC7320a = this.f18875j;
        if (interfaceC7320a != null) {
            interfaceC7320a.mo24070a(true, str);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public final void close() {
        C7712aa.m26198d(this.f18867b, "close");
        try {
            InterfaceC7320a interfaceC7320a = this.f18875j;
            if (interfaceC7320a != null) {
                interfaceC7320a.mo24065a();
            }
        } catch (Throwable th) {
            C7712aa.m26196b(this.f18867b, "close", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public final void unload() {
        close();
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public final CampaignEx getMraidCampaign() {
        List<CampaignEx> list = this.f18869d;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.f18869d.get(0);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public final void useCustomClose(boolean z) {
        try {
            if (this.f18873h == -1) {
                int i2 = z ? 2 : 1;
                InterfaceC7320a interfaceC7320a = this.f18875j;
                if (interfaceC7320a != null) {
                    interfaceC7320a.mo24066a(i2);
                }
            }
        } catch (Throwable th) {
            C7712aa.m26196b(this.f18867b, "useCustomClose", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public final void expand(String str, boolean z) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("url", str);
            bundle.putBoolean("shouldUseCustomClose", z);
            WeakReference<Context> weakReference = this.f18868c;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            NativeAdvancedExpandDialog nativeAdvancedExpandDialog = this.f18876k;
            if (nativeAdvancedExpandDialog == null || !nativeAdvancedExpandDialog.isShowing()) {
                NativeAdvancedExpandDialog nativeAdvancedExpandDialog2 = new NativeAdvancedExpandDialog(this.f18868c.get(), bundle, this.f18875j);
                this.f18876k = nativeAdvancedExpandDialog2;
                nativeAdvancedExpandDialog2.setCampaignList(this.f18870e, this.f18869d);
                this.f18876k.show();
                InterfaceC7320a interfaceC7320a = this.f18875j;
                if (interfaceC7320a != null) {
                    interfaceC7320a.mo24069a(true);
                }
                C7324a.m24131a(this.f18870e, getMraidCampaign(), str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b(this.f18867b, "expand", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC7867a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: i */
    public final void mo24184i(Object obj, String str) {
        C7712aa.m26192a(this.f18867b, "sendImpressions:" + str);
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            final ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String string = jSONArray.getString(i2);
                for (CampaignEx campaignEx : this.f18869d) {
                    if (campaignEx.getId().equals(string)) {
                        C7608d.m25660a(this.f18870e, campaignEx, "h5_native");
                        arrayList.add(string);
                    }
                }
            }
            new Thread(new Runnable() { // from class: com.mbridge.msdk.advanced.js.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C7549k m25353a = C7549k.m25353a(C7546h.m25341a(C7535b.m25216d().m25238g()));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            m25353a.m25359b((String) it.next());
                        }
                    } catch (Exception unused) {
                        C7712aa.m26198d(C7337b.this.f18867b, "campain can't insert db");
                    }
                }
            }).start();
        } catch (Throwable th) {
            C7712aa.m26196b(this.f18867b, "sendImpressions", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC7867a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: j */
    public final void mo24185j(Object obj, String str) {
        if (TextUtils.isEmpty(str)) {
            C7868b.m27036a(obj, "params is empty");
            return;
        }
        try {
            C7336a.m24169a(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26192a(this.f18867b, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC7867a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: k */
    public final void mo24186k(Object obj, String str) {
        C7712aa.m26192a(this.f18867b, "reportUrls:" + str);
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
                    List<CampaignEx> list = this.f18869d;
                    C7357a.m24457a(m25238g, list != null ? list.get(0) : null, "", m26251a, false, optInt != 0);
                } else {
                    Context m25238g2 = C7535b.m25216d().m25238g();
                    List<CampaignEx> list2 = this.f18869d;
                    C7357a.m24458a(m25238g2, list2 != null ? list2.get(0) : null, "", m26251a, false, optInt != 0, optInt2);
                }
            }
            C7883g.m27078a().m27081a(obj, C7868b.m27035a(0));
        } catch (Throwable th) {
            C7712aa.m26196b(this.f18867b, "reportUrls", th);
        }
    }
}
