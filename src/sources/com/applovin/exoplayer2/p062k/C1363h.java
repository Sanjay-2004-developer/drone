package com.applovin.exoplayer2.p062k;

import android.net.Uri;
import android.util.Base64;
import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.common.base.Charsets;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.io.IOException;
import java.net.URLDecoder;

/* renamed from: com.applovin.exoplayer2.k.h */
/* loaded from: classes.dex */
public final class C1363h extends AbstractC1360e {

    /* renamed from: Nd */
    private int f4980Nd;

    /* renamed from: Zt */
    private int f4981Zt;

    /* renamed from: tf */
    private byte[] f4982tf;

    /* renamed from: tw */
    private C1367l f4983tw;

    public C1363h() {
        super(false);
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    /* renamed from: a */
    public long mo4974a(C1367l c1367l) throws IOException {
        m5690b(c1367l);
        this.f4983tw = c1367l;
        Uri uri = c1367l.f4998ef;
        String scheme = uri.getScheme();
        C1383a.checkArgument("data".equals(scheme), "Unsupported scheme: " + scheme);
        String[] m5914l = C1392ai.m5914l(uri.getSchemeSpecificPart(), ",");
        if (m5914l.length != 2) {
            throw C0891ai.m2644b("Unexpected URI format: " + uri, null);
        }
        String str = m5914l[1];
        if (m5914l[0].contains(";base64")) {
            try {
                this.f4982tf = Base64.decode(str, 0);
            } catch (IllegalArgumentException e2) {
                throw C0891ai.m2644b("Error while parsing Base64 encoded string: " + str, e2);
            }
        } else {
            this.f4982tf = C1392ai.m5887bk(URLDecoder.decode(str, Charsets.US_ASCII.name()));
        }
        if (c1367l.f5000uc > this.f4982tf.length) {
            this.f4982tf = null;
            throw new C1365j(2008);
        }
        int i2 = (int) c1367l.f5000uc;
        this.f4980Nd = i2;
        this.f4981Zt = this.f4982tf.length - i2;
        if (c1367l.f5001wC != -1) {
            this.f4981Zt = (int) Math.min(this.f4981Zt, c1367l.f5001wC);
        }
        m5691c(c1367l);
        return c1367l.f5001wC != -1 ? c1367l.f5001wC : this.f4981Zt;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1362g
    public int read(byte[] bArr, int i2, int i3) {
        if (i3 == 0) {
            return 0;
        }
        int i4 = this.f4981Zt;
        if (i4 == 0) {
            return -1;
        }
        int min = Math.min(i3, i4);
        System.arraycopy(C1392ai.m5848R(this.f4982tf), this.f4980Nd, bArr, i2, min);
        this.f4980Nd += min;
        this.f4981Zt -= min;
        m5692fe(min);
        return min;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    public Uri getUri() {
        C1367l c1367l = this.f4983tw;
        if (c1367l != null) {
            return c1367l.f4998ef;
        }
        return null;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    public void close() {
        if (this.f4982tf != null) {
            this.f4982tf = null;
            m5693oe();
        }
        this.f4983tw = null;
    }
}
