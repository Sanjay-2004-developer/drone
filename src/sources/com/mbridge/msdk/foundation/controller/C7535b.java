package com.mbridge.msdk.foundation.controller;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C7534a;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7714ac;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7720ai;
import com.mbridge.msdk.foundation.tools.C7729d;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MBSDKContext.java */
/* renamed from: com.mbridge.msdk.foundation.controller.b */
/* loaded from: classes3.dex */
public class C7535b {

    /* renamed from: a */
    public static final String f20178a = "b";

    /* renamed from: b */
    public static List<String> f20179b = new ArrayList();

    /* renamed from: c */
    public static HashMap<String, String> f20180c = new HashMap<>();

    /* renamed from: d */
    private static C7535b f20181d;

    /* renamed from: e */
    private Context f20182e;

    /* renamed from: f */
    private String f20183f;

    /* renamed from: g */
    private String f20184g;

    /* renamed from: h */
    private String f20185h;

    /* renamed from: j */
    private JSONObject f20187j;

    /* renamed from: k */
    private int f20188k;

    /* renamed from: m */
    private int f20190m;

    /* renamed from: n */
    private WeakReference<Context> f20191n;

    /* renamed from: o */
    private WeakReference<Activity> f20192o;

    /* renamed from: r */
    private String f20195r;

    /* renamed from: i */
    private int f20186i = 0;

    /* renamed from: l */
    private boolean f20189l = false;

    /* renamed from: p */
    private JSONObject f20193p = new JSONObject();

    /* renamed from: q */
    private ConcurrentHashMap<String, String> f20194q = new ConcurrentHashMap<>();

    /* renamed from: s */
    private final C7729d f20196s = new C7729d();

    /* compiled from: MBSDKContext.java */
    /* renamed from: com.mbridge.msdk.foundation.controller.b$a */
    public interface a {
    }

