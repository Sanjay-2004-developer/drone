package com.bytedance.sdk.component.f.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Address;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import com.bytedance.sdk.component.f.a;
import com.bytedance.sdk.component.utils.q;
import com.bytedance.sdk.component.utils.x;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: AppConfig.java */
/* loaded from: classes2.dex */
public class a implements x.a {

    /* renamed from: h, reason: collision with root package name */
    private static boolean f3875h;

    /* renamed from: i, reason: collision with root package name */
    private static ThreadPoolExecutor f3876i;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f3878b;

    /* renamed from: k, reason: collision with root package name */
    private final Context f3885k;

    /* renamed from: m, reason: collision with root package name */
    private com.bytedance.sdk.component.f.a f3887m;

    /* renamed from: n, reason: collision with root package name */
    private int f3888n;

    /* renamed from: c, reason: collision with root package name */
    private volatile boolean f3879c = false;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3880d = true;

    /* renamed from: e, reason: collision with root package name */
    private boolean f3881e = false;

    /* renamed from: f, reason: collision with root package name */
    private long f3882f = 0;

    /* renamed from: g, reason: collision with root package name */
    private long f3883g = 0;

    /* renamed from: j, reason: collision with root package name */
    private AtomicBoolean f3884j = new AtomicBoolean(false);

    /* renamed from: l, reason: collision with root package name */
    private volatile boolean f3886l = false;

    /* renamed from: a, reason: collision with root package name */
    final x f3877a = com.bytedance.sdk.component.g.a.a.a().a(this, "tt-net");

    public a(Context context, int i2) {
        this.f3885k = context;
        this.f3878b = q.a(context);
        this.f3888n = i2;
    }

    public void a() {
        a(false);
    }

