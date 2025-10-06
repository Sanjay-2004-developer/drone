package com.mbridge.msdk.mbbanner.common.bridge;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7600m;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7549k;
import com.mbridge.msdk.foundation.p337db.C7554p;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7716ae;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7730e;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.mbbanner.common.p364b.InterfaceC7792a;
import com.mbridge.msdk.mbbanner.common.p366d.C7807a;
import com.mbridge.msdk.mbsignalcommon.base.C7864d;
import com.mbridge.msdk.mbsignalcommon.communication.AbstractC7867a;
import com.mbridge.msdk.mbsignalcommon.communication.C7868b;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p312c.C7356h;
import com.mbridge.msdk.videocommon.download.C8528g;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BannerSignalCommunicationImpl.java */
/* renamed from: com.mbridge.msdk.mbbanner.common.bridge.a */
/* loaded from: classes3.dex */
public final class C7803a extends AbstractC7867a {

    /* renamed from: b */
    private WeakReference<Context> f21476b;

    /* renamed from: c */
    private List<CampaignEx> f21477c;

    /* renamed from: d */
    private String f21478d;

    /* renamed from: e */
    private String f21479e;

    /* renamed from: f */
    private int f21480f;

    /* renamed from: g */
    private InterfaceC7792a f21481g;

    /* renamed from: h */
    private BannerExpandDialog f21482h;

    /* renamed from: i */
    private boolean f21483i = false;

    public C7803a(Context context, String str, String str2) {
        this.f21478d = str;
        this.f21479e = str2;
        this.f21476b = new WeakReference<>(context);
    }

    /* renamed from: a */
    public final void m26715a(InterfaceC7792a interfaceC7792a) {
        if (interfaceC7792a != null) {
            this.f21481g = interfaceC7792a;
        }
    }

    /* renamed from: a */
    public final void m26716a(List<CampaignEx> list) {
        this.f21477c = list;
    }

    /* renamed from: a */
    public final void m26714a(int i2) {
        this.f21480f = i2;
    }

