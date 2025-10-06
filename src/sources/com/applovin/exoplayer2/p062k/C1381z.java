package com.applovin.exoplayer2.p062k;

import android.net.Uri;
import com.applovin.exoplayer2.p063l.C1383a;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.k.z */
/* loaded from: classes.dex */
public final class C1381z implements InterfaceC1364i {

    /* renamed from: LR */
    private final InterfaceC1364i f5066LR;
    private long aaE;
    private Uri aby = Uri.EMPTY;
    private Map<String, List<String>> abz = Collections.emptyMap();

    public C1381z(InterfaceC1364i interfaceC1364i) {
        this.f5066LR = (InterfaceC1364i) C1383a.checkNotNull(interfaceC1364i);
    }

    /* renamed from: oH */
    public long m5785oH() {
        return this.aaE;
    }

    /* renamed from: oI */
    public Uri m5786oI() {
        return this.aby;
    }

    /* renamed from: oJ */
    public Map<String, List<String>> m5787oJ() {
        return this.abz;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    /* renamed from: c */
    public void mo4975c(InterfaceC1355aa interfaceC1355aa) {
        C1383a.checkNotNull(interfaceC1355aa);
        this.f5066LR.mo4975c(interfaceC1355aa);
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    /* renamed from: a */
    public long mo4974a(C1367l c1367l) throws IOException {
        this.aby = c1367l.f4998ef;
        this.abz = Collections.emptyMap();
        long mo4974a = this.f5066LR.mo4974a(c1367l);
        this.aby = (Uri) C1383a.checkNotNull(getUri());
        this.abz = mo4976kT();
        return mo4974a;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1362g
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        int read = this.f5066LR.read(bArr, i2, i3);
        if (read != -1) {
            this.aaE += read;
        }
        return read;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    public Uri getUri() {
        return this.f5066LR.getUri();
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    /* renamed from: kT */
    public Map<String, List<String>> mo4976kT() {
        return this.f5066LR.mo4976kT();
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    public void close() throws IOException {
        this.f5066LR.close();
    }
}
