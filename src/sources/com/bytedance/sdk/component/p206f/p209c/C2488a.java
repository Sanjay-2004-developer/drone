package com.bytedance.sdk.component.p206f.p209c;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Address;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import com.bytedance.sdk.component.p206f.C2481a;
import com.bytedance.sdk.component.p206f.C2483b;
import com.bytedance.sdk.component.p206f.p207a.AbstractC2482a;
import com.bytedance.sdk.component.p206f.p208b.AbstractC2486c;
import com.bytedance.sdk.component.p206f.p208b.C2485b;
import com.bytedance.sdk.component.p206f.p210d.C2497c;
import com.bytedance.sdk.component.p206f.p210d.C2500f;
import com.bytedance.sdk.component.p211g.p212a.C2502a;
import com.bytedance.sdk.component.utils.C2533q;
import com.bytedance.sdk.component.utils.HandlerC2540x;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: AppConfig.java */
/* renamed from: com.bytedance.sdk.component.f.c.a */
/* loaded from: classes2.dex */
public class C2488a implements HandlerC2540x.a {

    /* renamed from: h */
    private static boolean f8573h;

    /* renamed from: i */
    private static ThreadPoolExecutor f8574i;

    /* renamed from: b */
    private final boolean f8576b;

    /* renamed from: k */
    private final Context f8583k;

    /* renamed from: m */
    private C2481a f8585m;

    /* renamed from: n */
    private int f8586n;

    /* renamed from: c */
    private volatile boolean f8577c = false;

    /* renamed from: d */
    private boolean f8578d = true;

    /* renamed from: e */
    private boolean f8579e = false;

    /* renamed from: f */
    private long f8580f = 0;

    /* renamed from: g */
    private long f8581g = 0;

    /* renamed from: j */
    private AtomicBoolean f8582j = new AtomicBoolean(false);

    /* renamed from: l */
    private volatile boolean f8584l = false;

    /* renamed from: a */
    final HandlerC2540x f8575a = C2502a.m13358a().m13362a(this, "tt-net");

    public C2488a(Context context, int i2) {
        this.f8583k = context;
        this.f8576b = C2533q.m13517a(context);
        this.f8586n = i2;
    }

    /* renamed from: a */
    public void m13285a() {
        m13286a(false);
    }