    /* renamed from: a */
    public final void m26713a() {
        if (this.f21481g != null) {
            this.f21481g = null;
        }
        if (this.f21482h != null) {
            this.f21482h = null;
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC7867a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: c */
    public final void mo24178c(Object obj, String str) {
        if (obj != null) {
            try {
                int optInt = new JSONObject(str).optInt("isReady", 1);
                C7883g.m27078a().m27081a(obj, C7868b.m27035a(0));
                InterfaceC7792a interfaceC7792a = this.f21481g;
                if (interfaceC7792a != null) {
                    interfaceC7792a.mo26700b(optInt);
                }
            } catch (Throwable th) {
                C7712aa.m26196b("BannerSignalCommunicationImpl", "readyStatus", th);
            }
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC7867a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: a */
    public final void mo24174a(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            C7730e c7730e = new C7730e(C7535b.m25216d().m25238g());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("dev_close_state", this.f21480f);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put(C7198a.h.f17559G, c7730e.mo26347a());
            jSONObject.put("campaignList", CampaignEx.parseCamplistToJson(this.f21477c));
            C7356h m24399e = C7354f.m24384a().m24399e(C7535b.m25216d().m25239h(), this.f21479e);
            if (m24399e == null) {
                m24399e = C7356h.m24420d(this.f21479e);
            }
            if (!TextUtils.isEmpty(this.f21478d)) {
                m24399e.m24435g(this.f21478d);
            }
            jSONObject.put("unitSetting", m24399e.m24447t());
            String m24396c = C7354f.m24384a().m24396c(C7535b.m25216d().m25239h());
            if (!TextUtils.isEmpty(m24396c)) {
                jSONObject.put("appSetting", new JSONObject(m24396c));
            }
            jSONObject.put("sdk_info", C7864d.f21860a);
            C7712aa.m26198d("BannerSignalCommunicationImpl", C7198a.a.f17408e + jSONObject.toString());
            C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalCommunicationImpl", C7198a.a.f17408e, th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC7867a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: b */
    public final void mo24177b(Object obj, String str) {
        C7712aa.m26198d("BannerSignalCommunicationImpl", CampaignEx.JSON_NATIVE_VIDEO_CLICK);
        try {
            if (this.f21477c == null || TextUtils.isEmpty(str)) {
                return;
            }
            CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(new JSONObject(str).getJSONObject("pt"));
            InterfaceC7792a interfaceC7792a = this.f21481g;
            if (interfaceC7792a != null) {
                interfaceC7792a.mo26696a(parseCampaignWithBackData);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalCommunicationImpl", CampaignEx.JSON_NATIVE_VIDEO_CLICK, th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC7867a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: d */
    public final void mo24179d(Object obj, String str) {
        C7712aa.m26198d("BannerSignalCommunicationImpl", "toggleCloseBtn");
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int optInt = new JSONObject(str).optInt("state");
            InterfaceC7792a interfaceC7792a = this.f21481g;
            if (interfaceC7792a != null) {
                interfaceC7792a.mo26695a(optInt);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalCommunicationImpl", "toggleCloseBtn", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC7867a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: e */
    public final void mo24180e(Object obj, String str) {
        C7712aa.m26198d("BannerSignalCommunicationImpl", "triggerCloseBtn");
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String optString = new JSONObject(str).optString("state");
            InterfaceC7792a interfaceC7792a = this.f21481g;
            if (interfaceC7792a != null) {
                interfaceC7792a.mo26697a(optString);
            }
            C7883g.m27078a().m27081a(obj, C7868b.m27035a(0));
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalCommunicationImpl", "triggerCloseBtn", th);
            C7883g.m27078a().m27081a(obj, C7868b.m27035a(-1));
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC7867a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: i */
    public final void mo24184i(Object obj, String str) {
        C7712aa.m26192a("BannerSignalCommunicationImpl", "sendImpressions:" + str);
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            final ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String string = jSONArray.getString(i2);
                for (CampaignEx campaignEx : this.f21477c) {
                    if (campaignEx.getId().equals(string)) {
                        C7608d.m25660a(this.f21479e, campaignEx, "banner");
                        arrayList.add(string);
                    }
                }
            }
            new Thread(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.bridge.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C7549k m25353a = C7549k.m25353a(C7546h.m25341a(C7535b.m25216d().m25238g()));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            m25353a.m25359b((String) it.next());
                        }
                    } catch (Exception e2) {
                        C7712aa.m26198d("BannerSignalCommunicationImpl", e2.getMessage());
                    }
                }
            }).start();
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalCommunicationImpl", "sendImpressions", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public final void open(String str) {
        C7712aa.m26198d("BannerSignalCommunicationImpl", MRAIDPresenter.OPEN);
        try {
            C7712aa.m26198d("BannerSignalCommunicationImpl", str);
            if (this.f21477c.size() > 1) {
                C7535b.m25216d().m25238g().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                str = null;
            }
            InterfaceC7792a interfaceC7792a = this.f21481g;
            if (interfaceC7792a != null) {
                interfaceC7792a.mo26699a(true, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalCommunicationImpl", MRAIDPresenter.OPEN, th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public final void close() {
        C7712aa.m26198d("BannerSignalCommunicationImpl", "close");
        try {
            InterfaceC7792a interfaceC7792a = this.f21481g;
            if (interfaceC7792a != null) {
                interfaceC7792a.mo26694a();
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalCommunicationImpl", "close", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public final void unload() {
        close();
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public final CampaignEx getMraidCampaign() {
        List<CampaignEx> list = this.f21477c;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.f21477c.get(0);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public final void useCustomClose(boolean z) {
        int i2 = z ? 2 : 1;
        try {
            InterfaceC7792a interfaceC7792a = this.f21481g;
            if (interfaceC7792a != null) {
                interfaceC7792a.mo26695a(i2);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalCommunicationImpl", "useCustomClose", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC7871b
    public final void expand(String str, boolean z) {
        Context context;
        String str2;
        try {
            String str3 = "";
            if (getMraidCampaign() != null) {
                if (TextUtils.isEmpty(getMraidCampaign().getBannerHtml())) {
                    str2 = getMraidCampaign().getBannerUrl();
                } else {
                    str2 = "file:////" + getMraidCampaign().getBannerHtml();
                }
                str3 = str2;
            }
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(str)) {
                str3 = str;
            }
            bundle.putString("url", str3);
            bundle.putBoolean("shouldUseCustomClose", z);
            WeakReference<Context> weakReference = this.f21476b;
            if (weakReference != null && (context = weakReference.get()) != null) {
                BannerExpandDialog bannerExpandDialog = this.f21482h;
                if (bannerExpandDialog != null && bannerExpandDialog.isShowing()) {
                    return;
                }
                BannerExpandDialog bannerExpandDialog2 = new BannerExpandDialog(context, bundle, this.f21481g);
                this.f21482h = bannerExpandDialog2;
                bannerExpandDialog2.setCampaignList(this.f21479e, this.f21477c);
                this.f21482h.show();
            }
            InterfaceC7792a interfaceC7792a = this.f21481g;
            if (interfaceC7792a != null) {
                interfaceC7792a.mo26698a(true);
            }
            C7807a.m26791a(this.f21479e, getMraidCampaign(), str);
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalCommunicationImpl", "expand", th);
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
            m26712a(obj, new JSONObject(str));
        } catch (Throwable th) {
            C7712aa.m26192a("BannerSignalCommunicationImpl", th.getMessage());
        }
    }

    /* renamed from: a */
    private static void m26712a(Object obj, JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        String str4;
        int i2;
        String str5;
        File file;
        JSONObject jSONObject2 = new JSONObject();
        String str6 = "message";
        String str7 = "code";
        int i3 = 1;
        if (jSONObject == null) {
            try {
                jSONObject2.put("code", 1);
                jSONObject2.put("message", "params is null");
                C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                return;
            } catch (JSONException e2) {
                C7712aa.m26192a("BannerSignalCommunicationImpl", e2.getMessage());
                return;
            }
        }
        try {
            jSONObject2.put("code", 0);
            jSONObject2.put("message", "");
            JSONArray jSONArray = jSONObject.getJSONArray("resource");
            if (jSONArray != null && jSONArray.length() > 0) {
                JSONArray jSONArray2 = new JSONArray();
                int length = jSONArray.length();
                int i4 = 0;
                while (i4 < length) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i4);
                    String optString = jSONObject3.optString("ref", "");
                    int i5 = jSONObject3.getInt("type");
                    JSONObject jSONObject4 = new JSONObject();
                    JSONArray jSONArray3 = jSONArray;
                    if (i5 == i3 && !TextUtils.isEmpty(optString)) {
                        JSONObject jSONObject5 = new JSONObject();
                        C7600m m25385a = C7554p.m25381a(C7546h.m25341a(C7535b.m25216d().m25238g())).m25385a(optString);
                        if (m25385a != null) {
                            i2 = length;
                            C7712aa.m26192a("BannerSignalCommunicationImpl", "VideoBean not null");
                            jSONObject5.put("type", 1);
                            str3 = str6;
                            try {
                                jSONObject5.put("videoDataLength", m25385a.m25581c());
                                String m25583e = m25385a.m25583e();
                                str4 = str7;
                                if (TextUtils.isEmpty(m25583e)) {
                                    try {
                                        C7712aa.m26192a("BannerSignalCommunicationImpl", "VideoPath null");
                                        jSONObject5.put("path", "");
                                        jSONObject5.put("path4Web", "");
                                    } catch (Throwable th) {
                                        th = th;
                                        str = str3;
                                        str2 = str4;
                                        jSONObject2.put(str2, 1);
                                        jSONObject2.put(str, th.getLocalizedMessage());
                                        C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                                    }
                                } else {
                                    C7712aa.m26192a("BannerSignalCommunicationImpl", "VideoPath not null");
                                    jSONObject5.put("path", m25583e);
                                    jSONObject5.put("path4Web", m25583e);
                                }
                                if (m25385a.m25582d() == 5) {
                                    jSONObject5.put("downloaded", 1);
                                } else {
                                    jSONObject5.put("downloaded", 0);
                                }
                                jSONObject4.put(optString, jSONObject5);
                                jSONArray2.put(jSONObject4);
                            } catch (Throwable th2) {
                                th = th2;
                                str2 = str7;
                                str = str3;
                                jSONObject2.put(str2, 1);
                                jSONObject2.put(str, th.getLocalizedMessage());
                                C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                            }
                        } else {
                            str3 = str6;
                            str4 = str7;
                            i2 = length;
                            C7712aa.m26192a("BannerSignalCommunicationImpl", "VideoBean null");
                        }
                        i4++;
                        jSONArray = jSONArray3;
                        length = i2;
                        str6 = str3;
                        str7 = str4;
                        i3 = 1;
                    } else {
                        str3 = str6;
                        str4 = str7;
                        i2 = length;
                        if (i5 == 2 && !TextUtils.isEmpty(optString)) {
                            JSONObject jSONObject6 = new JSONObject();
                            jSONObject6.put("type", 2);
                            jSONObject6.put("path", C8528g.m28933a().m28936a(optString) == null ? "" : C8528g.m28933a().m28939b(optString));
                            jSONObject4.put(optString, jSONObject6);
                            jSONArray2.put(jSONObject4);
                        } else if (i5 == 3 && !TextUtils.isEmpty(optString)) {
                            try {
                                file = new File(optString);
                            } catch (Throwable th3) {
                                if (MBridgeConstans.DEBUG) {
                                    th3.printStackTrace();
                                }
                            }
                            if (file.exists() && file.isFile() && file.canRead()) {
                                C7712aa.m26192a("BannerSignalCommunicationImpl", "getFileInfo Mraid file " + optString);
                                str5 = "file:////" + optString;
                                JSONObject jSONObject7 = new JSONObject();
                                jSONObject7.put("type", 3);
                                jSONObject7.put("path", str5);
                                jSONObject4.put(optString, jSONObject7);
                                jSONArray2.put(jSONObject4);
                            }
                            str5 = "";
                            JSONObject jSONObject72 = new JSONObject();
                            jSONObject72.put("type", 3);
                            jSONObject72.put("path", str5);
                            jSONObject4.put(optString, jSONObject72);
                            jSONArray2.put(jSONObject4);
                        } else if (i5 == 4 && !TextUtils.isEmpty(optString)) {
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("type", 4);
                            jSONObject8.put("path", C7716ae.m26226a(optString) == null ? "" : C7716ae.m26226a(optString));
                            jSONObject4.put(optString, jSONObject8);
                            jSONArray2.put(jSONObject4);
                        }
                        i4++;
                        jSONArray = jSONArray3;
                        length = i2;
                        str6 = str3;
                        str7 = str4;
                        i3 = 1;
                    }
                }
                str3 = str6;
                str4 = str7;
                jSONObject2.put("resource", jSONArray2);
                C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                return;
            }
            str3 = "message";
            str2 = "code";
            try {
                jSONObject2.put(str2, 1);
                str = str3;
                try {
                    try {
                        jSONObject2.put(str, "resource is null");
                        C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                    } catch (JSONException e3) {
                        e = e3;
                        C7712aa.m26192a("BannerSignalCommunicationImpl", e.getMessage());
                    }
                } catch (Throwable th4) {
                    th = th4;
                    try {
                        jSONObject2.put(str2, 1);
                        jSONObject2.put(str, th.getLocalizedMessage());
                        C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                    } catch (JSONException e4) {
                        C7712aa.m26192a("BannerSignalCommunicationImpl", e4.getMessage());
                    }
                }
            } catch (JSONException e5) {
                e = e5;
                str = str3;
            } catch (Throwable th5) {
                th = th5;
                str = str3;
                jSONObject2.put(str2, 1);
                jSONObject2.put(str, th.getLocalizedMessage());
                C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            }
        } catch (Throwable th6) {
            th = th6;
            str = str6;
            str2 = str7;
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC7867a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: k */
    public final void mo24186k(Object obj, String str) {
        C7712aa.m26192a("BannerSignalCommunicationImpl", "reportUrls:" + str);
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
                    List<CampaignEx> list = this.f21477c;
                    C7357a.m24457a(m25238g, list != null ? list.get(0) : null, "", m26251a, false, optInt != 0);
                } else {
                    Context m25238g2 = C7535b.m25216d().m25238g();
                    List<CampaignEx> list2 = this.f21477c;
                    C7357a.m24458a(m25238g2, list2 != null ? list2.get(0) : null, "", m26251a, false, optInt != 0, optInt2);
                }
            }
            C7883g.m27078a().m27081a(obj, C7868b.m27035a(0));
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalCommunicationImpl", "reportUrls", th);
        }
    }
}
