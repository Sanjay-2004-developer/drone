package com.mbridge.msdk.advanced.js;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.db.k;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.mbsignalcommon.base.d;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NativeAdvancedSignalCommunicationImpl.java */
/* loaded from: classes3.dex */
public final class b extends com.mbridge.msdk.mbsignalcommon.communication.a {

    /* renamed from: c, reason: collision with root package name */
    private WeakReference<Context> f12217c;

    /* renamed from: d, reason: collision with root package name */
    private List<CampaignEx> f12218d;

    /* renamed from: e, reason: collision with root package name */
    private String f12219e;

    /* renamed from: f, reason: collision with root package name */
    private String f12220f;

    /* renamed from: g, reason: collision with root package name */
    private int f12221g;

    /* renamed from: h, reason: collision with root package name */
    private int f12222h;

    /* renamed from: j, reason: collision with root package name */
    private com.mbridge.msdk.advanced.b.a f12224j;

    /* renamed from: k, reason: collision with root package name */
    private NativeAdvancedExpandDialog f12225k;

    /* renamed from: b, reason: collision with root package name */
    private String f12216b = "NativeAdvancedSignalCommunicationImpl";

    /* renamed from: i, reason: collision with root package name */
    private int f12223i = 5;

    public b(Context context, String str, String str2) {
        this.f12220f = str;
        this.f12219e = str2;
        this.f12217c = new WeakReference<>(context);
    }

    public final void a(int i2) {
        this.f12222h = i2;
    }

    public final void b(int i2) {
        this.f12223i = i2;
    }

    public final void a(com.mbridge.msdk.advanced.b.a aVar) {
        if (aVar != null) {
            this.f12224j = aVar;
        }
    }

    public final void a(List<CampaignEx> list) {
        this.f12218d = list;
    }