    /* renamed from: a */
    public synchronized void m13286a(boolean z) {
        if (this.f8576b) {
            m13281d(z);
        } else if (this.f8580f <= 0) {
            try {
                m13282g().execute(new Runnable() { // from class: com.bytedance.sdk.component.f.c.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C2488a.this.m13287b();
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    public static void m13280b(boolean z) {
        f8573h = z;
    }

    /* renamed from: a */
    public static void m13271a(Context context, int i2) {
        C2488a m13335a;
        if (f8573h && (m13335a = C2494g.m13334a().m13335a(i2, context)) != null) {
            if (C2533q.m13517a(context)) {
                m13335a.m13286a(true);
            } else {
                m13335a.m13285a();
            }
        }
    }

    /* renamed from: b */
    synchronized void m13287b() {
        if (System.currentTimeMillis() - this.f8580f > 3600000) {
            this.f8580f = System.currentTimeMillis();
            try {
                if (C2494g.m13334a().m13336a(this.f8586n).m13332h() != null) {
                    C2494g.m13334a().m13336a(this.f8586n).m13332h().m13305b();
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: d */
    private void m13281d(boolean z) {
        if (this.f8579e) {
            return;
        }
        if (this.f8578d) {
            this.f8578d = false;
            this.f8580f = 0L;
            this.f8581g = 0L;
        }
        long j2 = z ? 360000L : 43200000L;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f8580f > j2) {
            if (currentTimeMillis - this.f8581g > 120000 || !this.f8584l) {
                m13289c();
            }
        }
    }

    /* renamed from: c */
    public boolean m13289c() {
        C2497c.m13342b("TNCManager", "doRefresh: updating state " + this.f8582j.get());
        m13282g().execute(new Runnable() { // from class: com.bytedance.sdk.component.f.c.a.2
            @Override // java.lang.Runnable
            public void run() {
                boolean m13351a = C2500f.m13351a(C2488a.this.f8583k);
                if (m13351a) {
                    C2488a.this.f8581g = System.currentTimeMillis();
                    if (!C2488a.this.f8582j.compareAndSet(false, true)) {
                        C2497c.m13342b("TNCManager", "doRefresh, already running");
                    } else {
                        C2488a.this.m13288c(m13351a);
                    }
                }
            }
        });
        return true;
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC2540x.a
    /* renamed from: a */
    public void mo10470a(Message message) {
        int i2 = message.what;
        if (i2 == 101) {
            this.f8579e = false;
            this.f8580f = System.currentTimeMillis();
            C2497c.m13342b("TNCManager", "doRefresh, succ");
            if (this.f8578d) {
                m13285a();
            }
            this.f8582j.set(false);
            return;
        }
        if (i2 != 102) {
            return;
        }
        this.f8579e = false;
        if (this.f8578d) {
            m13285a();
        }
        C2497c.m13342b("TNCManager", "doRefresh, error");
        this.f8582j.set(false);
    }

    /* renamed from: d */
    public synchronized void m13290d() {
        if (this.f8584l) {
            return;
        }
        this.f8584l = true;
        long j2 = this.f8583k.getSharedPreferences("ss_app_config", 0).getLong("last_refresh_time", 0L);
        long currentTimeMillis = System.currentTimeMillis();
        if (j2 > currentTimeMillis) {
            j2 = currentTimeMillis;
        }
        this.f8580f = j2;
        try {
            if (C2494g.m13334a().m13336a(this.f8586n).m13332h() != null) {
                C2494g.m13334a().m13336a(this.f8586n).m13332h().m13303a();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: e */
    public void m13291e() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        try {
            if (this.f8576b) {
                m13290d();
            } else {
                m13287b();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    void m13288c(boolean z) {
        C2497c.m13342b("TNCManager", "doRefresh, actual request");
        m13290d();
        this.f8579e = true;
        if (!z) {
            this.f8575a.sendEmptyMessage(102);
            return;
        }
        try {
            m13283h();
        } catch (Exception unused) {
            this.f8582j.set(false);
        }
    }

    /* renamed from: f */
    public String[] m13292f() {
        String[] mo13301f = C2494g.m13334a().m13336a(this.f8586n).m13328d() != null ? C2494g.m13334a().m13336a(this.f8586n).m13328d().mo13301f() : null;
        return (mo13301f == null || mo13301f.length <= 0) ? new String[0] : mo13301f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m13276a(Object obj) throws Exception {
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
            SharedPreferences.Editor edit = this.f8583k.getSharedPreferences("ss_app_config", 0).edit();
            edit.putLong("last_refresh_time", System.currentTimeMillis());
            edit.apply();
        }
        if (C2494g.m13334a().m13336a(this.f8586n).m13332h() == null) {
            return true;
        }
        C2494g.m13334a().m13336a(this.f8586n).m13332h().m13304a(jSONObject2);
        return true;
    }

    /* renamed from: h */
    private boolean m13283h() {
        String[] m13292f = m13292f();
        if (m13292f != null && m13292f.length != 0) {
            m13270a(0);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13270a(final int i2) {
        String[] m13292f = m13292f();
        if (m13292f == null || m13292f.length <= i2) {
            m13278b(102);
            return;
        }
        String str = m13292f[i2];
        if (TextUtils.isEmpty(str)) {
            m13278b(102);
            return;
        }
        try {
            String m13269a = m13269a(str);
            if (TextUtils.isEmpty(m13269a)) {
                m13278b(102);
                return;
            }
            C2485b m13207c = m13284i().m13207c();
            m13207c.m13248a(m13269a);
            m13272a(m13207c);
            m13207c.m13244a(new AbstractC2482a() { // from class: com.bytedance.sdk.component.f.c.a.3
                @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
                /* renamed from: a */
                public void mo13211a(AbstractC2486c abstractC2486c, C2483b c2483b) {
                    JSONObject jSONObject;
                    if (c2483b == null || !c2483b.m13229f()) {
                        C2488a.this.m13270a(i2 + 1);
                        return;
                    }
                    String str2 = null;
                    try {
                        jSONObject = new JSONObject(c2483b.m13227d());
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    if (jSONObject == null) {
                        C2488a.this.m13270a(i2 + 1);
                        return;
                    }
                    try {
                        str2 = jSONObject.getString("message");
                    } catch (Exception unused2) {
                    }
                    if (!"success".equals(str2)) {
                        C2488a.this.m13270a(i2 + 1);
                        return;
                    }
                    try {
                        if (C2488a.this.m13276a(jSONObject)) {
                            C2488a.this.m13278b(101);
                        } else {
                            C2488a.this.m13270a(i2 + 1);
                        }
                    } catch (Exception unused3) {
                    }
                }

                @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
                /* renamed from: a */
                public void mo13212a(AbstractC2486c abstractC2486c, IOException iOException) {
                    C2488a.this.m13270a(i2 + 1);
                }
            });
        } catch (Throwable th) {
            C2497c.m13342b("AppConfig", "try app config exception: " + th);
        }
    }

    /* renamed from: i */
    private C2481a m13284i() {
        if (this.f8585m == null) {
            this.f8585m = new C2481a.a().m13216a(10L, TimeUnit.SECONDS).m13219b(10L, TimeUnit.SECONDS).m13220c(10L, TimeUnit.SECONDS).m13218a();
        }
        return this.f8585m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m13278b(int i2) {
        HandlerC2540x handlerC2540x = this.f8575a;
        if (handlerC2540x != null) {
            handlerC2540x.sendEmptyMessage(i2);
        }
    }

    /* renamed from: a */
    private String m13269a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return DtbConstants.HTTPS + str + "/get_domains/v4/";
    }

    /* renamed from: a */
    private void m13272a(C2485b c2485b) {
        if (c2485b == null) {
            return;
        }
        Address mo13294a = C2494g.m13334a().m13336a(this.f8586n).m13328d() != null ? C2494g.m13334a().m13336a(this.f8586n).m13328d().mo13294a(this.f8583k) : null;
        if (mo13294a != null && mo13294a.hasLatitude() && mo13294a.hasLongitude()) {
            c2485b.m13245a("latitude", mo13294a.getLatitude() + "");
            c2485b.m13245a("longitude", mo13294a.getLongitude() + "");
            String locality = mo13294a.getLocality();
            if (!TextUtils.isEmpty(locality)) {
                c2485b.m13245a("city", Uri.encode(locality));
            }
        }
        if (this.f8577c) {
            c2485b.m13245a("force", "1");
        }
        try {
            c2485b.m13245a("abi", Build.SUPPORTED_ABIS[0]);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (C2494g.m13334a().m13336a(this.f8586n).m13328d() != null) {
            c2485b.m13245a("aid", C2494g.m13334a().m13336a(this.f8586n).m13328d().mo13293a() + "");
            c2485b.m13245a("device_platform", C2494g.m13334a().m13336a(this.f8586n).m13328d().mo13298c());
            c2485b.m13245a("channel", C2494g.m13334a().m13336a(this.f8586n).m13328d().mo13297b());
            c2485b.m13245a("version_code", C2494g.m13334a().m13336a(this.f8586n).m13328d().mo13299d() + "");
            c2485b.m13245a("custom_info_1", C2494g.m13334a().m13336a(this.f8586n).m13328d().mo13300e());
        }
    }

    /* renamed from: g */
    public static ThreadPoolExecutor m13282g() {
        if (f8574i == null) {
            synchronized (C2488a.class) {
                if (f8574i == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                    f8574i = threadPoolExecutor;
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f8574i;
    }

    /* renamed from: a */
    public static void m13274a(ThreadPoolExecutor threadPoolExecutor) {
        f8574i = threadPoolExecutor;
    }
}
