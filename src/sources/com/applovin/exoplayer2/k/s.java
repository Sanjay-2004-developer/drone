package com.applovin.exoplayer2.k;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import com.applovin.exoplayer2.l.ai;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes.dex */
public final class s extends e {
    private long Zj;
    private boolean Zk;
    private RandomAccessFile aaI;
    private Uri ef;

    public static class b extends j {
        public b(Throwable th, int i2) {
            super(th, i2);
        }

        public b(String str, Throwable th, int i2) {
            super(str, th, i2);
        }
    }

    public s() {
        super(false);
    }

    @Override // com.applovin.exoplayer2.k.i
    public long a(l lVar) throws b {
        Uri uri = lVar.ef;
        this.ef = uri;
        b(lVar);
        RandomAccessFile f2 = f(uri);
        this.aaI = f2;
        try {
            f2.seek(lVar.uc);
            long length = lVar.wC == -1 ? this.aaI.length() - lVar.uc : lVar.wC;
            this.Zj = length;
            if (length < 0) {
                throw new b(null, null, 2008);
            }
            this.Zk = true;
            c(lVar);
            return this.Zj;
        } catch (IOException e2) {
            throw new b(e2, 2000);
        }
    }

    @Override // com.applovin.exoplayer2.k.g
    public int read(byte[] bArr, int i2, int i3) throws b {
        if (i3 == 0) {
            return 0;
        }
        if (this.Zj == 0) {
            return -1;
        }
        try {
            int read = ((RandomAccessFile) ai.R(this.aaI)).read(bArr, i2, (int) Math.min(this.Zj, i3));
            if (read > 0) {
                this.Zj -= read;
                fe(read);
            }
            return read;
        } catch (IOException e2) {
            throw new b(e2, 2000);
        }
    }

    @Override // com.applovin.exoplayer2.k.i
    public Uri getUri() {
        return this.ef;
    }

    @Override // com.applovin.exoplayer2.k.i
    public void close() throws b {
        this.ef = null;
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
            if (this.Zk) {
                this.Zk = false;
                oe();
            }
        }
    }

    private static RandomAccessFile f(Uri uri) throws b {
        try {
            return new RandomAccessFile((String) com.applovin.exoplayer2.l.a.checkNotNull(uri.getPath()), "r");
        } catch (FileNotFoundException e2) {
            if (!TextUtils.isEmpty(uri.getQuery()) || !TextUtils.isEmpty(uri.getFragment())) {
                throw new b(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e2, 1004);
            }
            throw new b(e2, (ai.acV < 21 || !a.i(e2.getCause())) ? 2005 : 2006);
        } catch (SecurityException e3) {
            throw new b(e3, 2006);
        } catch (RuntimeException e4) {
            throw new b(e4, 2000);
        }
    }

    private static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static boolean i(Throwable th) {
            return (th instanceof ErrnoException) && ((ErrnoException) th).errno == OsConstants.EACCES;
        }
    }
}
