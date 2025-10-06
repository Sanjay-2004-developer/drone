package com.ironsource.sdk.service;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.environment.n;
import com.ironsource.sdk.utils.IronSourceQaProperties;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class e {

    /* renamed from: b, reason: collision with root package name */
    private static e f11947b;

    /* renamed from: a, reason: collision with root package name */
    private JSONObject f11948a = new JSONObject();

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f11949a;

        a(Context context) {
            this.f11949a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                e.this.a(b.a(this.f11949a));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private e() {
    }

    public static synchronized e d() {
        e eVar;
        synchronized (e.class) {
            if (f11947b == null) {
                f11947b = new e();
            }
            eVar = f11947b;
        }
        return eVar;
    }

    public void a() {
        HashMap hashMap = new HashMap();
        hashMap.put("omidVersion", com.ironsource.sdk.analytics.omid.a.f11005f);
        hashMap.put("omidPartnerVersion", com.ironsource.sdk.analytics.omid.a.f11004e);
        f11947b.a(hashMap);
    }

    public void a(Activity activity) {
        if (activity == null) {
            return;
        }
        a(SDKUtils.encodeString("immersiveMode"), Boolean.valueOf(com.ironsource.services.a.a(activity)));
        a("appOrientation", SDKUtils.translateRequestedOrientation(com.ironsource.services.a.b(activity)));
    }

    public void a(Context context) {
        if (context == null) {
            return;
        }
        try {
            new Thread(new a(context)).start();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(Context context, String str, String str2) {
        a(context);
        if (context instanceof Activity) {
            a((Activity) context);
        }
        b(context);
        b(str2);
        a(str);
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a("applicationKey", SDKUtils.encodeString(str));
    }

    synchronized void a(String str, Object obj) {
        try {
            this.f11948a.put(str, obj);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void a(Map<String, String> map) {
        if (map == null) {
            Log.d("TokenService", "collectDataFromExternalParams params=null");
            return;
        }
        for (String str : map.keySet()) {
            a(str, SDKUtils.encodeString(map.get(str)));
        }
    }

    public void a(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            a(next, jSONObject.opt(next));
        }
    }

    public void b() {
        if (IronSourceQaProperties.isInitialized()) {
            f11947b.a(IronSourceQaProperties.getInstance().getParameters());
        }
    }

    public void b(Context context) {
        if (context == null) {
            return;
        }
        a(b.c(context));
        a(b.b(context));
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a("applicationUserId", SDKUtils.encodeString(str));
    }

    public void b(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            a(n.r1 + next, jSONObject.opt(next));
        }
    }

    public JSONObject c(Context context) {
        c();
        b(context);
        try {
            return new JSONObject(this.f11948a.toString());
        } catch (Exception e2) {
            e2.printStackTrace();
            return new JSONObject();
        }
    }

    public void c() {
        c(SDKUtils.getControllerConfig());
        a(SDKUtils.getInitSDKParams());
        b();
        a();
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            a("chinaCDN", new JSONObject(str).opt("chinaCDN"));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public String d(Context context) {
        try {
            return c.b(c(context).toString());
        } catch (Exception unused) {
            return c.b(new JSONObject().toString());
        }
    }
}
