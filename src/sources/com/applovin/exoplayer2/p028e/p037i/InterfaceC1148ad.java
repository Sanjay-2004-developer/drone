package com.applovin.exoplayer2.p028e.p037i;

import android.util.SparseArray;
import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p063l.C1390ag;
import com.applovin.exoplayer2.p063l.C1417y;
import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.e.i.ad */
/* loaded from: classes.dex */
public interface InterfaceC1148ad {

    /* renamed from: com.applovin.exoplayer2.e.i.ad$c */
    public interface c {
        /* renamed from: a */
        InterfaceC1148ad mo4307a(int i2, b bVar);

        /* renamed from: jn */
        SparseArray<InterfaceC1148ad> mo4308jn();
    }

    /* renamed from: a */
    void mo4304a(C1390ag c1390ag, InterfaceC1176j interfaceC1176j, d dVar);

    /* renamed from: jb */
    void mo4305jb();

    /* renamed from: p */
    void mo4306p(C1417y c1417y, int i2) throws C0891ai;

    /* renamed from: com.applovin.exoplayer2.e.i.ad$b */
    public static final class b {

        /* renamed from: FR */
        public final List<a> f3346FR;

        /* renamed from: FT */
        public final byte[] f3347FT;

        /* renamed from: dq */
        public final String f3348dq;

        /* renamed from: ir */
        public final int f3349ir;

        public b(int i2, String str, List<a> list, byte[] bArr) {
            List<a> unmodifiableList;
            this.f3349ir = i2;
            this.f3348dq = str;
            if (list == null) {
                unmodifiableList = Collections.emptyList();
            } else {
                unmodifiableList = Collections.unmodifiableList(list);
            }
            this.f3346FR = unmodifiableList;
            this.f3347FT = bArr;
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.i.ad$a */
    public static final class a {

        /* renamed from: FQ */
        public final byte[] f3343FQ;

        /* renamed from: bs */
        public final int f3344bs;

        /* renamed from: dq */
        public final String f3345dq;

        public a(String str, int i2, byte[] bArr) {
            this.f3345dq = str;
            this.f3344bs = i2;
            this.f3343FQ = bArr;
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.i.ad$d */
    public static final class d {

        /* renamed from: Ct */
        private String f3350Ct;

        /* renamed from: FU */
        private final String f3351FU;

        /* renamed from: FV */
        private final int f3352FV;

        /* renamed from: FW */
        private final int f3353FW;

        /* renamed from: FX */
        private int f3354FX;

        public d(int i2, int i3) {
            this(Integer.MIN_VALUE, i2, i3);
        }

        public d(int i2, int i3, int i4) {
            String str;
            if (i2 != Integer.MIN_VALUE) {
                str = i2 + "/";
            } else {
                str = "";
            }
            this.f3351FU = str;
            this.f3352FV = i3;
            this.f3353FW = i4;
            this.f3354FX = Integer.MIN_VALUE;
            this.f3350Ct = "";
        }

        /* renamed from: jy */
        public void m4311jy() {
            int i2 = this.f3354FX;
            this.f3354FX = i2 == Integer.MIN_VALUE ? this.f3352FV : i2 + this.f3353FW;
            this.f3350Ct = this.f3351FU + this.f3354FX;
        }

        /* renamed from: jz */
        public int m4312jz() {
            m4309jB();
            return this.f3354FX;
        }

        /* renamed from: jA */
        public String m4310jA() {
            m4309jB();
            return this.f3350Ct;
        }

        /* renamed from: jB */
        private void m4309jB() {
            if (this.f3354FX == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }
    }
}
