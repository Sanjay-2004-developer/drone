package com.applovin.exoplayer2.p062k;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: com.applovin.exoplayer2.k.s */
/* loaded from: classes.dex */
public final class C1374s extends AbstractC1360e {

    /* renamed from: Zj */
    private long f5050Zj;

    /* renamed from: Zk */
    private boolean f5051Zk;
    private RandomAccessFile aaI;

    /* renamed from: ef */
    private Uri f5052ef;

    /* renamed from: com.applovin.exoplayer2.k.s$b */
    public static class b extends C1365j {
        public b(Throwable th, int i2) {
            super(th, i2);
        }

        public b(String str, Throwable th, int i2) {
            super(str, th, i2);
        }
    }

    public C1374s() {
        super(false);
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    /* renamed from: a */
    public long mo4974a(C1367l c1367l) throws b {
        Uri uri = c1367l.f4998ef;
        this.f5052ef = uri;
        m5690b(c1367l);
        RandomAccessFile m5748f = m5748f(uri);
        this.aaI = m5748f;
        try {
            m5748f.seek(c1367l.f5000uc);
            long length = c1367l.f5001wC == -1 ? this.aaI.length() - c1367l.f5000uc : c1367l.f5001wC;
            this.f5050Zj = length;
            if (length < 0) {
                throw new b(null, null, 2008);
            }
            this.f5051Zk = true;
            m5691c(c1367l);
            return this.f5050Zj;
        } catch (IOException e2) {
            throw new b(e2, 2000);
        }
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1362g
    public int read(byte[] bArr, int i2, int i3) throws b {
        if (i3 == 0) {
            return 0;
        }
        if (this.f5050Zj == 0) {
            return -1;
        }
        try {
            int read = ((RandomAccessFile) C1392ai.m5848R(this.aaI)).read(bArr, i2, (int) Math.min(this.f5050Zj, i3));
            if (read > 0) {
                this.f5050Zj -= read;
                m5692fe(read);
            }
            return read;
        } catch (IOException e2) {
            throw new b(e2, 2000);
        }
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    public Uri getUri() {
        return this.f5052ef;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    public void close() throws b {
        this.f5052ef = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.aaI;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e2) {
                throw new b(e2, 2000);
            }
        } finally {
            this.aaI = null;
            if (this.f5051Zk) {
                this.f5051Zk = false;
                m5693oe();
            }
        }
    }

    /* renamed from: f */
    private static RandomAccessFile m5748f(Uri uri) throws b {
        try {
            return new RandomAccessFile((String) C1383a.checkNotNull(uri.getPath()), "r");
        } catch (FileNotFoundException e2) {
            if (!TextUtils.isEmpty(uri.getQuery()) || !TextUtils.isEmpty(uri.getFragment())) {
                throw new b(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e2, 1004);
            }
            throw new b(e2, (C1392ai.acV < 21 || !a.m5749i(e2.getCause())) ? 2005 : 2006);
        } catch (SecurityException e3) {
            throw new b(e3, 2006);
        } catch (RuntimeException e4) {
            throw new b(e4, 2000);
        }
    }

    /* renamed from: com.applovin.exoplayer2.k.s$a */
    private static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static boolean m5749i(Throwable th) {
            return (th instanceof ErrnoException) && ((ErrnoException) th).errno == OsConstants.EACCES;
        }
    }
}
