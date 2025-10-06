package sg.bigo.ads.api;

import java.util.Map;
import java.util.UUID;
import sg.bigo.ads.api.AbstractC9003b;
import sg.bigo.ads.api.core.C9008d;
import sg.bigo.ads.api.core.InterfaceC9012h;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.api.b */
/* loaded from: classes4.dex */
public abstract class AbstractC9003b<T extends AbstractC9003b> {

    /* renamed from: a */
    public final String f26027a;

    /* renamed from: b */
    public final String f26028b;

    /* renamed from: c */
    public int f26029c;

    /* renamed from: d */
    public int f26030d;

    /* renamed from: e */
    public int f26031e;

    /* renamed from: f */
    public long f26032f;

    /* renamed from: g */
    public final a f26033g = new a(0);

    /* renamed from: sg.bigo.ads.api.b$a */
    public static class a implements InterfaceC9012h {

        /* renamed from: a */
        public String f26034a;

        /* renamed from: b */
        public final String f26035b;

        /* renamed from: c */
        String f26036c;

        /* renamed from: d */
        String f26037d;

        /* renamed from: e */
        String f26038e;

        /* renamed from: f */
        public long f26039f;

        /* renamed from: g */
        int f26040g;

        /* renamed from: h */
        String f26041h;

        /* renamed from: i */
        int f26042i;

        /* renamed from: j */
        long f26043j;

        /* renamed from: k */
        public long f26044k;

        /* renamed from: l */
        public long f26045l;

        /* renamed from: m */
        public long f26046m;

        private a() {
            this.f26035b = UUID.randomUUID().toString();
            this.f26034a = "";
            this.f26036c = "";
            this.f26037d = "";
            this.f26038e = "";
            this.f26040g = 0;
            this.f26042i = 0;
            this.f26041h = "";
        }

        /* synthetic */ a(byte b2) {
            this();
        }

        @Override // sg.bigo.ads.api.core.InterfaceC9012h
        /* renamed from: a */
        public final String mo30043a() {
            return this.f26035b;
        }

        @Override // sg.bigo.ads.api.core.InterfaceC9012h
        /* renamed from: b */
        public final String mo30044b() {
            return this.f26036c;
        }

        @Override // sg.bigo.ads.api.core.InterfaceC9012h
        /* renamed from: c */
        public final String mo30045c() {
            return this.f26037d;
        }

        @Override // sg.bigo.ads.api.core.InterfaceC9012h
        /* renamed from: d */
        public final String mo30046d() {
            return this.f26038e;
        }

        @Override // sg.bigo.ads.api.core.InterfaceC9012h
        /* renamed from: e */
        public final String mo30047e() {
            return this.f26034a;
        }

        @Override // sg.bigo.ads.api.core.InterfaceC9012h
        /* renamed from: f */
        public final int mo30048f() {
            return this.f26040g;
        }

        @Override // sg.bigo.ads.api.core.InterfaceC9012h
        /* renamed from: g */
        public final String mo30049g() {
            return this.f26041h;
        }

        @Override // sg.bigo.ads.api.core.InterfaceC9012h
        /* renamed from: h */
        public final int mo30050h() {
            return this.f26042i;
        }

        @Override // sg.bigo.ads.api.core.InterfaceC9012h
        /* renamed from: i */
        public final long mo30051i() {
            return this.f26039f;
        }

        @Override // sg.bigo.ads.api.core.InterfaceC9012h
        /* renamed from: j */
        public final long mo30052j() {
            return this.f26043j;
        }

        @Override // sg.bigo.ads.api.core.InterfaceC9012h
        /* renamed from: k */
        public final long mo30053k() {
            return this.f26044k;
        }

        @Override // sg.bigo.ads.api.core.InterfaceC9012h
        /* renamed from: l */
        public final long mo30054l() {
            return this.f26045l;
        }

        @Override // sg.bigo.ads.api.core.InterfaceC9012h
        /* renamed from: m */
        public final long mo30055m() {
            return this.f26046m;
        }
    }

    public AbstractC9003b(String str, String str2) {
        this.f26027a = str;
        this.f26028b = str2;
    }

    /* renamed from: a */
    public T mo29967a() {
        return null;
    }

    /* renamed from: a */
    public final void m30037a(int i2) {
        a aVar = this.f26033g;
        aVar.f26042i = i2;
        aVar.f26043j = System.currentTimeMillis();
    }

    /* renamed from: a */
    public final void m30038a(String str) {
        this.f26033g.f26034a = str;
    }

    /* renamed from: a */
    public final void m30039a(String str, String str2, String str3) {
        a aVar = this.f26033g;
        aVar.f26036c = str;
        aVar.f26037d = str2;
        aVar.f26038e = str3;
    }

    /* renamed from: b */
    public C9008d mo29968b() {
        if (C9132q.m30789a((CharSequence) this.f26027a)) {
            return new C9008d(1001, 10001, "Ad slot id cannot be null.");
        }
        return null;
    }

    /* renamed from: b */
    public final void m30040b(int i2) {
        this.f26033g.f26040g = i2;
    }

    /* renamed from: b */
    public final void m30041b(String str) {
        a aVar = this.f26033g;
        if (aVar != null) {
            aVar.f26041h = str;
        }
    }

    /* renamed from: c */
    public abstract int mo29969c();

    /* renamed from: d */
    public Map<String, Object> mo29970d() {
        return null;
    }

    /* renamed from: e */
    public final void m30042e() {
        this.f26033g.f26045l = System.currentTimeMillis();
    }
}
