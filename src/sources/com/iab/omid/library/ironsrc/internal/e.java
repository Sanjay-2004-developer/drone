package com.iab.omid.library.ironsrc.internal;

import android.view.View;
import com.iab.omid.library.ironsrc.adsession.FriendlyObstructionPurpose;

/* loaded from: classes3.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.ironsrc.weakreference.a f8514a;

    /* renamed from: b, reason: collision with root package name */
    private final String f8515b;

    /* renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f8516c;

    /* renamed from: d, reason: collision with root package name */
    private final String f8517d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f8514a = new com.iab.omid.library.ironsrc.weakreference.a(view);
        this.f8515b = view.getClass().getCanonicalName();
        this.f8516c = friendlyObstructionPurpose;
        this.f8517d = str;
    }

    public String a() {
        return this.f8517d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f8516c;
    }

    public com.iab.omid.library.ironsrc.weakreference.a c() {
        return this.f8514a;
    }

    public String d() {
        return this.f8515b;
    }
}
