package com.mbridge.msdk.foundation.same.net.p345a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.p340b.C7614e;
import com.mbridge.msdk.foundation.same.p340b.EnumC7612c;
import com.mbridge.msdk.foundation.tools.C7712aa;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.chromium.net.CronetEngine;

/* compiled from: CronetEngineManager.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.a.a */
/* loaded from: classes3.dex */
public final class C7633a {

    /* renamed from: a */
    private CronetEngine f20641a;

    /* renamed from: b */
    private CronetEngine.Builder f20642b;

    /* renamed from: c */
    private final ArrayList<String> f20643c;

    /* renamed from: d */
    private final ExecutorService f20644d;

    private C7633a() {
        this.f20643c = new ArrayList<>();
        this.f20644d = Executors.newCachedThreadPool();
        if (this.f20642b == null) {
            this.f20642b = m25771d();
        }
        this.f20641a = this.f20642b.build();
    }

    /* compiled from: CronetEngineManager.java */
    /* renamed from: com.mbridge.msdk.foundation.same.net.a.a$a */
    private static final class a {

        /* renamed from: a */
        private static final C7633a f20645a = new C7633a();
    }

    /* renamed from: a */
    public static C7633a m25770a() {
        return a.f20645a;
    }

    /* renamed from: b */
    public final CronetEngine m25773b() {
        if (C7535b.m25216d().m25238g() == null) {
            return null;
        }
        CronetEngine cronetEngine = this.f20641a;
        if (cronetEngine != null) {
            return cronetEngine;
        }
        if (this.f20642b == null) {
            this.f20642b = m25771d();
        }
        CronetEngine build = this.f20642b.build();
        this.f20641a = build;
        return build;
    }

    /* renamed from: d */
    private CronetEngine.Builder m25771d() {
        if (this.f20642b == null) {
            this.f20642b = new CronetEngine.Builder(C7535b.m25216d().m25238g());
            this.f20642b.setStoragePath(C7614e.m25687b(EnumC7612c.MBRIDGE_OTHER)).enableHttpCache(2, 5242880L).enableHttp2(true).enableQuic(true);
        }
        return this.f20642b;
    }

    /* renamed from: a */
    public final void m25772a(String str) {
        try {
            if (TextUtils.isEmpty(str) || this.f20643c.contains(str)) {
                return;
            }
            this.f20643c.add(str);
            if (this.f20642b == null) {
                this.f20642b = m25771d();
            }
            CronetEngine.Builder builder = this.f20642b;
            if (builder != null) {
                builder.addQuicHint(str, 443, 443);
            }
        } catch (Throwable th) {
            C7712aa.m26198d("CronetEngineManager", th.getMessage());
        }
    }

    /* renamed from: c */
    public final ExecutorService m25774c() {
        return this.f20644d;
    }
}
