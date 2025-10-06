package com.applovin.impl.mediation.debugger.ui.b.a;

import android.content.Context;
import android.text.SpannedString;
import com.applovin.impl.mediation.debugger.ui.d.c;
import com.applovin.impl.privacy.a;

/* loaded from: classes.dex */
public class b extends c {
    private final Context E;
    private final a.C0078a arW;
    private final boolean arX;

    @Override // com.applovin.impl.mediation.debugger.ui.d.c
    public boolean isEnabled() {
        return false;
    }

    public b(a.C0078a c0078a, boolean z, Context context) {
        super(c.b.RIGHT_DETAIL);
        this.arW = c0078a;
        this.E = context;
        this.asv = new SpannedString(c0078a.getName());
        this.arX = z;
    }

    @Override // com.applovin.impl.mediation.debugger.ui.d.c
    public SpannedString wG() {
        return new SpannedString(this.arW.C(this.E));
    }

    @Override // com.applovin.impl.mediation.debugger.ui.d.c
    public boolean wH() {
        Boolean B = this.arW.B(this.E);
        if (B != null) {
            return B.equals(Boolean.valueOf(this.arX));
        }
        return false;
    }
}
