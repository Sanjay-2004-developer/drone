package com.iab.omid.library.bigosg.c;

import com.iab.omid.library.bigosg.b.l;
import com.iab.omid.library.bigosg.c.b;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class f implements com.iab.omid.library.bigosg.a.c, b.a {

    /* renamed from: c, reason: collision with root package name */
    private static f f8278c;

    /* renamed from: a, reason: collision with root package name */
    public float f8279a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    public com.iab.omid.library.bigosg.a.d f8280b;

    /* renamed from: d, reason: collision with root package name */
    private final com.iab.omid.library.bigosg.a.e f8281d;

    /* renamed from: e, reason: collision with root package name */
    private final com.iab.omid.library.bigosg.a.b f8282e;

    /* renamed from: f, reason: collision with root package name */
    private a f8283f;

    private f(com.iab.omid.library.bigosg.a.e eVar, com.iab.omid.library.bigosg.a.b bVar) {
        this.f8281d = eVar;
        this.f8282e = bVar;
    }

    public static f a() {
        if (f8278c == null) {
            f8278c = new f(new com.iab.omid.library.bigosg.a.e(), new com.iab.omid.library.bigosg.a.b());
        }
        return f8278c;
    }

    @Override // com.iab.omid.library.bigosg.a.c
    public final void a(float f2) {
        this.f8279a = f2;
        if (this.f8283f == null) {
            this.f8283f = a.a();
        }
        Iterator it = Collections.unmodifiableCollection(this.f8283f.f8260b).iterator();
        while (it.hasNext()) {
            ((l) it.next()).f8243c.a(f2);
        }
    }

    @Override // com.iab.omid.library.bigosg.c.b.a
    public final void a(boolean z) {
        com.iab.omid.library.bigosg.h.a.a();
        if (z) {
            com.iab.omid.library.bigosg.h.a.b();
        } else {
            com.iab.omid.library.bigosg.h.a.c();
        }
    }

    public final void b() {
        b.a().f8266e = this;
        b.a().b();
        if (b.a().c()) {
            com.iab.omid.library.bigosg.h.a.a();
            com.iab.omid.library.bigosg.h.a.b();
        }
        this.f8280b.a();
    }
}