    public final List<CampaignEx> a() {
        return this.f12218d;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.a, com.mbridge.msdk.mbsignalcommon.communication.c
    public final void a(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            com.mbridge.msdk.advanced.common.a aVar = new com.mbridge.msdk.advanced.common.a(com.mbridge.msdk.foundation.controller.b.d().g());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("dev_close_state", this.f12221g);
            jSONObject2.put("customURLScheme", 1);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put(a.h.G, aVar.a());
            jSONObject.put("campaignList", CampaignEx.parseCamplistToJson(this.f12218d));
            h f2 = f.a().f(com.mbridge.msdk.foundation.controller.b.d().h(), this.f12219e);
            if (f2 == null) {
                f2 = h.c(this.f12219e);
            }
            if (!TextUtils.isEmpty(this.f12220f)) {
                f2.g(this.f12220f);
            }
            f2.a(this.f12219e);
            f2.b(this.f12223i);
            f2.a(this.f12222h);
            jSONObject.put("unitSetting", f2.t());
            String c2 = f.a().c(com.mbridge.msdk.foundation.controller.b.d().h());
            if (!TextUtils.isEmpty(c2)) {
                jSONObject.put("appSetting", new JSONObject(c2));
            }
            jSONObject.put("sdk_info", d.f14874a);
            aa.d(this.f12216b, a.C0240a.f11074e + jSONObject.toString());
            g.a().a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            aa.b(this.f12216b, a.C0240a.f11074e, th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.a, com.mbridge.msdk.mbsignalcommon.communication.c
    public final void b(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(new JSONObject(str).getJSONObject("pt"));
            com.mbridge.msdk.advanced.b.a aVar = this.f12224j;
            if (aVar != null) {
                aVar.a(parseCampaignWithBackData);
            }
        } catch (Throwable th) {
            aa.b(this.f12216b, CampaignEx.JSON_NATIVE_VIDEO_CLICK, th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.a, com.mbridge.msdk.mbsignalcommon.communication.c
    public final void c(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        try {
            if (!(obj instanceof com.mbridge.msdk.mbsignalcommon.windvane.a) || (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f14932a) == null) {
                return;
            }
            try {
                windVaneWebView.getWebViewListener().a(windVaneWebView, new JSONObject(str).getInt("isReady"));
            } catch (Exception unused) {
                windVaneWebView.getWebViewListener().a(windVaneWebView, 2);
            }
        } catch (Throwable th) {
            aa.a(this.f12216b, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.a, com.mbridge.msdk.mbsignalcommon.communication.c
    public final void d(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int optInt = new JSONObject(str).optInt("state");
            com.mbridge.msdk.advanced.b.a aVar = this.f12224j;
            if (aVar != null) {
                aVar.a(optInt);
            }
        } catch (Throwable th) {
            aa.b(this.f12216b, "toggleCloseBtn", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.a, com.mbridge.msdk.mbsignalcommon.communication.c
    public final void e(Object obj, String str) {
        if (this.f12224j != null) {
            a.a(obj);
            this.f12224j.a(obj, str);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.a, com.mbridge.msdk.mbsignalcommon.communication.c
    public final void f(Object obj, String str) {
        try {
            if (obj instanceof com.mbridge.msdk.mbsignalcommon.windvane.a) {
                g.a().a(((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f14932a);
            }
        } catch (Throwable th) {
            aa.b(this.f12216b, "onSignalCommunicationConnect", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.a, com.mbridge.msdk.mbsignalcommon.communication.c
    public final void g(Object obj, String str) {
        aa.d(this.f12216b, "install");
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(new JSONObject(str).optJSONObject("pt"));
            com.mbridge.msdk.advanced.b.a aVar = this.f12224j;
            if (aVar != null) {
                aVar.a(parseCampaignWithBackData);
            }
        } catch (Throwable th) {
            aa.b(this.f12216b, "install", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.a, com.mbridge.msdk.mbsignalcommon.communication.c
    public final void h(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int i2 = new JSONObject(str).getInt("countdown");
            com.mbridge.msdk.advanced.b.a aVar = this.f12224j;
            if (aVar != null) {
                aVar.b(i2);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public final void open(String str) {
        com.mbridge.msdk.advanced.b.a aVar = this.f12224j;
        if (aVar != null) {
            aVar.a(true, str);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public final void close() {
        aa.d(this.f12216b, "close");
        try {
            com.mbridge.msdk.advanced.b.a aVar = this.f12224j;
            if (aVar != null) {
                aVar.a();
            }
        } catch (Throwable th) {
            aa.b(this.f12216b, "close", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public final void unload() {
        close();
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public final CampaignEx getMraidCampaign() {
        List<CampaignEx> list = this.f12218d;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.f12218d.get(0);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public final void useCustomClose(boolean z) {
        try {
            if (this.f12222h == -1) {
                int i2 = z ? 2 : 1;
                com.mbridge.msdk.advanced.b.a aVar = this.f12224j;
                if (aVar != null) {
                    aVar.a(i2);
                }
            }
        } catch (Throwable th) {
            aa.b(this.f12216b, "useCustomClose", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public final void expand(String str, boolean z) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("url", str);
            bundle.putBoolean("shouldUseCustomClose", z);
            WeakReference<Context> weakReference = this.f12217c;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            NativeAdvancedExpandDialog nativeAdvancedExpandDialog = this.f12225k;
            if (nativeAdvancedExpandDialog == null || !nativeAdvancedExpandDialog.isShowing()) {
                NativeAdvancedExpandDialog nativeAdvancedExpandDialog2 = new NativeAdvancedExpandDialog(this.f12217c.get(), bundle, this.f12224j);
                this.f12225k = nativeAdvancedExpandDialog2;
                nativeAdvancedExpandDialog2.setCampaignList(this.f12219e, this.f12218d);
                this.f12225k.show();
                com.mbridge.msdk.advanced.b.a aVar = this.f12224j;
                if (aVar != null) {
                    aVar.a(true);
                }
                com.mbridge.msdk.advanced.c.a.a(this.f12219e, getMraidCampaign(), str);
            }
        } catch (Throwable th) {
            aa.b(this.f12216b, "expand", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.a, com.mbridge.msdk.mbsignalcommon.communication.c
    public final void i(Object obj, String str) {
        aa.a(this.f12216b, "sendImpressions:" + str);
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            final ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String string = jSONArray.getString(i2);
                for (CampaignEx campaignEx : this.f12218d) {
                    if (campaignEx.getId().equals(string)) {
                        com.mbridge.msdk.foundation.same.a.d.a(this.f12219e, campaignEx, "h5_native");
                        arrayList.add(string);
                    }
                }
            }
            new Thread(new Runnable() { // from class: com.mbridge.msdk.advanced.js.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        k a2 = k.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            a2.b((String) it.next());
                        }
                    } catch (Exception unused) {
                        aa.d(b.this.f12216b, "campain can't insert db");
                    }
                }
            }).start();
        } catch (Throwable th) {
            aa.b(this.f12216b, "sendImpressions", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.a, com.mbridge.msdk.mbsignalcommon.communication.c
    public final void j(Object obj, String str) {
        if (TextUtils.isEmpty(str)) {
            com.mbridge.msdk.mbsignalcommon.communication.b.a(obj, "params is empty");
            return;
        }
        try {
            a.a(obj, new JSONObject(str));
        } catch (Throwable th) {
            aa.a(this.f12216b, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.a, com.mbridge.msdk.mbsignalcommon.communication.c
    public final void k(Object obj, String str) {
        aa.a(this.f12216b, "reportUrls:" + str);
        if (TextUtils.isEmpty(str)) {
            com.mbridge.msdk.mbsignalcommon.communication.b.a(obj, "params is null");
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
                String a2 = af.a(jSONObject.optString("url"), "&tun=", w.y() + "");
                int optInt2 = jSONObject.optInt("report");
                if (optInt2 == 0) {
                    Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
                    List<CampaignEx> list = this.f12218d;
                    com.mbridge.msdk.click.a.a(g2, list != null ? list.get(0) : null, "", a2, false, optInt != 0);
                } else {
                    Context g3 = com.mbridge.msdk.foundation.controller.b.d().g();
                    List<CampaignEx> list2 = this.f12218d;
                    com.mbridge.msdk.click.a.a(g3, list2 != null ? list2.get(0) : null, "", a2, false, optInt != 0, optInt2);
                }
            }
            g.a().a(obj, com.mbridge.msdk.mbsignalcommon.communication.b.a(0));
        } catch (Throwable th) {
            aa.b(this.f12216b, "reportUrls", th);
        }
    }
}
