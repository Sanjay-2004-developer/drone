package com.iab.omid.library.mmadbridge.internal;

import android.view.View;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.weakreference.C6783a;

/* renamed from: com.iab.omid.library.mmadbridge.internal.e */
/* loaded from: classes3.dex */
public class C6752e {

    /* renamed from: a */
    private final C6783a f14331a;

    /* renamed from: b */
    private final String f14332b;

    /* renamed from: c */
    private final FriendlyObstructionPurpose f14333c;

    /* renamed from: d */
    private final String f14334d;

    public C6752e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f14331a = new C6783a(view);
        this.f14332b = view.getClass().getCanonicalName();
        this.f14333c = friendlyObstructionPurpose;
        this.f14334d = str;
    }

    /* renamed from: a */
    public String m20094a() {
        return this.f14334d;
    }

    /* renamed from: b */
    public FriendlyObstructionPurpose m20095b() {
        return this.f14333c;
    }

    /* renamed from: c */
    public C6783a m20096c() {
        return this.f14331a;
    }

    /* renamed from: d */
    public String m20097d() {
        return this.f14332b;
    }
}
