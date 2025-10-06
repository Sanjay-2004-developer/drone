package com.applovin.exoplayer2.p028e;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p062k.InterfaceC1362g;
import com.applovin.exoplayer2.p063l.C1417y;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.e.x */
/* loaded from: classes.dex */
public interface InterfaceC1194x {
    /* renamed from: a */
    int mo4056a(InterfaceC1362g interfaceC1362g, int i2, boolean z) throws IOException;

    /* renamed from: a */
    int mo4057a(InterfaceC1362g interfaceC1362g, int i2, boolean z, int i3) throws IOException;

    /* renamed from: a */
    void mo4058a(long j2, int i2, int i3, int i4, a aVar);

    /* renamed from: a */
    void mo4059a(C1417y c1417y, int i2, int i3);

    /* renamed from: c */
    void mo4060c(C1417y c1417y, int i2);

    /* renamed from: j */
    void mo4061j(C1468v c1468v);

    /* renamed from: com.applovin.exoplayer2.e.x$a */
    public static final class a {

        /* renamed from: rq */
        public final int f3740rq;

        /* renamed from: rr */
        public final int f3741rr;

        /* renamed from: uU */
        public final int f3742uU;

        /* renamed from: uV */
        public final byte[] f3743uV;

        public a(int i2, byte[] bArr, int i3, int i4) {
            this.f3742uU = i2;
            this.f3743uV = bArr;
            this.f3740rq = i3;
            this.f3741rr = i4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f3742uU == aVar.f3742uU && this.f3740rq == aVar.f3740rq && this.f3741rr == aVar.f3741rr && Arrays.equals(this.f3743uV, aVar.f3743uV);
        }

        public int hashCode() {
            return (((((this.f3742uU * 31) + Arrays.hashCode(this.f3743uV)) * 31) + this.f3740rq) * 31) + this.f3741rr;
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.x$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
    }
}
