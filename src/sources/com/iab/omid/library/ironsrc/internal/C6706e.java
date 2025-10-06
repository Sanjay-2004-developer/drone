package com.iab.omid.library.ironsrc.internal;

import android.view.View;
import com.iab.omid.library.ironsrc.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.ironsrc.weakreference.C6737a;

/* renamed from: com.iab.omid.library.ironsrc.internal.e */
/* loaded from: classes3.dex */
public class C6706e {

    /* renamed from: a */
    private final C6737a f14206a;

    /* renamed from: b */
    private final String f14207b;

    /* renamed from: c */
    private final FriendlyObstructionPurpose f14208c;

    /* renamed from: d */
    private final String f14209d;

    public C6706e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f14206a = new C6737a(view);
        this.f14207b = view.getClass().getCanonicalName();
        this.f14208c = friendlyObstructionPurpose;
        this.f14209d = str;
    }

    /* renamed from: a */
    public String m19859a() {
        return this.f14209d;
    }

    /* renamed from: b */
    public FriendlyObstructionPurpose m19860b() {
        return this.f14208c;
    }

    /* renamed from: c */
    public C6737a m19861c() {
        return this.f14206a;
    }

    /* renamed from: d */
    public String m19862d() {
        return this.f14207b;
    }
}
