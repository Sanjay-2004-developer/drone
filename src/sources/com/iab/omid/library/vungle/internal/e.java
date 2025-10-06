package com.iab.omid.library.vungle.internal;

import android.view.View;
import com.iab.omid.library.vungle.adsession.FriendlyObstructionPurpose;

/* loaded from: classes3.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.vungle.weakreference.a f8764a;

    /* renamed from: b, reason: collision with root package name */
    private final String f8765b;

    /* renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f8766c;

    /* renamed from: d, reason: collision with root package name */
    private final String f8767d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f8764a = new com.iab.omid.library.vungle.weakreference.a(view);
        this.f8765b = view.getClass().getCanonicalName();
        this.f8766c = friendlyObstructionPurpose;
        this.f8767d = str;
    }

    public String a() {
        return this.f8767d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f8766c;
    }

    public com.iab.omid.library.vungle.weakreference.a c() {
        return this.f8764a;
    }

    public String d() {
        return this.f8765b;
    }
}
