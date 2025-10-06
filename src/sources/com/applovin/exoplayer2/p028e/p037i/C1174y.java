package com.applovin.exoplayer2.p028e.p037i;

import androidx.core.view.InputDeviceCompat;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad;
import com.applovin.exoplayer2.p063l.C1390ag;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1417y;

/* renamed from: com.applovin.exoplayer2.e.i.y */
/* loaded from: classes.dex */
public final class C1174y implements InterfaceC1148ad {

    /* renamed from: Cu */
    private int f3653Cu;

    /* renamed from: Fj */
    private final InterfaceC1173x f3654Fj;

    /* renamed from: Fk */
    private final C1417y f3655Fk = new C1417y(32);

    /* renamed from: Fl */
    private int f3656Fl;

    /* renamed from: Fm */
    private boolean f3657Fm;

    /* renamed from: Fn */
    private boolean f3658Fn;

    public C1174y(InterfaceC1173x interfaceC1173x) {
        this.f3654Fj = interfaceC1173x;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad
    /* renamed from: a */
    public void mo4304a(C1390ag c1390ag, InterfaceC1176j interfaceC1176j, InterfaceC1148ad.d dVar) {
        this.f3654Fj.mo4302a(c1390ag, interfaceC1176j, dVar);
        this.f3658Fn = true;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad
    /* renamed from: jb */
    public void mo4305jb() {
        this.f3658Fn = true;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad
    /* renamed from: p */
    public void mo4306p(C1417y c1417y, int i2) {
        boolean z = (i2 & 1) != 0;
        int m6080il = z ? c1417y.m6080il() + c1417y.m6098po() : -1;
        if (this.f3658Fn) {
            if (!z) {
                return;
            }
            this.f3658Fn = false;
            c1417y.m6077fx(m6080il);
            this.f3653Cu = 0;
        }
        while (c1417y.m6093pj() > 0) {
            int i3 = this.f3653Cu;
            if (i3 < 3) {
                if (i3 == 0) {
                    int m6098po = c1417y.m6098po();
                    c1417y.m6077fx(c1417y.m6080il() - 1);
                    if (m6098po == 255) {
                        this.f3658Fn = true;
                        return;
                    }
                }
                int min = Math.min(c1417y.m6093pj(), 3 - this.f3653Cu);
                c1417y.m6110r(this.f3655Fk.m6079hO(), this.f3653Cu, min);
                int i4 = this.f3653Cu + min;
                this.f3653Cu = i4;
                if (i4 == 3) {
                    this.f3655Fk.m6077fx(0);
                    this.f3655Fk.m6074fA(3);
                    this.f3655Fk.m6078fz(1);
                    int m6098po2 = this.f3655Fk.m6098po();
                    int m6098po3 = this.f3655Fk.m6098po();
                    this.f3657Fm = (m6098po2 & 128) != 0;
                    this.f3656Fl = (((m6098po2 & 15) << 8) | m6098po3) + 3;
                    int m6095pl = this.f3655Fk.m6095pl();
                    int i5 = this.f3656Fl;
                    if (m6095pl < i5) {
                        this.f3655Fk.m6072bj(Math.min(InputDeviceCompat.SOURCE_TOUCHSCREEN, Math.max(i5, this.f3655Fk.m6095pl() * 2)));
                    }
                }
            } else {
                int min2 = Math.min(c1417y.m6093pj(), this.f3656Fl - this.f3653Cu);
                c1417y.m6110r(this.f3655Fk.m6079hO(), this.f3653Cu, min2);
                int i6 = this.f3653Cu + min2;
                this.f3653Cu = i6;
                int i7 = this.f3656Fl;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.f3657Fm) {
                        if (C1392ai.m5876b(this.f3655Fk.m6079hO(), 0, this.f3656Fl, -1) != 0) {
                            this.f3658Fn = true;
                            return;
                        }
                        this.f3655Fk.m6074fA(this.f3656Fl - 4);
                    } else {
                        this.f3655Fk.m6074fA(i7);
                    }
                    this.f3655Fk.m6077fx(0);
                    this.f3654Fj.mo4301K(this.f3655Fk);
                    this.f3653Cu = 0;
                }
            }
        }
    }
}
