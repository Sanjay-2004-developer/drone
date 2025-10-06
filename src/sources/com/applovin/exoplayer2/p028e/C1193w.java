package com.applovin.exoplayer2.p028e;

import com.ironsource.sdk.constants.C7198a;

/* renamed from: com.applovin.exoplayer2.e.w */
/* loaded from: classes.dex */
public final class C1193w {

    /* renamed from: uT */
    public static final C1193w f3737uT = new C1193w(0, 0);

    /* renamed from: rJ */
    public final long f3738rJ;

    /* renamed from: uc */
    public final long f3739uc;

    public C1193w(long j2, long j3) {
        this.f3738rJ = j2;
        this.f3739uc = j3;
    }

    public String toString() {
        return "[timeUs=" + this.f3738rJ + ", position=" + this.f3739uc + C7198a.i.f17669e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1193w c1193w = (C1193w) obj;
        return this.f3738rJ == c1193w.f3738rJ && this.f3739uc == c1193w.f3739uc;
    }

    public int hashCode() {
        return (((int) this.f3738rJ) * 31) + ((int) this.f3739uc);
    }
}