    public synchronized void a(boolean z) {
        if (this.f3878b) {
            d(z);
        } else if (this.f3882f <= 0) {
            try {
                g().execute(new Runnable() { // from class: com.bytedance.sdk.component.f.c.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.b();
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    public static void b(boolean z) {
        f3875h = z;
    }

    public static void a(Context context, int i2) {
        a a2;
        if (f3875h && (a2 = g.a().a(i2, context)) != null) {
            if (q.a(context)) {
                a2.a(true);
            } else {
                a2.a();
            }
        }
    }

    synchronized void b() {
        if (System.currentTimeMillis() - this.f3882f > 3600000) {
            this.f3882f = System.currentTimeMillis();
            try {
                if (g.a().a(this.f3888n).h() != null) {
                    g.a().a(this.f3888n).h().b();
                }
            } catch (Exception unused) {
            }
        }
    }

    private void d(boolean z) {
        if (this.f3881e) {
            return;
        }
        if (this.f3880d) {
            this.f3880d = false;
            this.f3882f = 0L;
            this.f3883g = 0L;
        }
        long j2 = z ? 360000L : 43200000L;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f3882f > j2) {
            if (currentTimeMillis - this.f3883g > 120000 || !this.f3886l) {
                c();
            }
        }
    }

    public boolean c() {
        com.bytedance.sdk.component.f.d.c.b("TNCManager", "doRefresh: updating state " + this.f3884j.get());
        g().execute(new Runnable() { // from class: com.bytedance.sdk.component.f.c.a.2
            @Override // java.lang.Runnable
            public void run() {
                boolean a2 = com.bytedance.sdk.component.f.d.f.a(a.this.f3885k);
                if (a2) {
                    a.this.f3883g = System.currentTimeMillis();
                    if (!a.this.f3884j.compareAndSet(false, true)) {
                        com.bytedance.sdk.component.f.d.c.b("TNCManager", "doRefresh, already running");
                    } else {
                        a.this.c(a2);
                    }
                }
            }
        });
        return true;
    }

    @Override // com.bytedance.sdk.component.utils.x.a
    public void a(Message message) {
        int i2 = message.what;
        if (i2 == 101) {
            this.f3881e = false;
            this.f3882f = System.currentTimeMillis();
            com.bytedance.sdk.component.f.d.c.b("TNCManager", "doRefresh, succ");
            if (this.f3880d) {
                a();
            }
            this.f3884j.set(false);
            return;
        }
        if (i2 != 102) {
            return;
        }
        this.f3881e = false;
        if (this.f3880d) {
            a();
        }
        com.bytedance.sdk.component.f.d.c.b("TNCManager", "doRefresh, error");
        this.f3884j.set(false);
    }

    public synchronized void d() {
        if (this.f3886l) {
            return;
        }
        this.f3886l = true;
        long j2 = this.f3885k.getSharedPreferences("ss_app_config", 0).getLong("last_refresh_time", 0L);
        long currentTimeMillis = System.currentTimeMillis();
        if (j2 > currentTimeMillis) {
            j2 = currentTimeMillis;
        }
        this.f3882f = j2;
        try {
            if (g.a().a(this.f3888n).h() != null) {
                g.a().a(this.f3888n).h().a();
            }
        } catch (Exception unused) {
        }
    }

    public void e() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        try {
            if (this.f3878b) {
                d();
            } else {
                b();
            }
        } catch (Throwable unused) {
        }
    }

    void c(boolean z) {
        com.bytedance.sdk.component.f.d.c.b("TNCManager", "doRefresh, actual request");
        d();
        this.f3881e = true;
        if (!z) {
            this.f3877a.sendEmptyMessage(102);
            return;
        }
        try {
            h();
        } catch (Exception unused) {
            this.f3884j.set(false);
        }
    }

    public String[] f() {
        String[] f2 = g.a().a(this.f3888n).d() != null ? g.a().a(this.f3888n).d().f() : null;
        return (f2 == null || f2.length <= 0) ? new String[0] : f2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(Object obj) throws Exception {
        JSONObject jSONObject;
        if (obj instanceof String) {
            String str = (String) obj;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            jSONObject = new JSONObject(str);
            if (!"success".equals(jSONObject.getString("message"))) {
                return false;
            }
        } else {
            jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        }
        if (jSONObject == null) {
            return false;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        synchronized (this) {
            SharedPreferences.Editor edit = this.f3885k.getSharedPreferences("ss_app_config", 0).edit();
            edit.putLong("last_refresh_time", System.currentTimeMillis());
            edit.apply();
        }
        if (g.a().a(this.f3888n).h() == null) {
            return true;
        }
        g.a().a(this.f3888n).h().a(jSONObject2);
        return true;
    }

    private boolean h() {
        String[] f2 = f();
        if (f2 != null && f2.length != 0) {
            a(0);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final int i2) {
        String[] f2 = f();
        if (f2 == null || f2.length <= i2) {
            b(102);
            return;
        }
        String str = f2[i2];
        if (TextUtils.isEmpty(str)) {
            b(102);
            return;
        }
        try {
            String a2 = a(str);
            if (TextUtils.isEmpty(a2)) {
                b(102);
                return;
            }
            com.bytedance.sdk.component.f.b.b c2 = i().c();
            c2.a(a2);
            a(c2);
            c2.a(new com.bytedance.sdk.component.f.a.a() { // from class: com.bytedance.sdk.component.f.c.a.3
                @Override // com.bytedance.sdk.component.f.a.a
                public void a(com.bytedance.sdk.component.f.b.c cVar, com.bytedance.sdk.component.f.b bVar) {
                    JSONObject jSONObject;
                    if (bVar == null || !bVar.f()) {
                        a.this.a(i2 + 1);
                        return;
                    }
                    String str2 = null;
                    try {
                        jSONObject = new JSONObject(bVar.d());
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    if (jSONObject == null) {
                        a.this.a(i2 + 1);
                        return;
                    }
                    try {
                        str2 = jSONObject.getString("message");
                    } catch (Exception unused2) {
                    }
                    if (!"success".equals(str2)) {
                        a.this.a(i2 + 1);
                        return;
                    }
                    try {
                        if (a.this.a(jSONObject)) {
                            a.this.b(101);
                        } else {
                            a.this.a(i2 + 1);
                        }
                    } catch (Exception unused3) {
                    }
                }

                @Override // com.bytedance.sdk.component.f.a.a
                public void a(com.bytedance.sdk.component.f.b.c cVar, IOException iOException) {
                    a.this.a(i2 + 1);
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.f.d.c.b("AppConfig", "try app config exception: " + th);
        }
    }

    private com.bytedance.sdk.component.f.a i() {
        if (this.f3887m == null) {
            this.f3887m = new a.C0124a().a(10L, TimeUnit.SECONDS).b(10L, TimeUnit.SECONDS).c(10L, TimeUnit.SECONDS).a();
        }
        return this.f3887m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2) {
        x xVar = this.f3877a;
        if (xVar != null) {
            xVar.sendEmptyMessage(i2);
        }
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return DtbConstants.HTTPS + str + "/get_domains/v4/";
    }

    private void a(com.bytedance.sdk.component.f.b.b bVar) {
        if (bVar == null) {
            return;
        }
        Address a2 = g.a().a(this.f3888n).d() != null ? g.a().a(this.f3888n).d().a(this.f3885k) : null;
        if (a2 != null && a2.hasLatitude() && a2.hasLongitude()) {
            bVar.a("latitude", a2.getLatitude() + "");
            bVar.a("longitude", a2.getLongitude() + "");
            String locality = a2.getLocality();
            if (!TextUtils.isEmpty(locality)) {
                bVar.a("city", Uri.encode(locality));
            }
        }
        if (this.f3879c) {
            bVar.a("force", "1");
        }
        try {
            bVar.a("abi", Build.SUPPORTED_ABIS[0]);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (g.a().a(this.f3888n).d() != null) {
            bVar.a("aid", g.a().a(this.f3888n).d().a() + "");
            bVar.a("device_platform", g.a().a(this.f3888n).d().c());
            bVar.a("channel", g.a().a(this.f3888n).d().b());
            bVar.a("version_code", g.a().a(this.f3888n).d().d() + "");
            bVar.a("custom_info_1", g.a().a(this.f3888n).d().e());
        }
    }

    public static ThreadPoolExecutor g() {
        if (f3876i == null) {
            synchronized (a.class) {
                if (f3876i == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                    f3876i = threadPoolExecutor;
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f3876i;
    }

    public static void a(ThreadPoolExecutor threadPoolExecutor) {
        f3876i = threadPoolExecutor;
    }
}
