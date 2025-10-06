package com.iab.omid.library.vungle.internal;

import android.view.View;
import com.iab.omid.library.vungle.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.vungle.weakreference.C6829a;

/* renamed from: com.iab.omid.library.vungle.internal.e */
/* loaded from: classes3.dex */
public class C6798e {

    /* renamed from: a */
    private final C6829a f14456a;

    /* renamed from: b */
    private final String f14457b;

    /* renamed from: c */
    private final FriendlyObstructionPurpose f14458c;

    /* renamed from: d */
    private final String f14459d;

    public C6798e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f14456a = new C6829a(view);
        this.f14457b = view.getClass().getCanonicalName();
        this.f14458c = friendlyObstructionPurpose;
        this.f14459d = str;
    }

    /* renamed from: a */
    public String m20329a() {
        return this.f14459d;
    }

    /* renamed from: b */
    public FriendlyObstructionPurpose m20330b() {
        return this.f14458c;
    }

    /* renamed from: c */
    public C6829a m20331c() {
        return this.f14456a;
    }

    /* renamed from: d */
    public String m20332d() {
        return this.f14457b;
    }
}
