package com.applovin.impl.mediation.debugger.p088ui.p090b.p091a;

import android.content.Context;
import android.text.SpannedString;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c;
import com.applovin.impl.privacy.C1645a;

/* renamed from: com.applovin.impl.mediation.debugger.ui.b.a.b */
/* loaded from: classes.dex */
public class C1615b extends C1621c {

    /* renamed from: E */
    private final Context f5599E;
    private final C1645a.a arW;
    private final boolean arX;

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c
    public boolean isEnabled() {
        return false;
    }

    public C1615b(C1645a.a aVar, boolean z, Context context) {
        super(C1621c.b.RIGHT_DETAIL);
        this.arW = aVar;
        this.f5599E = context;
        this.asv = new SpannedString(aVar.getName());
        this.arX = z;
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c
    /* renamed from: wG */
    public SpannedString mo7943wG() {
        return new SpannedString(this.arW.m8253C(this.f5599E));
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c
    /* renamed from: wH */
    public boolean mo7944wH() {
        Boolean m8252B = this.arW.m8252B(this.f5599E);
        if (m8252B != null) {
            return m8252B.equals(Boolean.valueOf(this.arX));
        }
        return false;
    }
}
