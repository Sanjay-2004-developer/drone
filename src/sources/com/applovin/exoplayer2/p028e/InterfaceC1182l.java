package com.applovin.exoplayer2.p028e;

import android.net.Uri;
import com.applovin.exoplayer2.p028e.InterfaceC1182l;
import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.e.l */
/* loaded from: classes.dex */
public interface InterfaceC1182l {

    /* renamed from: ux */
    public static final InterfaceC1182l f3704ux = new InterfaceC1182l() { // from class: com.applovin.exoplayer2.e.l$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        /* renamed from: a */
        public /* synthetic */ InterfaceC1133h[] mo3848a(Uri uri, Map map) {
            InterfaceC1133h[] createExtractors;
            createExtractors = createExtractors();
            return createExtractors;
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        public final InterfaceC1133h[] createExtractors() {
            return InterfaceC1182l.CC.m4472ih();
        }
    };

    /* renamed from: a */
    InterfaceC1133h[] mo3848a(Uri uri, Map<String, List<String>> map);

    InterfaceC1133h[] createExtractors();

    /* renamed from: com.applovin.exoplayer2.e.l$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        static {
            InterfaceC1182l interfaceC1182l = InterfaceC1182l.f3704ux;
        }

        /* renamed from: ih */
        public static /* synthetic */ InterfaceC1133h[] m4472ih() {
            return new InterfaceC1133h[0];
        }
    }
}
