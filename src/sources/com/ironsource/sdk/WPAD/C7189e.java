package com.ironsource.sdk.WPAD;

import android.content.Context;
import com.ironsource.environment.thread.C6911b;
import com.ironsource.sdk.C7191a;
import com.ironsource.sdk.ISNAdView.InterfaceC7181b;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.WPAD.e */
/* loaded from: classes3.dex */
public class C7189e implements InterfaceC7185a {

    /* renamed from: b */
    private static final String f17267b = "e";

    /* renamed from: c */
    private static C7189e f17268c;

    /* renamed from: a */
    private final Map<String, InterfaceC7190f> f17269a = Collections.synchronizedMap(new HashMap());

    /* renamed from: com.ironsource.sdk.WPAD.e$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C7188d f17270a;

        /* renamed from: b */
        final /* synthetic */ Context f17271b;

        /* renamed from: c */
        final /* synthetic */ String f17272c;

        a(C7188d c7188d, Context context, String str) {
            this.f17270a = c7188d;
            this.f17271b = context;
            this.f17272c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7189e.this.f17269a.put(this.f17272c, new C7186b(this.f17270a, this.f17271b));
        }
    }

    /* renamed from: a */
    public static synchronized C7189e m22964a() {
        C7189e c7189e;
        synchronized (C7189e.class) {
            if (f17268c == null) {
                f17268c = new C7189e();
            }
            c7189e = f17268c;
        }
        return c7189e;
    }

    /* renamed from: a */
    private C7191a m22965a(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString(C7198a.h.f17572O));
            String obj = jSONObject2.get("height").toString();
            String obj2 = jSONObject2.get("width").toString();
            return new C7191a(Integer.parseInt(obj2), Integer.parseInt(obj), jSONObject2.get("label").toString());
        } catch (Exception unused) {
            return new C7191a();
        }
    }

    /* renamed from: b */
    private C7191a m22967b(JSONObject jSONObject) {
        C7191a c7191a = new C7191a();
        try {
            return m22965a(jSONObject);
        } catch (Exception e2) {
            e2.printStackTrace();
            return c7191a;
        }
    }

    /* renamed from: d */
    private boolean m22968d(JSONObject jSONObject) {
        try {
            return jSONObject.getBoolean(C7198a.h.f17620s0);
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.ironsource.sdk.WPAD.InterfaceC7185a
    /* renamed from: a */
    public InterfaceC7190f mo22933a(String str) {
        if (str.isEmpty() || !this.f17269a.containsKey(str)) {
            return null;
        }
        return this.f17269a.get(str);
    }

    /* renamed from: a */
    public void m22969a(InterfaceC7181b interfaceC7181b, JSONObject jSONObject, Context context, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.m23808i(f17267b, "loadWithUrl fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        C7191a m22967b = m22967b(jSONObject);
        if (this.f17269a.containsKey(string)) {
            Logger.m23808i(f17267b, "sendMessageToAd fail - collection already contain adViewId");
            throw new Exception("collection already contain adViewId");
        }
        C7188d c7188d = new C7188d(interfaceC7181b, context, string, m22967b);
        c7188d.m22961e(IronSourceStorageUtils.getNetworkStorageDir(context));
        c7188d.mo22941b(jSONObject, str, str2);
        if (m22968d(jSONObject)) {
            C6911b.f14902a.m20641c(new a(c7188d, context, string));
        } else {
            this.f17269a.put(string, c7188d);
        }
    }

    /* renamed from: a */
    public void m22970a(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.m23808i(f17267b, "removeAdView fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        if (!this.f17269a.containsKey(string)) {
            Logger.m23808i(f17267b, "removeAdView fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        InterfaceC7190f interfaceC7190f = this.f17269a.get(string);
        if (interfaceC7190f != null) {
            interfaceC7190f.mo22940a(jSONObject, str, str2);
        }
    }

    /* renamed from: b */
    public void m22971b(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.m23808i(f17267b, "performWebViewAction fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        if (!this.f17269a.containsKey(string)) {
            Logger.m23808i(f17267b, "performWebViewAction fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        InterfaceC7190f interfaceC7190f = this.f17269a.get(string);
        String string2 = jSONObject.getString(C7198a.h.f17626v0);
        if (interfaceC7190f != null) {
            interfaceC7190f.mo22939a(string2, str, str2);
        }
    }

    /* renamed from: c */
    public String m22972c(JSONObject jSONObject) throws JSONException {
        return (jSONObject == null || !jSONObject.has("adViewId")) ? (jSONObject == null || !jSONObject.has("params")) ? "" : new JSONObject(jSONObject.getString("params")).getString("adViewId") : jSONObject.getString("adViewId");
    }

    /* renamed from: c */
    public void m22973c(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.m23808i(f17267b, "removeAdView fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        if (!this.f17269a.containsKey(string)) {
            Logger.m23808i(f17267b, "removeAdView fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        InterfaceC7190f interfaceC7190f = this.f17269a.get(string);
        this.f17269a.remove(string);
        if (interfaceC7190f != null) {
            interfaceC7190f.mo22938a(str, str2);
        }
    }

    /* renamed from: d */
    public void m22974d(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = new JSONObject(jSONObject.getString("params")).getString("adViewId");
        if (string.isEmpty()) {
            Logger.m23808i(f17267b, "sendMessageToAd fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        if (!this.f17269a.containsKey(string)) {
            Logger.m23808i(f17267b, "sendMessageToAd fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        InterfaceC7190f interfaceC7190f = this.f17269a.get(string);
        if (interfaceC7190f != null) {
            interfaceC7190f.mo22942c(jSONObject, str, str2);
        }
    }
}
