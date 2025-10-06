package com.ironsource.sdk.precache;

import android.os.Handler;
import com.ironsource.environment.thread.C6911b;
import com.ironsource.sdk.fileSystem.C7255d;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.precache.e */
/* loaded from: classes3.dex */
public class C7275e {

    /* renamed from: e */
    private static final int f18534e = 5;

    /* renamed from: f */
    private static C7275e f18535f;

    /* renamed from: a */
    private HandlerC7274d f18536a;

    /* renamed from: b */
    private final JSONObject f18537b;

    /* renamed from: c */
    private Thread f18538c;

    /* renamed from: d */
    private final String f18539d;

    private C7275e(String str, C6911b c6911b, JSONObject jSONObject) {
        this.f18539d = str;
        this.f18536a = new HandlerC7274d(c6911b.m20636a());
        this.f18537b = jSONObject;
        IronSourceStorageUtils.deleteFolder(m23720b());
        IronSourceStorageUtils.makeDir(m23720b());
    }

    /* renamed from: a */
    public static synchronized C7275e m23717a(String str, C6911b c6911b, JSONObject jSONObject) {
        C7275e c7275e;
        synchronized (C7275e.class) {
            if (f18535f == null) {
                f18535f = new C7275e(str, c6911b, jSONObject);
            }
            c7275e = f18535f;
        }
        return c7275e;
    }

    /* renamed from: a */
    private Thread m23718a(C7255d c7255d, String str, int i2, int i3, Handler handler) {
        if (i2 <= 0) {
            i2 = this.f18537b.optInt("connectionTimeout", 5);
        }
        if (i3 <= 0) {
            i3 = this.f18537b.optInt("readTimeout", 5);
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return m23719a(new C7272b(c7255d, str, (int) timeUnit.toMillis(i2), (int) timeUnit.toMillis(i3), m23720b()), handler);
    }

    /* renamed from: a */
    private Thread m23719a(C7272b c7272b, Handler handler) {
        return new Thread(new RunnableC7278h(c7272b, handler));
    }

    /* renamed from: b */
    private String m23720b() {
        return IronSourceStorageUtils.buildAbsolutePathToDirInCache(this.f18539d, C7271a.f18494D);
    }

    /* renamed from: a */
    public String m23721a() {
        return this.f18539d;
    }

    /* renamed from: a */
    public void m23722a(C7255d c7255d, String str) {
        int optInt = this.f18537b.optInt("connectionTimeout", 5);
        int optInt2 = this.f18537b.optInt("readTimeout", 5);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Thread m23719a = m23719a(new C7272b(c7255d, str, (int) timeUnit.toMillis(optInt), (int) timeUnit.toMillis(optInt2), m23720b()), this.f18536a);
        this.f18538c = m23719a;
        m23719a.start();
    }

    /* renamed from: a */
    public void m23723a(C7255d c7255d, String str, int i2, int i3) {
        m23718a(c7255d, str, i2, i3, this.f18536a).start();
    }

    /* renamed from: a */
    public void m23724a(InterfaceC7277g interfaceC7277g) {
        this.f18536a.m23716a(interfaceC7277g);
    }

    /* renamed from: b */
    public void m23725b(C7255d c7255d, String str, int i2, int i3, Handler handler) {
        m23718a(c7255d, str, i2, i3, handler).start();
    }

    /* renamed from: c */
    public boolean m23726c() {
        Thread thread = this.f18538c;
        return thread != null && thread.isAlive();
    }

    /* renamed from: d */
    public synchronized void m23727d() {
        f18535f = null;
        HandlerC7274d handlerC7274d = this.f18536a;
        if (handlerC7274d != null) {
            handlerC7274d.m23715a();
            this.f18536a = null;
        }
    }
}
