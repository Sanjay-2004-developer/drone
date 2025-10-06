package com.applovin.exoplayer2.p048h;

import android.net.Uri;
import com.applovin.exoplayer2.p062k.C1367l;
import com.applovin.exoplayer2.p062k.InterfaceC1355aa;
import com.applovin.exoplayer2.p062k.InterfaceC1364i;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1417y;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.h.i */
/* loaded from: classes.dex */
final class C1270i implements InterfaceC1364i {

    /* renamed from: Lk */
    private final InterfaceC1364i f4162Lk;

    /* renamed from: Ll */
    private final int f4163Ll;

    /* renamed from: Lm */
    private final a f4164Lm;

    /* renamed from: Ln */
    private final byte[] f4165Ln;

    /* renamed from: Lo */
    private int f4166Lo;

    /* renamed from: com.applovin.exoplayer2.h.i$a */
    public interface a {
        /* renamed from: ab */
        void mo4977ab(C1417y c1417y);
    }

    public C1270i(InterfaceC1364i interfaceC1364i, int i2, a aVar) {
        C1383a.checkArgument(i2 > 0);
        this.f4162Lk = interfaceC1364i;
        this.f4163Ll = i2;
        this.f4164Lm = aVar;
        this.f4165Ln = new byte[1];
        this.f4166Lo = i2;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    /* renamed from: c */
    public void mo4975c(InterfaceC1355aa interfaceC1355aa) {
        C1383a.checkNotNull(interfaceC1355aa);
        this.f4162Lk.mo4975c(interfaceC1355aa);
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    /* renamed from: a */
    public long mo4974a(C1367l c1367l) {
        throw new UnsupportedOperationException();
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1362g
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        if (this.f4166Lo == 0) {
            if (!m4973kU()) {
                return -1;
            }
            this.f4166Lo = this.f4163Ll;
        }
        int read = this.f4162Lk.read(bArr, i2, Math.min(this.f4166Lo, i3));
        if (read != -1) {
            this.f4166Lo -= read;
        }
        return read;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    public Uri getUri() {
        return this.f4162Lk.getUri();
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    /* renamed from: kT */
    public Map<String, List<String>> mo4976kT() {
        return this.f4162Lk.mo4976kT();
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    public void close() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: kU */
    private boolean m4973kU() throws IOException {
        if (this.f4162Lk.read(this.f4165Ln, 0, 1) == -1) {
            return false;
        }
        int i2 = (this.f4165Ln[0] & 255) << 4;
        if (i2 == 0) {
            return true;
        }
        byte[] bArr = new byte[i2];
        int i3 = i2;
        int i4 = 0;
        while (i3 > 0) {
            int read = this.f4162Lk.read(bArr, i4, i3);
            if (read == -1) {
                return false;
            }
            i4 += read;
            i3 -= read;
        }
        while (i2 > 0 && bArr[i2 - 1] == 0) {
            i2--;
        }
        if (i2 > 0) {
            this.f4164Lm.mo4977ab(new C1417y(bArr, i2));
        }
        return true;
    }
}
