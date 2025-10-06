package com.ironsource.sdk.WPAD;

import android.content.Context;
import com.ironsource.sdk.constants.a;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class e implements com.ironsource.sdk.WPAD.a {

    /* renamed from: b, reason: collision with root package name */
    private static final String f10938b = "e";

    /* renamed from: c, reason: collision with root package name */
    private static e f10939c;

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, f> f10940a = Collections.synchronizedMap(new HashMap());

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f10941a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f10942b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f10943c;

        a(d dVar, Context context, String str) {
            this.f10941a = dVar;
            this.f10942b = context;
            this.f10943c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.f10940a.put(this.f10943c, new b(this.f10941a, this.f10942b));
        }
    }

    public static synchronized e a() {
        e eVar;
        synchronized (e.class) {
            if (f10939c == null) {
                f10939c = new e();
            }
            eVar = f10939c;
        }
        return eVar;
    }

    private com.ironsource.sdk.a a(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString(a.h.O));
            String obj = jSONObject2.get("height").toString();
            String obj2 = jSONObject2.get("width").toString();
            return new com.ironsource.sdk.a(Integer.parseInt(obj2), Integer.parseInt(obj), jSONObject2.get("label").toString());
        } catch (Exception unused) {
            return new com.ironsource.sdk.a();
        }
    }

    private com.ironsource.sdk.a b(JSONObject jSONObject) {
        com.ironsource.sdk.a aVar = new com.ironsource.sdk.a();
        try {
            return a(jSONObject);
        } catch (Exception e2) {
            e2.printStackTrace();
            return aVar;
        }
    }

    private boolean d(JSONObject jSONObject) {
        try {
            return jSONObject.getBoolean(a.h.s0);
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.ironsource.sdk.WPAD.a
    public f a(String str) {
        if (str.isEmpty() || !this.f10940a.containsKey(str)) {
            return null;
        }
        return this.f10940a.get(str);
    }

    public void a(com.ironsource.sdk.ISNAdView.b bVar, JSONObject jSONObject, Context context, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.i(f10938b, "loadWithUrl fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        com.ironsource.sdk.a b2 = b(jSONObject);
        if (this.f10940a.containsKey(string)) {
            Logger.i(f10938b, "sendMessageToAd fail - collection already contain adViewId");
            throw new Exception("collection already contain adViewId");
        }
        d dVar = new d(bVar, context, string, b2);
        dVar.e(IronSourceStorageUtils.getNetworkStorageDir(context));
        dVar.b(jSONObject, str, str2);
        if (d(jSONObject)) {
            com.ironsource.environment.thread.b.f9009a.c(new a(dVar, context, string));
        } else {
            this.f10940a.put(string, dVar);
        }
    }

    public void a(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.i(f10938b, "removeAdView fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        if (!this.f10940a.containsKey(string)) {
            Logger.i(f10938b, "removeAdView fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        f fVar = this.f10940a.get(string);
        if (fVar != null) {
            fVar.a(jSONObject, str, str2);
        }
    }

    public void b(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.i(f10938b, "performWebViewAction fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        if (!this.f10940a.containsKey(string)) {
            Logger.i(f10938b, "performWebViewAction fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        f fVar = this.f10940a.get(string);
        String string2 = jSONObject.getString(a.h.v0);
        if (fVar != null) {
            fVar.a(string2, str, str2);
        }
    }

    public String c(JSONObject jSONObject) throws JSONException {
        return (jSONObject == null || !jSONObject.has("adViewId")) ? (jSONObject == null || !jSONObject.has("params")) ? "" : new JSONObject(jSONObject.getString("params")).getString("adViewId") : jSONObject.getString("adViewId");
    }

    public void c(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (string.isEmpty()) {
            Logger.i(f10938b, "removeAdView fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        if (!this.f10940a.containsKey(string)) {
            Logger.i(f10938b, "removeAdView fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        f fVar = this.f10940a.get(string);
        this.f10940a.remove(string);
        if (fVar != null) {
            fVar.a(str, str2);
        }
    }

    public void d(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = new JSONObject(jSONObject.getString("params")).getString("adViewId");
        if (string.isEmpty()) {
            Logger.i(f10938b, "sendMessageToAd fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        if (!this.f10940a.containsKey(string)) {
            Logger.i(f10938b, "sendMessageToAd fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        f fVar = this.f10940a.get(string);
        if (fVar != null) {
            fVar.c(jSONObject, str, str2);
        }
    }
}
