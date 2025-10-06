package sg.bigo.ads.common.p461d.p463b;

import sg.bigo.ads.common.p461d.C9039a;

/* renamed from: sg.bigo.ads.common.d.b.a */
/* loaded from: classes4.dex */
public class C9042a {

    /* renamed from: a */
    String f26213a;

    /* renamed from: b */
    C9039a f26214b;

    /* renamed from: c */
    RunnableC9045d f26215c;

    /* renamed from: d */
    float f26216d;

    /* renamed from: e */
    int f26217e;

    /* renamed from: f */
    String f26218f;

    public C9042a(C9039a c9039a) {
        this.f26214b = c9039a;
        this.f26213a = c9039a.f26169a;
    }

    /* renamed from: a */
    protected final void m30323a(long j2) {
        this.f26214b.f26176h = j2;
    }

    /* renamed from: b */
    protected final void m30324b(long j2) {
        this.f26214b.f26174f = j2;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != C9042a.class) {
            return false;
        }
        C9042a c9042a = (C9042a) obj;
        return this.f26213a.equals(c9042a.f26213a) && this.f26214b.f26172d.equals(c9042a.f26214b.f26172d) && this.f26214b.f26171c.equals(c9042a.f26214b.f26171c);
    }

    public String toString() {
        return this.f26214b.toString();
    }
}
