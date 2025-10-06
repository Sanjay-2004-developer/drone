package com.applovin.exoplayer2.p028e;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p062k.InterfaceC1362g;
import com.applovin.exoplayer2.p063l.C1417y;
import java.io.EOFException;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.e.g */
/* loaded from: classes.dex */
public final class C1118g implements InterfaceC1194x {

    /* renamed from: uv */
    private final byte[] f3056uv = new byte[4096];

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1194x
    /* renamed from: a */
    public /* synthetic */ int mo4056a(InterfaceC1362g interfaceC1362g, int i2, boolean z) {
        int mo4057a;
        mo4057a = mo4057a(interfaceC1362g, i2, z, 0);
        return mo4057a;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1194x
    /* renamed from: a */
    public void mo4058a(long j2, int i2, int i3, int i4, InterfaceC1194x.a aVar) {
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1194x
    /* renamed from: c */
    public /* synthetic */ void mo4060c(C1417y c1417y, int i2) {
        mo4059a(c1417y, i2, 0);
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1194x
    /* renamed from: j */
    public void mo4061j(C1468v c1468v) {
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1194x
    /* renamed from: a */
    public int mo4057a(InterfaceC1362g interfaceC1362g, int i2, boolean z, int i3) throws IOException {
        int read = interfaceC1362g.read(this.f3056uv, 0, Math.min(this.f3056uv.length, i2));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1194x
    /* renamed from: a */
    public void mo4059a(C1417y c1417y, int i2, int i3) {
        c1417y.m6078fz(i2);
    }
}
