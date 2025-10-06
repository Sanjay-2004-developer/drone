package com.ironsource.sdk.service;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.environment.C6905n;
import com.ironsource.sdk.analytics.omid.C7195a;
import com.ironsource.sdk.utils.IronSourceQaProperties;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.services.C7300a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.service.e */
/* loaded from: classes3.dex */
public class C7289e {

    /* renamed from: b */
    private static C7289e f18560b;

    /* renamed from: a */
    private JSONObject f18561a = new JSONObject();

    /* renamed from: com.ironsource.sdk.service.e$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f18562a;

        a(Context context) {
            this.f18562a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C7289e.this.m23788a(C7286b.m23753a(this.f18562a));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private C7289e() {
    }

    /* renamed from: d */
    public static synchronized C7289e m23780d() {
        C7289e c7289e;
        synchronized (C7289e.class) {
            if (f18560b == null) {
                f18560b = new C7289e();
            }
            c7289e = f18560b;
        }
        return c7289e;
    }

    /* renamed from: a */
    public void m23781a() {
        HashMap hashMap = new HashMap();
        hashMap.put("omidVersion", C7195a.f17334f);
        hashMap.put("omidPartnerVersion", C7195a.f17333e);
        f18560b.m23787a(hashMap);
    }

    /* renamed from: a */
    public void m23782a(Activity activity) {
        if (activity == null) {
            return;
        }
        m23786a(SDKUtils.encodeString("immersiveMode"), Boolean.valueOf(C7300a.m23899a(activity)));
        m23786a("appOrientation", SDKUtils.translateRequestedOrientation(C7300a.m23901b(activity)));
    }

    /* renamed from: a */
    public void m23783a(Context context) {
        if (context == null) {
            return;
        }
        try {
            new Thread(new a(context)).start();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m23784a(Context context, String str, String str2) {
        m23783a(context);
        if (context instanceof Activity) {
            m23782a((Activity) context);
        }
        m23790b(context);
        m23791b(str2);
        m23785a(str);
    }

    /* renamed from: a */
    public void m23785a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m23786a("applicationKey", SDKUtils.encodeString(str));
    }

    /* renamed from: a */
    synchronized void m23786a(String str, Object obj) {
        try {
            this.f18561a.put(str, obj);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m23787a(Map<String, String> map) {
        if (map == null) {
            Log.d("TokenService", "collectDataFromExternalParams params=null");
            return;
        }
        for (String str : map.keySet()) {
            m23786a(str, SDKUtils.encodeString(map.get(str)));
        }
    }

    /* renamed from: a */
    public void m23788a(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            m23786a(next, jSONObject.opt(next));
        }
    }

    /* renamed from: b */
    public void m23789b() {
        if (IronSourceQaProperties.isInitialized()) {
            f18560b.m23787a(IronSourceQaProperties.getInstance().getParameters());
        }
    }

    /* renamed from: b */
    public void m23790b(Context context) {
        if (context == null) {
            return;
        }
        m23788a(C7286b.m23761c(context));
        m23788a(C7286b.m23758b(context));
    }

    /* renamed from: b */
    public void m23791b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m23786a("applicationUserId", SDKUtils.encodeString(str));
    }

    /* renamed from: b */
    public void m23792b(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            m23786a(C6905n.f14865r1 + next, jSONObject.opt(next));
        }
    }

    /* renamed from: c */
    public JSONObject m23793c(Context context) {
        m23794c();
        m23790b(context);
        try {
            return new JSONObject(this.f18561a.toString());
        } catch (Exception e2) {
            e2.printStackTrace();
            return new JSONObject();
        }
    }

    /* renamed from: c */
    public void m23794c() {
        m23795c(SDKUtils.getControllerConfig());
        m23787a(SDKUtils.getInitSDKParams());
        m23789b();
        m23781a();
    }

    /* renamed from: c */
    public void m23795c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            m23786a("chinaCDN", new JSONObject(str).opt("chinaCDN"));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: d */
    public String m23796d(Context context) {
        try {
            return C7287c.m23770b(m23793c(context).toString());
        } catch (Exception unused) {
            return C7287c.m23770b(new JSONObject().toString());
        }
    }
}
