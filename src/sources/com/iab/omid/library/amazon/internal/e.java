package com.iab.omid.library.amazon.internal;

import android.view.View;
import com.iab.omid.library.amazon.adsession.FriendlyObstructionPurpose;

/* loaded from: classes3.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.amazon.weakreference.a f7955a;

    /* renamed from: b, reason: collision with root package name */
    private final String f7956b;

    /* renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f7957c;

    /* renamed from: d, reason: collision with root package name */
    private final String f7958d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f7955a = new com.iab.omid.library.amazon.weakreference.a(view);
        this.f7956b = view.getClass().getCanonicalName();
        this.f7957c = friendlyObstructionPurpose;
        this.f7958d = str;
    }

    public String a() {
        return this.f7958d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f7957c;
    }

    public com.iab.omid.library.amazon.weakreference.a c() {
        return this.f7955a;
    }

    public String d() {
        return this.f7956b;
    }
}
