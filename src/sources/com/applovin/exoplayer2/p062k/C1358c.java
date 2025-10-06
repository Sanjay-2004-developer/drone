package com.applovin.exoplayer2.p062k;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.applovin.exoplayer2.k.c */
/* loaded from: classes.dex */
public final class C1358c extends AbstractC1360e {

    /* renamed from: Zh */
    private final AssetManager f4961Zh;

    /* renamed from: Zi */
    private InputStream f4962Zi;

    /* renamed from: Zj */
    private long f4963Zj;

    /* renamed from: Zk */
    private boolean f4964Zk;

    /* renamed from: ef */
    private Uri f4965ef;

    /* renamed from: com.applovin.exoplayer2.k.c$a */
    public static final class a extends C1365j {
        public a(Throwable th, int i2) {
            super(th, i2);
        }
    }

    public C1358c(Context context) {
        super(false);
        this.f4961Zh = context.getAssets();
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    /* renamed from: a */
    public long mo4974a(C1367l c1367l) throws a {
        try {
            Uri uri = c1367l.f4998ef;
            this.f4965ef = uri;
            String str = (String) C1383a.checkNotNull(uri.getPath());
            if (str.startsWith("/android_asset/")) {
                str = str.substring(15);
            } else if (str.startsWith("/")) {
                str = str.substring(1);
            }
            m5690b(c1367l);
            InputStream open = this.f4961Zh.open(str, 1);
            this.f4962Zi = open;
            if (open.skip(c1367l.f5000uc) < c1367l.f5000uc) {
                throw new a(null, 2008);
            }
            if (c1367l.f5001wC != -1) {
                this.f4963Zj = c1367l.f5001wC;
            } else {
                long available = this.f4962Zi.available();
                this.f4963Zj = available;
                if (available == 2147483647L) {
                    this.f4963Zj = -1L;
                }
            }
            this.f4964Zk = true;
            m5691c(c1367l);
            return this.f4963Zj;
        } catch (a e2) {
            throw e2;
        } catch (IOException e3) {
            throw new a(e3, e3 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1362g
    public int read(byte[] bArr, int i2, int i3) throws a {
        if (i3 == 0) {
            return 0;
        }
        long j2 = this.f4963Zj;
        if (j2 == 0) {
            return -1;
        }
        if (j2 != -1) {
            try {
                i3 = (int) Math.min(j2, i3);
            } catch (IOException e2) {
                throw new a(e2, 2000);
            }
        }
        int read = ((InputStream) C1392ai.m5848R(this.f4962Zi)).read(bArr, i2, i3);
        if (read == -1) {
            return -1;
        }
        long j3 = this.f4963Zj;
        if (j3 != -1) {
            this.f4963Zj = j3 - read;
        }
        m5692fe(read);
        return read;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    public Uri getUri() {
        return this.f4965ef;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    public void close() throws a {
        this.f4965ef = null;
        try {
            try {
                InputStream inputStream = this.f4962Zi;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e2) {
                throw new a(e2, 2000);
            }
        } finally {
            this.f4962Zi = null;
            if (this.f4964Zk) {
                this.f4964Zk = false;
                m5693oe();
            }
        }
    }
}