    /* renamed from: a */
    public final void m25223a(String str) {
        try {
            if (this.f20194q != null && !TextUtils.isEmpty(str) && this.f20194q.containsKey(str)) {
                this.f20194q.remove(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public final BitmapDrawable m25217a(String str, int i2) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (TextUtils.isEmpty(str) || (concurrentHashMap = this.f20194q) == null || !concurrentHashMap.containsKey(str) || !C7714ac.m26204a().m26215a("w_m_r_l", true)) {
            return null;
        }
        String str2 = this.f20194q.get(str);
        BitmapDrawable m26310n = C7717af.m26310n(str2);
        C7701q.m26147a(str, i2, TextUtils.isEmpty(str2) ? 2 : 1, TextUtils.isEmpty(str2) ? "get watermark failed" : m26310n != null ? "" : "str to bitmap failed", m26310n == null ? 2 : 1, str2);
        return m26310n;
    }

    /* renamed from: a */
    public final void m25224a(String str, JSONObject jSONObject) {
        if (C7714ac.m26204a().m26215a("w_m_r_l", true)) {
            try {
                if (this.f20193p == null) {
                    this.f20193p = jSONObject;
                } else if (jSONObject != null) {
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        this.f20193p.put(next, jSONObject.get(next));
                    }
                }
                if (this.f20193p.has(MBridgeConstans.EXTRA_KEY_WM)) {
                    if (this.f20194q == null) {
                        this.f20194q = new ConcurrentHashMap<>();
                    }
                    this.f20194q.put(str, this.f20193p.getString(MBridgeConstans.EXTRA_KEY_WM));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final WeakReference<Activity> m25218a() {
        return this.f20192o;
    }

    /* renamed from: a */
    public final void m25225a(WeakReference<Activity> weakReference) {
        this.f20192o = weakReference;
    }

    /* renamed from: a */
    public final void m25219a(int i2) {
        this.f20188k = i2;
    }

    /* renamed from: b */
    public final String m25227b() {
        try {
            Context context = this.f20182e;
            if (context != null) {
                return context.getPackageName();
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public final Context m25231c() {
        WeakReference<Context> weakReference = this.f20191n;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: a */
    public final void m25221a(Context context) {
        if (context instanceof Activity) {
            this.f20191n = new WeakReference<>(context);
        }
    }

    /* renamed from: a */
    public final void m25220a(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            String name = activity.getClass().getName();
            WeakReference<Context> weakReference = this.f20191n;
            if (weakReference != null) {
                Context context = weakReference.get();
                if ((context instanceof Activity) && ((Activity) context).getClass().getName().equals(name)) {
                    this.f20191n.clear();
                }
            }
        } catch (Throwable th) {
            C7712aa.m26198d(f20178a, th.getMessage());
        }
    }

    /* renamed from: b */
    public final void m25230b(String str) {
        Context context;
        try {
            this.f20195r = str;
            if (TextUtils.isEmpty(str) || (context = this.f20182e) == null) {
                return;
            }
            C7720ai.m26315a(context, "applicationIds", str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private C7535b() {
    }

    /* renamed from: d */
    public static synchronized C7535b m25216d() {
        C7535b c7535b;
        synchronized (C7535b.class) {
            if (f20181d == null) {
                f20181d = new C7535b();
            }
            c7535b = f20181d;
        }
        return c7535b;
    }

    /* renamed from: e */
    public final int m25235e() {
        return this.f20190m;
    }

    /* renamed from: b */
    public final void m25228b(int i2) {
        this.f20190m = i2;
    }

    /* renamed from: f */
    public final C7729d m25237f() {
        return this.f20196s;
    }

    /* renamed from: a */
    public final void m25222a(a aVar, final Handler handler) {
        if (this.f20189l) {
            return;
        }
        try {
            if (C7534a.m25199g() && C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                Object m26316b = C7720ai.m26316b(this.f20182e, MBridgeConstans.SP_GA_ID, "");
                Object m26316b2 = C7720ai.m26316b(this.f20182e, MBridgeConstans.SP_GA_ID_LIMIT, 0);
                if (m26316b instanceof String) {
                    String str = (String) m26316b;
                    if (!TextUtils.isEmpty(str)) {
                        C7748w.m26352a(str);
                    } else {
                        C7748w.m26348a();
                    }
                    if (m26316b2 instanceof Integer) {
                        C7748w.m26349a(((Integer) m26316b2).intValue());
                    }
                }
            }
        } catch (Exception e2) {
            C7712aa.m26198d(f20178a, e2.getMessage());
        }
        try {
            JSONObject jSONObject = new JSONObject();
            this.f20187j = jSONObject;
            jSONObject.put("webgl", 0);
        } catch (JSONException e3) {
            C7712aa.m26198d(f20178a, e3.getMessage());
        }
        new Thread(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.b.1
            @Override // java.lang.Runnable
            public final void run() {
                if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                    try {
                        C7748w.m26429d(C7535b.this.f20182e.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled ? 1 : 2);
                    } catch (PackageManager.NameNotFoundException unused) {
                        C7748w.m26429d(0);
                    } catch (Throwable th) {
                        C7712aa.m26198d(C7535b.f20178a, th.getMessage());
                    }
                }
                try {
                    C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
                    if (m24393b == null) {
                        m24393b = C7354f.m24384a().m24392b();
                    }
                    Message obtain = Message.obtain();
                    obtain.obj = m24393b;
                    obtain.what = 9;
                    handler.sendMessage(obtain);
                } catch (Exception e4) {
                    C7712aa.m26198d(C7535b.f20178a, e4.getMessage());
                }
                try {
                    C7748w.m26426c(C7535b.this.f20182e);
                    C7354f.m24385a(C7535b.this.f20182e, C7535b.this.f20183f);
                } catch (Exception e5) {
                    C7712aa.m26198d(C7535b.f20178a, e5.getMessage());
                }
            }
        }).start();
    }

    /* renamed from: g */
    public final Context m25238g() {
        return this.f20182e;
    }

    /* renamed from: b */
    public final void m25229b(Context context) {
        this.f20182e = context;
    }

    /* renamed from: h */
    public final String m25239h() {
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (!TextUtils.isEmpty(this.f20183f)) {
            return this.f20183f;
        }
        Context context = this.f20182e;
        if (context != null) {
            return (String) C7720ai.m26316b(context, "sp_appId", "");
        }
        return "";
    }

    /* renamed from: c */
    public final void m25233c(String str) {
        Context context;
        try {
            this.f20183f = str;
            if (TextUtils.isEmpty(str) || (context = this.f20182e) == null) {
                return;
            }
            C7720ai.m26315a(context, "sp_appId", str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: i */
    public final String m25240i() {
        if (!TextUtils.isEmpty(this.f20185h)) {
            return this.f20185h;
        }
        Context context = this.f20182e;
        if (context != null) {
            return (String) C7720ai.m26316b(context, "sp_wx_appKey", "");
        }
        return null;
    }

    /* renamed from: d */
    public final void m25234d(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f20185h = str;
            Context context = this.f20182e;
            if (context != null) {
                C7720ai.m26315a(context, "sp_wx_appKey", str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: j */
    public final String m25241j() {
        if (!TextUtils.isEmpty(this.f20184g)) {
            return this.f20184g;
        }
        Context context = this.f20182e;
        if (context != null) {
            return (String) C7720ai.m26316b(context, "sp_appKey", "");
        }
        return null;
    }

    /* renamed from: e */
    public final void m25236e(String str) {
        Context context;
        try {
            this.f20184g = str;
            if (TextUtils.isEmpty(str) || (context = this.f20182e) == null) {
                return;
            }
            C7720ai.m26315a(context, "sp_appKey", str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: k */
    public final int m25242k() {
        return this.f20186i;
    }

    /* renamed from: c */
    public final void m25232c(int i2) {
        this.f20186i = i2;
    }

    /* renamed from: l */
    public final JSONObject m25243l() {
        return this.f20187j;
    }

    /* renamed from: a */
    public final void m25226a(JSONObject jSONObject) {
        this.f20187j = jSONObject;
    }
}
