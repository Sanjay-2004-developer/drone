package com.applovin.exoplayer2.p027d;

import com.applovin.exoplayer2.p024c.InterfaceC0940b;
import com.applovin.exoplayer2.p027d.InterfaceC1070g;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;

/* renamed from: com.applovin.exoplayer2.d.f */
/* loaded from: classes.dex */
public interface InterfaceC1069f {
    /* renamed from: A */
    boolean mo3668A(String str);

    /* renamed from: P */
    int mo3669P();

    /* renamed from: a */
    void mo3670a(InterfaceC1070g.a aVar);

    /* renamed from: b */
    void mo3672b(InterfaceC1070g.a aVar);

    /* renamed from: hs */
    boolean mo3676hs();

    /* renamed from: ht */
    a mo3677ht();

    /* renamed from: hu */
    UUID mo3678hu();

    /* renamed from: hv */
    InterfaceC0940b mo3679hv();

    /* renamed from: hw */
    Map<String, String> mo3680hw();

    /* renamed from: com.applovin.exoplayer2.d.f$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean $default$hs(InterfaceC1069f _this) {
            return false;
        }

        /* renamed from: a */
        public static void m3743a(InterfaceC1069f interfaceC1069f, InterfaceC1069f interfaceC1069f2) {
            if (interfaceC1069f == interfaceC1069f2) {
                return;
            }
            if (interfaceC1069f2 != null) {
                interfaceC1069f2.mo3670a(null);
            }
            if (interfaceC1069f != null) {
                interfaceC1069f.mo3672b(null);
            }
        }
    }

    /* renamed from: com.applovin.exoplayer2.d.f$a */
    public static class a extends IOException {
        public final int errorCode;

        public a(Throwable th, int i2) {
            super(th);
            this.errorCode = i2;
        }
    }
}
