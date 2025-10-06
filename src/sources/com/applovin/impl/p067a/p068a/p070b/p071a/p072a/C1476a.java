package com.applovin.impl.p067a.p068a.p070b.p071a.p072a;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c;
import com.applovin.impl.p067a.p068a.p069a.C1474a;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1798g;
import com.applovin.sdk.C1872R;

/* renamed from: com.applovin.impl.a.a.b.a.a.a */
/* loaded from: classes.dex */
public class C1476a extends C1621c {

    /* renamed from: E */
    private final Context f5578E;
    private final C1474a akL;

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c
    public boolean isEnabled() {
        return true;
    }

    public C1476a(C1474a c1474a, Context context) {
        super(C1621c.b.DETAIL);
        this.akL = c1474a;
        this.f5578E = context;
        this.asv = m6747tQ();
        this.asw = m6748tR();
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c
    /* renamed from: tO */
    public int mo6749tO() {
        return isEnabled() ? C1872R.drawable.applovin_ic_disclosure_arrow : super.mo7942wB();
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c
    /* renamed from: tP */
    public int mo6750tP() {
        return C1798g.m9647a(C1872R.color.applovin_sdk_disclosureButtonColor, this.f5578E);
    }

    /* renamed from: tQ */
    private SpannedString m6747tQ() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.akL.m6740tG());
        spannableStringBuilder.append((CharSequence) " - ");
        spannableStringBuilder.append((CharSequence) this.akL.getNetworkName());
        return new SpannedString(spannableStringBuilder);
    }

    /* renamed from: tR */
    private SpannedString m6748tR() {
        return new SpannedString("Displayed " + AbstractC1812u.m9967i(this.akL.m6742tI(), true));
    }
}
