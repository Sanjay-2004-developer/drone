package com.applovin.impl.mediation.debugger.p088ui.p093d;

import android.R;
import android.content.Context;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.applovin.impl.sdk.utils.C1798g;
import com.applovin.sdk.C1872R;

/* renamed from: com.applovin.impl.mediation.debugger.ui.d.c */
/* loaded from: classes.dex */
public class C1621c {
    protected int ahg;
    protected int apK;
    protected String apL;
    protected String aqT;
    protected int asA;
    protected boolean asB;
    protected b asu;
    protected SpannedString asv;
    protected SpannedString asw;
    protected int asx;
    protected int asy;
    protected int asz;

    /* renamed from: iV */
    protected boolean f5602iV;

    /* renamed from: com.applovin.impl.mediation.debugger.ui.d.c$b */
    public enum b {
        SECTION(0),
        SECTION_CENTERED(1),
        SIMPLE(2),
        DETAIL(3),
        RIGHT_DETAIL(4),
        COUNT(5);

        private final int ahF;

        b(int i2) {
            this.ahF = i2;
        }

        /* renamed from: wY */
        public int m8032wY() {
            return this.ahF;
        }

        /* renamed from: wT */
        public int m8031wT() {
            if (this == SECTION) {
                return C1872R.layout.mediation_debugger_list_section;
            }
            if (this == SECTION_CENTERED) {
                return C1872R.layout.mediation_debugger_list_section_centered;
            }
            if (this == SIMPLE) {
                return R.layout.simple_list_item_1;
            }
            if (this == DETAIL) {
                return C1872R.layout.applovin_debugger_list_item_detail;
            }
            return C1872R.layout.mediation_debugger_list_item_right_detail;
        }
    }

    public static int getViewTypeCount() {
        return b.COUNT.m8032wY();
    }

    protected C1621c(b bVar) {
        this.asx = 0;
        this.asy = 0;
        this.ahg = ViewCompat.MEASURED_STATE_MASK;
        this.apK = ViewCompat.MEASURED_STATE_MASK;
        this.asz = 0;
        this.asA = 0;
        this.asu = bVar;
    }

    private C1621c(a aVar) {
        this.asx = 0;
        this.asy = 0;
        this.ahg = ViewCompat.MEASURED_STATE_MASK;
        this.apK = ViewCompat.MEASURED_STATE_MASK;
        this.asz = 0;
        this.asA = 0;
        this.asu = aVar.asu;
        this.f5602iV = aVar.f5603iV;
        this.asv = aVar.asv;
        this.asw = aVar.asw;
        this.aqT = aVar.aqT;
        this.apL = aVar.apL;
        this.asx = aVar.asx;
        this.asy = aVar.asy;
        this.ahg = aVar.ahg;
        this.apK = aVar.apK;
        this.asz = aVar.asz;
        this.asA = aVar.asA;
        this.asB = aVar.asB;
    }

    /* renamed from: wS */
    public int m8012wS() {
        return this.asu.m8032wY();
    }

    /* renamed from: wT */
    public int m8013wT() {
        return this.asu.m8031wT();
    }

    public boolean isEnabled() {
        return this.f5602iV;
    }

    /* renamed from: wU */
    public SpannedString mo8014wU() {
        return this.asv;
    }

    /* renamed from: wG */
    public SpannedString mo7943wG() {
        return this.asw;
    }

    /* renamed from: wk */
    public String m8016wk() {
        return this.aqT;
    }

    /* renamed from: vQ */
    public String m8011vQ() {
        return this.apL;
    }

    /* renamed from: wB */
    public int mo7942wB() {
        return this.asx;
    }

    /* renamed from: tO */
    public int mo6749tO() {
        return this.asy;
    }

    public int getTextColor() {
        return this.ahg;
    }

    /* renamed from: vP */
    public int mo7897vP() {
        return this.apK;
    }

    /* renamed from: wV */
    public int m8015wV() {
        return this.asz;
    }

    /* renamed from: tP */
    public int mo6750tP() {
        return this.asA;
    }

    /* renamed from: wH */
    public boolean mo7944wH() {
        return this.asB;
    }

    /* renamed from: wW */
    public static a m8010wW() {
        return m8009a(b.RIGHT_DETAIL);
    }

    /* renamed from: a */
    public static a m8009a(b bVar) {
        return new a(bVar);
    }

    /* renamed from: com.applovin.impl.mediation.debugger.ui.d.c$a */
    public static class a {
        String apL;
        String aqT;
        boolean asB;
        final b asu;
        SpannedString asv;
        SpannedString asw;

        /* renamed from: iV */
        boolean f5603iV;
        int asx = 0;
        int asy = 0;
        int ahg = ViewCompat.MEASURED_STATE_MASK;
        int apK = ViewCompat.MEASURED_STATE_MASK;
        int asz = 0;
        int asA = 0;

        public a(b bVar) {
            this.asu = bVar;
        }

        /* renamed from: aF */
        public a m8018aF(boolean z) {
            this.f5603iV = z;
            return this;
        }

        /* renamed from: bO */
        public a m8021bO(String str) {
            return m8017a(!TextUtils.isEmpty(str) ? new SpannedString(str) : null);
        }

        /* renamed from: a */
        public a m8017a(SpannedString spannedString) {
            this.asv = spannedString;
            return this;
        }

        /* renamed from: bP */
        public a m8022bP(String str) {
            return m8020b(!TextUtils.isEmpty(str) ? new SpannedString(str) : null);
        }

        /* renamed from: b */
        public a m8020b(SpannedString spannedString) {
            this.asw = spannedString;
            return this;
        }

        /* renamed from: bQ */
        public a m8023bQ(String str) {
            this.aqT = str;
            return this;
        }

        /* renamed from: bR */
        public a m8024bR(String str) {
            this.apL = str;
            return this;
        }

        /* renamed from: gk */
        public a m8025gk(int i2) {
            this.asy = i2;
            return this;
        }

        /* renamed from: gl */
        public a m8026gl(int i2) {
            this.ahg = i2;
            return this;
        }

        /* renamed from: gm */
        public a m8027gm(int i2) {
            this.apK = i2;
            return this;
        }

        /* renamed from: gn */
        public a m8028gn(int i2) {
            this.asA = i2;
            return this;
        }

        /* renamed from: aG */
        public a m8019aG(boolean z) {
            this.asB = z;
            return this;
        }

        /* renamed from: y */
        public a m8030y(Context context) {
            this.asy = C1872R.drawable.applovin_ic_disclosure_arrow;
            this.asA = C1798g.m9647a(C1872R.color.applovin_sdk_disclosureButtonColor, context);
            return this;
        }

        /* renamed from: wX */
        public C1621c m8029wX() {
            return new C1621c(this);
        }
    }
}
