package sg.bigo.ads.api.core;

import sg.bigo.ads.api.AbstractC9003b;
import sg.bigo.ads.api.p454a.InterfaceC8999i;
import sg.bigo.ads.common.InterfaceC9053e;

/* renamed from: sg.bigo.ads.api.core.g */
/* loaded from: classes4.dex */
public final class C9011g {

    /* renamed from: a */
    public final InterfaceC9007c f26070a;

    /* renamed from: b */
    public final InterfaceC8999i f26071b;

    /* renamed from: c */
    public final AbstractC9003b f26072c;

    /* renamed from: d */
    public InterfaceC9053e f26073d;

    /* renamed from: sg.bigo.ads.api.core.g$a */
    public static class a {

        /* renamed from: a */
        public InterfaceC9053e f26074a;

        /* renamed from: b */
        private final InterfaceC9007c f26075b;

        /* renamed from: c */
        private final InterfaceC8999i f26076c;

        /* renamed from: d */
        private final AbstractC9003b f26077d;

        public a(InterfaceC9007c interfaceC9007c, InterfaceC8999i interfaceC8999i, AbstractC9003b abstractC9003b) {
            this.f26075b = interfaceC9007c;
            this.f26076c = interfaceC8999i;
            this.f26077d = abstractC9003b;
        }

        /* renamed from: a */
        public final C9011g m30157a() {
            C9011g c9011g = new C9011g(this.f26075b, this.f26076c, this.f26077d, (byte) 0);
            c9011g.f26073d = this.f26074a;
            return c9011g;
        }
    }

    private C9011g(InterfaceC9007c interfaceC9007c, InterfaceC8999i interfaceC8999i, AbstractC9003b abstractC9003b) {
        this.f26070a = interfaceC9007c;
        this.f26071b = interfaceC8999i;
        this.f26072c = abstractC9003b;
    }

    /* synthetic */ C9011g(InterfaceC9007c interfaceC9007c, InterfaceC8999i interfaceC8999i, AbstractC9003b abstractC9003b, byte b2) {
        this(interfaceC9007c, interfaceC8999i, abstractC9003b);
    }

    /* renamed from: a */
    public final C9011g m30156a(InterfaceC9007c interfaceC9007c) {
        C9011g c9011g = new C9011g(interfaceC9007c, this.f26071b, this.f26072c);
        c9011g.f26073d = this.f26073d;
        return c9011g;
    }
}
