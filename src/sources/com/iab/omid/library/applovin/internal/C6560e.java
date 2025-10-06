package com.iab.omid.library.applovin.internal;

import android.view.View;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.applovin.weakreference.C6591a;

/* renamed from: com.iab.omid.library.applovin.internal.e */
/* loaded from: classes3.dex */
public class C6560e {

    /* renamed from: a */
    private final C6591a f13773a;

    /* renamed from: b */
    private final String f13774b;

    /* renamed from: c */
    private final FriendlyObstructionPurpose f13775c;

    /* renamed from: d */
    private final String f13776d;

    public C6560e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f13773a = new C6591a(view);
        this.f13774b = view.getClass().getCanonicalName();
        this.f13775c = friendlyObstructionPurpose;
        this.f13776d = str;
    }

    /* renamed from: a */
    public String m19276a() {
        return this.f13776d;
    }

    /* renamed from: b */
    public FriendlyObstructionPurpose m19277b() {
        return this.f13775c;
    }

    /* renamed from: c */
    public C6591a m19278c() {
        return this.f13773a;
    }

    /* renamed from: d */
    public String m19279d() {
        return this.f13774b;
    }
}
