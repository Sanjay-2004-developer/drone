package com.mbridge.msdk.foundation.same.net.a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.b.e;
import com.mbridge.msdk.foundation.tools.aa;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.chromium.net.CronetEngine;

/* compiled from: CronetEngineManager.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private CronetEngine f13778a;

    /* renamed from: b, reason: collision with root package name */
    private CronetEngine.Builder f13779b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList<String> f13780c;

    /* renamed from: d, reason: collision with root package name */
    private final ExecutorService f13781d;

    private a() {
        this.f13780c = new ArrayList<>();
        this.f13781d = Executors.newCachedThreadPool();
        if (this.f13779b == null) {
            this.f13779b = d();
        }
        this.f13778a = this.f13779b.build();
    }

    /* compiled from: CronetEngineManager.java */
    /* renamed from: com.mbridge.msdk.foundation.same.net.a.a$a, reason: collision with other inner class name */
    private static final class C0267a {

        /* renamed from: a, reason: collision with root package name */
        private static final a f13782a = new a();
    }

    public static a a() {
        return C0267a.f13782a;
    }

    public final CronetEngine b() {
        if (com.mbridge.msdk.foundation.controller.b.d().g() == null) {
            return null;
        }
        CronetEngine cronetEngine = this.f13778a;
        if (cronetEngine != null) {
            return cronetEngine;
        }
        if (this.f13779b == null) {
            this.f13779b = d();
        }
        CronetEngine build = this.f13779b.build();
        this.f13778a = build;
        return build;
    }

    private CronetEngine.Builder d() {
        if (this.f13779b == null) {
            this.f13779b = new CronetEngine.Builder(com.mbridge.msdk.foundation.controller.b.d().g());
            this.f13779b.setStoragePath(e.b(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_OTHER)).enableHttpCache(2, 5242880L).enableHttp2(true).enableQuic(true);
        }
        return this.f13779b;
    }

    public final void a(String str) {
        try {
            if (TextUtils.isEmpty(str) || this.f13780c.contains(str)) {
                return;
            }
            this.f13780c.add(str);
            if (this.f13779b == null) {
                this.f13779b = d();
            }
            CronetEngine.Builder builder = this.f13779b;
            if (builder != null) {
                builder.addQuicHint(str, 443, 443);
            }
        } catch (Throwable th) {
            aa.d("CronetEngineManager", th.getMessage());
        }
    }

    public final ExecutorService c() {
        return this.f13781d;
    }
}
