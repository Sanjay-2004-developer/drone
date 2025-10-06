package com.applovin.impl.sdk.p100a;

import android.view.View;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;

/* renamed from: com.applovin.impl.sdk.a.d */
/* loaded from: classes.dex */
public class C1682d {

    /* renamed from: VG */
    private final View f5608VG;
    private final FriendlyObstructionPurpose aIC;
    private final String aID;

    public C1682d(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f5608VG = view;
        this.aIC = friendlyObstructionPurpose;
        this.aID = str;
    }

    /* renamed from: IQ */
    public View m8441IQ() {
        return this.f5608VG;
    }

    /* renamed from: IR */
    public FriendlyObstructionPurpose m8442IR() {
        return this.aIC;
    }

    /* renamed from: IS */
    public String m8443IS() {
        return this.aID;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1682d c1682d = (C1682d) obj;
        View view = this.f5608VG;
        if (view == null ? c1682d.f5608VG != null : !view.equals(c1682d.f5608VG)) {
            return false;
        }
        if (this.aIC != c1682d.aIC) {
            return false;
        }
        String str = this.aID;
        String str2 = c1682d.aID;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        View view = this.f5608VG;
        int hashCode = (view != null ? view.hashCode() : 0) * 31;
        FriendlyObstructionPurpose friendlyObstructionPurpose = this.aIC;
        int hashCode2 = (hashCode + (friendlyObstructionPurpose != null ? friendlyObstructionPurpose.hashCode() : 0)) * 31;
        String str = this.aID;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }
}
