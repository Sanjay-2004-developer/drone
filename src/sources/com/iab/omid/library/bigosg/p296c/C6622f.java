package com.iab.omid.library.bigosg.p296c;

import com.iab.omid.library.bigosg.p293a.C6595b;
import com.iab.omid.library.bigosg.p293a.C6597d;
import com.iab.omid.library.bigosg.p293a.C6598e;
import com.iab.omid.library.bigosg.p293a.InterfaceC6596c;
import com.iab.omid.library.bigosg.p294b.C6615l;
import com.iab.omid.library.bigosg.p296c.C6618b;
import com.iab.omid.library.bigosg.p301h.C6637a;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: com.iab.omid.library.bigosg.c.f */
/* loaded from: classes3.dex */
public final class C6622f implements InterfaceC6596c, C6618b.a {

    /* renamed from: c */
    private static C6622f f13970c;

    /* renamed from: a */
    public float f13971a = 0.0f;

    /* renamed from: b */
    public C6597d f13972b;

    /* renamed from: d */
    private final C6598e f13973d;

    /* renamed from: e */
    private final C6595b f13974e;

    /* renamed from: f */
    private C6617a f13975f;

    private C6622f(C6598e c6598e, C6595b c6595b) {
        this.f13973d = c6598e;
        this.f13974e = c6595b;
    }

    /* renamed from: a */
    public static C6622f m19502a() {
        if (f13970c == null) {
            f13970c = new C6622f(new C6598e(), new C6595b());
        }
        return f13970c;
    }

    @Override // com.iab.omid.library.bigosg.p293a.InterfaceC6596c
    /* renamed from: a */
    public final void mo19448a(float f2) {
        this.f13971a = f2;
        if (this.f13975f == null) {
            this.f13975f = C6617a.m19483a();
        }
        Iterator it = Collections.unmodifiableCollection(this.f13975f.f13952b).iterator();
        while (it.hasNext()) {
            ((C6615l) it.next()).f13935c.m19530a(f2);
        }
    }

    @Override // com.iab.omid.library.bigosg.p296c.C6618b.a
    /* renamed from: a */
    public final void mo19491a(boolean z) {
        C6637a.m19539a();
        if (z) {
            C6637a.m19543b();
        } else {
            C6637a.m19545c();
        }
    }

    /* renamed from: b */
    public final void m19503b() {
        C6618b.m19486a().f13958e = this;
        C6618b.m19486a().m19489b();
        if (C6618b.m19486a().m19490c()) {
            C6637a.m19539a();
            C6637a.m19543b();
        }
        this.f13972b.m19451a();
    }
}
