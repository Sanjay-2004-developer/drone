package com.mbridge.msdk.mbsignalcommon.communication;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.mbsignalcommon.windvane.C7877a;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CommonBannerSignalCommunicationImp.java */
/* renamed from: com.mbridge.msdk.mbsignalcommon.communication.a */
/* loaded from: classes3.dex */
public abstract class AbstractC7867a implements InterfaceC7869c {

    /* renamed from: a */
    public static final String f21879a = "a";

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: f */
    public void mo24181f(Object obj, String str) {
        try {
            if (obj instanceof C7877a) {
                C7883g.m27078a().m27079a(((C7877a) obj).f21918a);
            }
        } catch (Throwable th) {
            C7712aa.m26196b(f21879a, "onSignalCommunication", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: c */
    public void mo24178c(Object obj, String str) {
        C7712aa.m26192a(f21879a, "readyStatus: " + str);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: a */
    public void mo24174a(Object obj, String str) {
        C7712aa.m26192a(f21879a, "init: " + str);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: b */
    public void mo24177b(Object obj, String str) {
        C7712aa.m26192a(f21879a, "click: " + str);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: d */
    public void mo24179d(Object obj, String str) {
        C7712aa.m26192a(f21879a, "toggleCloseBtn: " + str);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: e */
    public void mo24180e(Object obj, String str) {
        C7712aa.m26192a(f21879a, "triggerCloseBtn: " + str);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: i */
    public void mo24184i(Object obj, String str) {
        C7712aa.m26192a(f21879a, "sendImpressions: " + str);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: k */
    public void mo24186k(Object obj, String str) {
        C7712aa.m26192a(f21879a, "reportUrls:" + str);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: l */
    public final void mo27030l(Object obj, String str) {
        C7712aa.m26192a(f21879a, "increaseOfferFrequence:" + str);
        if (TextUtils.isEmpty(str)) {
            C7868b.m27036a(obj, "params is null");
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                C7868b.m27037a(obj, new JSONObject(str));
            } catch (Throwable th) {
                C7712aa.m26196b(f21879a, "increaseOfferFrequence", th);
            }
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: h */
    public void mo24183h(Object obj, String str) {
        C7712aa.m26192a(f21879a, "resetCountdown: " + str);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: m */
    public final void mo27031m(Object obj, String str) {
        C7712aa.m26192a(f21879a, "handlerH5Exception: " + str);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: g */
    public void mo24182g(Object obj, String str) {
        C7712aa.m26192a(f21879a, "install: " + str);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: n */
    public final void mo27032n(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        C7712aa.m26198d(f21879a, "openURL:" + str);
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
                C7712aa.m26198d(f21879a, e2.getMessage());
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
            C7712aa.m26198d(f21879a, e3.getMessage());
        } catch (Throwable th) {
            C7712aa.m26198d(f21879a, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: o */
    public final void mo27033o(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        C7712aa.m26198d(f21879a, "getNetstat:" + str);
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
                C7712aa.m26198d(f21879a, e2.getMessage());
            }
        }
        if (m25238g == null) {
            C7883g.m27078a().m27081a(obj, C7868b.m27035a(1));
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("netstat", C7748w.m26456r(m25238g));
            String jSONObject2 = jSONObject.toString();
            if (!TextUtils.isEmpty(jSONObject2)) {
                jSONObject2 = Base64.encodeToString(jSONObject2.getBytes(), 2);
            }
            C7883g.m27078a().m27081a(obj, jSONObject2);
        } catch (Throwable th) {
            C7712aa.m26198d(f21879a, th.getMessage());
            C7883g.m27078a().m27081a(obj, C7868b.m27035a(1));
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.InterfaceC7869c
    /* renamed from: j */
    public void mo24185j(Object obj, String str) {
        C7712aa.m26192a(f21879a, "getFileInfo:" + str);
    }
}
