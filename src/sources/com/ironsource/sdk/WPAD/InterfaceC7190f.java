package com.ironsource.sdk.WPAD;

import android.webkit.WebView;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.WPAD.f */
/* loaded from: classes3.dex */
public interface InterfaceC7190f {

    /* renamed from: com.ironsource.sdk.WPAD.f$a */
    public interface a {
        /* renamed from: a */
        void mo22962a(String str);

        /* renamed from: b */
        void mo22963b(String str);
    }

    /* renamed from: a */
    void mo22938a(String str, String str2);

    /* renamed from: a */
    void mo22939a(String str, String str2, String str3);

    /* renamed from: a */
    void mo22940a(JSONObject jSONObject, String str, String str2);

    /* renamed from: b */
    void mo22941b(JSONObject jSONObject, String str, String str2);

    /* renamed from: c */
    void mo22942c(JSONObject jSONObject, String str, String str2) throws JSONException;

    WebView getPresentingView();
}
