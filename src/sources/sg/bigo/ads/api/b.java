package sg.bigo.ads.api;

import java.util.Map;
import java.util.UUID;
import sg.bigo.ads.api.b;
import sg.bigo.ads.api.core.d;
import sg.bigo.ads.api.core.h;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public abstract class b<T extends b> {

    /* renamed from: a, reason: collision with root package name */
    public final String f18256a;

    /* renamed from: b, reason: collision with root package name */
    public final String f18257b;

    /* renamed from: c, reason: collision with root package name */
    public int f18258c;

    /* renamed from: d, reason: collision with root package name */
    public int f18259d;

    /* renamed from: e, reason: collision with root package name */
    public int f18260e;

    /* renamed from: f, reason: collision with root package name */
    public long f18261f;

    /* renamed from: g, reason: collision with root package name */
    public final a f18262g = new a(0);

    public static class a implements h {

        /* renamed from: a, reason: collision with root package name */
        public String f18263a;

        /* renamed from: b, reason: collision with root package name */
        public final String f18264b;

        /* renamed from: c, reason: collision with root package name */
        String f18265c;

        /* renamed from: d, reason: collision with root package name */
        String f18266d;

        /* renamed from: e, reason: collision with root package name */
        String f18267e;

        /* renamed from: f, reason: collision with root package name */
        public long f18268f;

        /* renamed from: g, reason: collision with root package name */
        int f18269g;

        /* renamed from: h, reason: collision with root package name */
        String f18270h;

        /* renamed from: i, reason: collision with root package name */
        int f18271i;

        /* renamed from: j, reason: collision with root package name */
        long f18272j;

        /* renamed from: k, reason: collision with root package name */
        public long f18273k;

        /* renamed from: l, reason: collision with root package name */
        public long f18274l;

        /* renamed from: m, reason: collision with root package name */
        public long f18275m;

        private a() {
            this.f18264b = UUID.randomUUID().toString();
            this.f18263a = "";
            this.f18265c = "";
            this.f18266d = "";
            this.f18267e = "";
            this.f18269g = 0;
            this.f18271i = 0;
            this.f18270h = "";
        }

        /* synthetic */ a(byte b2) {
            this();
        }

        @Override // sg.bigo.ads.api.core.h
        public final String a() {
            return this.f18264b;
        }

        @Override // sg.bigo.ads.api.core.h
        public final String b() {
            return this.f18265c;
        }

        @Override // sg.bigo.ads.api.core.h
        public final String c() {
            return this.f18266d;
        }

        @Override // sg.bigo.ads.api.core.h
        public final String d() {
            return this.f18267e;
        }

        @Override // sg.bigo.ads.api.core.h
        public final String e() {
            return this.f18263a;
        }

        @Override // sg.bigo.ads.api.core.h
        public final int f() {
            return this.f18269g;
        }

        @Override // sg.bigo.ads.api.core.h
        public final String g() {
            return this.f18270h;
        }

        @Override // sg.bigo.ads.api.core.h
        public final int h() {
            return this.f18271i;
        }

        @Override // sg.bigo.ads.api.core.h
        public final long i() {
            return this.f18268f;
        }

        @Override // sg.bigo.ads.api.core.h
        public final long j() {
            return this.f18272j;
        }

        @Override // sg.bigo.ads.api.core.h
        public final long k() {
            return this.f18273k;
        }

        @Override // sg.bigo.ads.api.core.h
        public final long l() {
            return this.f18274l;
        }

        @Override // sg.bigo.ads.api.core.h
        public final long m() {
            return this.f18275m;
        }
    }

    public b(String str, String str2) {
        this.f18256a = str;
        this.f18257b = str2;
    }

    public T a() {
        return null;
    }

    public final void a(int i2) {
        a aVar = this.f18262g;
        aVar.f18271i = i2;
        aVar.f18272j = System.currentTimeMillis();
    }

    public final void a(String str) {
        this.f18262g.f18263a = str;
    }

    public final void a(String str, String str2, String str3) {
        a aVar = this.f18262g;
        aVar.f18265c = str;
        aVar.f18266d = str2;
        aVar.f18267e = str3;
    }

    public d b() {
        if (q.a((CharSequence) this.f18256a)) {
            return new d(1001, 10001, "Ad slot id cannot be null.");
        }
        return null;
    }

    public final void b(int i2) {
        this.f18262g.f18269g = i2;
    }

    public final void b(String str) {
        a aVar = this.f18262g;
        if (aVar != null) {
            aVar.f18270h = str;
        }
    }

    public abstract int c();

    public Map<String, Object> d() {
        return null;
    }

    public final void e() {
        this.f18262g.f18274l = System.currentTimeMillis();
    }
}
