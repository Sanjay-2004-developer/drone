package com.mbridge.msdk.foundation.controller;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.e;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.foundation.tools.w;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MBSDKContext.java */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static final String f13360a = "b";

    /* renamed from: b, reason: collision with root package name */
    public static List<String> f13361b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public static HashMap<String, String> f13362c = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    private static b f13363d;

    /* renamed from: e, reason: collision with root package name */
    private Context f13364e;

    /* renamed from: f, reason: collision with root package name */
    private String f13365f;

    /* renamed from: g, reason: collision with root package name */
    private String f13366g;

    /* renamed from: h, reason: collision with root package name */
    private String f13367h;

    /* renamed from: j, reason: collision with root package name */
    private JSONObject f13369j;

    /* renamed from: k, reason: collision with root package name */
    private int f13370k;

    /* renamed from: m, reason: collision with root package name */
    private int f13372m;

    /* renamed from: n, reason: collision with root package name */
    private WeakReference<Context> f13373n;

    /* renamed from: o, reason: collision with root package name */
    private WeakReference<Activity> f13374o;

    /* renamed from: r, reason: collision with root package name */
    private String f13377r;

    /* renamed from: i, reason: collision with root package name */
    private int f13368i = 0;

    /* renamed from: l, reason: collision with root package name */
    private boolean f13371l = false;

    /* renamed from: p, reason: collision with root package name */
    private JSONObject f13375p = new JSONObject();

    /* renamed from: q, reason: collision with root package name */
    private ConcurrentHashMap<String, String> f13376q = new ConcurrentHashMap<>();

    /* renamed from: s, reason: collision with root package name */
    private final com.mbridge.msdk.foundation.tools.d f13378s = new com.mbridge.msdk.foundation.tools.d();

    /* compiled from: MBSDKContext.java */
    public interface a {
    }

    public final void a(String str) {
        try {
            if (this.f13376q != null && !TextUtils.isEmpty(str) && this.f13376q.containsKey(str)) {
                this.f13376q.remove(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final BitmapDrawable a(String str, int i2) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (TextUtils.isEmpty(str) || (concurrentHashMap = this.f13376q) == null || !concurrentHashMap.containsKey(str) || !ac.a().a("w_m_r_l", true)) {
            return null;
        }
        String str2 = this.f13376q.get(str);
        BitmapDrawable n2 = af.n(str2);
        q.a(str, i2, TextUtils.isEmpty(str2) ? 2 : 1, TextUtils.isEmpty(str2) ? "get watermark failed" : n2 != null ? "" : "str to bitmap failed", n2 == null ? 2 : 1, str2);
        return n2;
    }

    public final void a(String str, JSONObject jSONObject) {
        if (ac.a().a("w_m_r_l", true)) {
            try {
                if (this.f13375p == null) {
                    this.f13375p = jSONObject;
                } else if (jSONObject != null) {
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        this.f13375p.put(next, jSONObject.get(next));
                    }
                }
                if (this.f13375p.has(MBridgeConstans.EXTRA_KEY_WM)) {
                    if (this.f13376q == null) {
                        this.f13376q = new ConcurrentHashMap<>();
                    }
                    this.f13376q.put(str, this.f13375p.getString(MBridgeConstans.EXTRA_KEY_WM));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final WeakReference<Activity> a() {
        return this.f13374o;
    }

    public final void a(WeakReference<Activity> weakReference) {
        this.f13374o = weakReference;
    }

    public final void a(int i2) {
        this.f13370k = i2;
    }

    public final String b() {
        try {
            Context context = this.f13364e;
            if (context != null) {
                return context.getPackageName();
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public final Context c() {
        WeakReference<Context> weakReference = this.f13373n;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final void a(Context context) {
        if (context instanceof Activity) {
            this.f13373n = new WeakReference<>(context);
        }
    }

    public final void a(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            String name = activity.getClass().getName();
            WeakReference<Context> weakReference = this.f13373n;
            if (weakReference != null) {
                Context context = weakReference.get();
                if ((context instanceof Activity) && ((Activity) context).getClass().getName().equals(name)) {
                    this.f13373n.clear();
                }
            }
        } catch (Throwable th) {
            aa.d(f13360a, th.getMessage());
        }
    }

    public final void b(String str) {
        Context context;
        try {
            this.f13377r = str;
            if (TextUtils.isEmpty(str) || (context = this.f13364e) == null) {
                return;
            }
            ai.a(context, "applicationIds", str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private b() {
    }

    public static synchronized b d() {
        b bVar;
        synchronized (b.class) {
            if (f13363d == null) {
                f13363d = new b();
            }
            bVar = f13363d;
        }
        return bVar;
    }

    public final int e() {
        return this.f13372m;
    }

    public final void b(int i2) {
        this.f13372m = i2;
    }

    public final com.mbridge.msdk.foundation.tools.d f() {
        return this.f13378s;
    }

    public final void a(a aVar, final Handler handler) {
        if (this.f13371l) {
            return;
        }
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.g() && com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                Object b2 = ai.b(this.f13364e, MBridgeConstans.SP_GA_ID, "");
                Object b3 = ai.b(this.f13364e, MBridgeConstans.SP_GA_ID_LIMIT, 0);
                if (b2 instanceof String) {
                    String str = (String) b2;
                    if (!TextUtils.isEmpty(str)) {
                        w.a(str);
                    } else {
                        w.a();
                    }
                    if (b3 instanceof Integer) {
                        w.a(((Integer) b3).intValue());
                    }
                }
            }
        } catch (Exception e2) {
            aa.d(f13360a, e2.getMessage());
        }
        try {
            JSONObject jSONObject = new JSONObject();
            this.f13369j = jSONObject;
            jSONObject.put("webgl", 0);
        } catch (JSONException e3) {
            aa.d(f13360a, e3.getMessage());
        }
        new Thread(new Runnable() { // from class: com.mbridge.msdk.foundation.controller.b.1
            @Override // java.lang.Runnable
            public final void run() {
                if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                    try {
                        w.d(b.this.f13364e.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled ? 1 : 2);
                    } catch (PackageManager.NameNotFoundException unused) {
                        w.d(0);
                    } catch (Throwable th) {
                        aa.d(b.f13360a, th.getMessage());
                    }
                }
                try {
                    e b4 = f.a().b(b.d().h());
                    if (b4 == null) {
                        b4 = f.a().b();
                    }
                    Message obtain = Message.obtain();
                    obtain.obj = b4;
                    obtain.what = 9;
                    handler.sendMessage(obtain);
                } catch (Exception e4) {
                    aa.d(b.f13360a, e4.getMessage());
                }
                try {
                    w.c(b.this.f13364e);
                    f.a(b.this.f13364e, b.this.f13365f);
                } catch (Exception e5) {
                    aa.d(b.f13360a, e5.getMessage());
                }
            }
        }).start();
    }

    public final Context g() {
        return this.f13364e;
    }

    public final void b(Context context) {
        this.f13364e = context;
    }

    public final String h() {
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (!TextUtils.isEmpty(this.f13365f)) {
            return this.f13365f;
        }
        Context context = this.f13364e;
        if (context != null) {
            return (String) ai.b(context, "sp_appId", "");
        }
        return "";
    }

    public final void c(String str) {
        Context context;
        try {
            this.f13365f = str;
            if (TextUtils.isEmpty(str) || (context = this.f13364e) == null) {
                return;
            }
            ai.a(context, "sp_appId", str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final String i() {
        if (!TextUtils.isEmpty(this.f13367h)) {
            return this.f13367h;
        }
        Context context = this.f13364e;
        if (context != null) {
            return (String) ai.b(context, "sp_wx_appKey", "");
        }
        return null;
    }

    public final void d(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f13367h = str;
            Context context = this.f13364e;
            if (context != null) {
                ai.a(context, "sp_wx_appKey", str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final String j() {
        if (!TextUtils.isEmpty(this.f13366g)) {
            return this.f13366g;
        }
        Context context = this.f13364e;
        if (context != null) {
            return (String) ai.b(context, "sp_appKey", "");
        }
        return null;
    }

    public final void e(String str) {
        Context context;
        try {
            this.f13366g = str;
            if (TextUtils.isEmpty(str) || (context = this.f13364e) == null) {
                return;
            }
            ai.a(context, "sp_appKey", str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final int k() {
        return this.f13368i;
    }

    public final void c(int i2) {
        this.f13368i = i2;
    }

    public final JSONObject l() {
        return this.f13369j;
    }

    public final void a(JSONObject jSONObject) {
        this.f13369j = jSONObject;
    }
}
