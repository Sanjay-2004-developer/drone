package com.applovin.exoplayer2.p051i.p060i;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.applovin.exoplayer2.i.i.d */
/* loaded from: classes.dex */
public final class C1331d {

    /* renamed from: Qc */
    private int f4692Qc;

    /* renamed from: RE */
    private float f4693RE;

    /* renamed from: SL */
    private int f4695SL;

    /* renamed from: Ts */
    private String f4703Ts = "";

    /* renamed from: Tt */
    private String f4704Tt = "";

    /* renamed from: Tu */
    private Set<String> f4705Tu = Collections.emptySet();

    /* renamed from: Tv */
    private String f4706Tv = "";

    /* renamed from: SK */
    private String f4694SK = null;

    /* renamed from: SM */
    private boolean f4696SM = false;

    /* renamed from: SN */
    private boolean f4697SN = false;

    /* renamed from: SQ */
    private int f4698SQ = -1;

    /* renamed from: SR */
    private int f4699SR = -1;

    /* renamed from: SS */
    private int f4700SS = -1;
    private int italic = -1;

    /* renamed from: ST */
    private int f4701ST = -1;

    /* renamed from: SV */
    private int f4702SV = -1;

    /* renamed from: Tw */
    private boolean f4707Tw = false;

    /* renamed from: aw */
    public void m5445aw(String str) {
        this.f4703Ts = str;
    }

    /* renamed from: ax */
    public void m5446ax(String str) {
        this.f4704Tt = str;
    }

    /* renamed from: a */
    public void m5442a(String[] strArr) {
        this.f4705Tu = new HashSet(Arrays.asList(strArr));
    }

    /* renamed from: ay */
    public void m5447ay(String str) {
        this.f4706Tv = str;
    }

    /* renamed from: a */
    public int m5441a(String str, String str2, Set<String> set, String str3) {
        if (this.f4703Ts.isEmpty() && this.f4704Tt.isEmpty() && this.f4705Tu.isEmpty() && this.f4706Tv.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int m5438a = m5438a(m5438a(m5438a(0, this.f4703Ts, str, 1073741824), this.f4704Tt, str2, 2), this.f4706Tv, str3, 4);
        if (m5438a == -1 || !set.containsAll(this.f4705Tu)) {
            return 0;
        }
        return m5438a + (this.f4705Tu.size() * 4);
    }

    /* renamed from: mH */
    public int m5453mH() {
        int i2 = this.f4700SS;
        if (i2 == -1 && this.italic == -1) {
            return -1;
        }
        return (i2 == 1 ? 1 : 0) | (this.italic == 1 ? 2 : 0);
    }

    /* renamed from: mI */
    public boolean m5454mI() {
        return this.f4698SQ == 1;
    }

    /* renamed from: mJ */
    public boolean m5455mJ() {
        return this.f4699SR == 1;
    }

    /* renamed from: Y */
    public C1331d m5439Y(boolean z) {
        this.f4699SR = z ? 1 : 0;
        return this;
    }

    /* renamed from: Z */
    public C1331d m5440Z(boolean z) {
        this.f4700SS = z ? 1 : 0;
        return this;
    }

    /* renamed from: aa */
    public C1331d m5443aa(boolean z) {
        this.italic = z ? 1 : 0;
        return this;
    }

    /* renamed from: mK */
    public String m5456mK() {
        return this.f4694SK;
    }

    /* renamed from: az */
    public C1331d m5448az(String str) {
        this.f4694SK = str == null ? null : Ascii.toLowerCase(str);
        return this;
    }

    /* renamed from: mL */
    public int m5457mL() {
        if (!this.f4696SM) {
            throw new IllegalStateException("Font color not defined");
        }
        return this.f4695SL;
    }

    /* renamed from: eI */
    public C1331d m5449eI(int i2) {
        this.f4695SL = i2;
        this.f4696SM = true;
        return this;
    }

    /* renamed from: mM */
    public boolean m5458mM() {
        return this.f4696SM;
    }

    /* renamed from: mN */
    public int m5459mN() {
        if (!this.f4697SN) {
            throw new IllegalStateException("Background color not defined.");
        }
        return this.f4692Qc;
    }

    /* renamed from: eJ */
    public C1331d m5450eJ(int i2) {
        this.f4692Qc = i2;
        this.f4697SN = true;
        return this;
    }

    /* renamed from: mO */
    public boolean m5460mO() {
        return this.f4697SN;
    }

    /* renamed from: u */
    public C1331d m5465u(float f2) {
        this.f4693RE = f2;
        return this;
    }

    /* renamed from: eK */
    public C1331d m5451eK(int i2) {
        this.f4701ST = i2;
        return this;
    }

    /* renamed from: mX */
    public int m5462mX() {
        return this.f4701ST;
    }

    /* renamed from: mY */
    public float m5463mY() {
        return this.f4693RE;
    }

    /* renamed from: eL */
    public C1331d m5452eL(int i2) {
        this.f4702SV = i2;
        return this;
    }

    /* renamed from: mS */
    public int m5461mS() {
        return this.f4702SV;
    }

    /* renamed from: ab */
    public C1331d m5444ab(boolean z) {
        this.f4707Tw = z;
        return this;
    }

    /* renamed from: mZ */
    public boolean m5464mZ() {
        return this.f4707Tw;
    }

    /* renamed from: a */
    private static int m5438a(int i2, String str, String str2, int i3) {
        if (str.isEmpty() || i2 == -1) {
            return i2;
        }
        if (str.equals(str2)) {
            return i2 + i3;
        }
        return -1;
    }
}
