package com.mbridge.msdk.e.a;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: Cache.java */
/* loaded from: classes3.dex */
public interface a {
    C0257a a(String str);

    void a();

    void a(String str, C0257a c0257a);

    void a(String str, boolean z);

    /* compiled from: Cache.java */
    /* renamed from: com.mbridge.msdk.e.a.a$a, reason: collision with other inner class name */
    public static class C0257a {

        /* renamed from: a, reason: collision with root package name */
        public byte[] f13037a;

        /* renamed from: b, reason: collision with root package name */
        public String f13038b;

        /* renamed from: c, reason: collision with root package name */
        public long f13039c;

        /* renamed from: d, reason: collision with root package name */
        public long f13040d;

        /* renamed from: e, reason: collision with root package name */
        public long f13041e;

        /* renamed from: f, reason: collision with root package name */
        public long f13042f;

        /* renamed from: g, reason: collision with root package name */
        public Map<String, String> f13043g = Collections.emptyMap();

        /* renamed from: h, reason: collision with root package name */
        public List<g> f13044h;

        final boolean a(long j2) {
            return this.f13041e < j2;
        }
    }
}
