package com.applovin.exoplayer2.p062k;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.RawResourceDataSource;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

/* renamed from: com.applovin.exoplayer2.k.x */
/* loaded from: classes.dex */
public final class C1379x extends AbstractC1360e {

    /* renamed from: Zi */
    private InputStream f5060Zi;

    /* renamed from: Zj */
    private long f5061Zj;

    /* renamed from: Zk */
    private boolean f5062Zk;

    /* renamed from: Zr */
    private AssetFileDescriptor f5063Zr;
    private final Resources abl;
    private final String abm;

    /* renamed from: ef */
    private Uri f5064ef;

    /* renamed from: com.applovin.exoplayer2.k.x$a */
    public static class a extends C1365j {
        public a(String str, Throwable th, int i2) {
            super(str, th, i2);
        }
    }

    public C1379x(Context context) {
        super(false);
        this.abl = context.getResources();
        this.abm = context.getPackageName();
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    /* renamed from: a */
    public long mo4974a(C1367l c1367l) throws a {
        int parseInt;
        String str;
        Uri uri = c1367l.f4998ef;
        this.f5064ef = uri;
        if (TextUtils.equals(RawResourceDataSource.RAW_RESOURCE_SCHEME, uri.getScheme()) || (TextUtils.equals("android.resource", uri.getScheme()) && uri.getPathSegments().size() == 1 && ((String) C1383a.checkNotNull(uri.getLastPathSegment())).matches("\\d+"))) {
            try {
                parseInt = Integer.parseInt((String) C1383a.checkNotNull(uri.getLastPathSegment()));
            } catch (NumberFormatException unused) {
                throw new a("Resource identifier must be an integer.", null, 1004);
            }
        } else if (TextUtils.equals("android.resource", uri.getScheme())) {
            String str2 = (String) C1383a.checkNotNull(uri.getPath());
            if (str2.startsWith("/")) {
                str2 = str2.substring(1);
            }
            String host = uri.getHost();
            StringBuilder sb = new StringBuilder();
            if (TextUtils.isEmpty(host)) {
                str = "";
            } else {
                str = host + ":";
            }
            sb.append(str);
            sb.append(str2);
            parseInt = this.abl.getIdentifier(sb.toString(), "raw", this.abm);
            if (parseInt == 0) {
                throw new a("Resource not found.", null, 2005);
            }
        } else {
            throw new a("URI must either use scheme rawresource or android.resource", null, 1004);
        }
        m5690b(c1367l);
        try {
            AssetFileDescriptor openRawResourceFd = this.abl.openRawResourceFd(parseInt);
            this.f5063Zr = openRawResourceFd;
            if (openRawResourceFd == null) {
                throw new a("Resource is compressed: " + uri, null, 2000);
            }
            long length = openRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(openRawResourceFd.getFileDescriptor());
            this.f5060Zi = fileInputStream;
            if (length != -1) {
                try {
                    if (c1367l.f5000uc > length) {
                        throw new a(null, null, 2008);
                    }
                } catch (a e2) {
                    throw e2;
                } catch (IOException e3) {
                    throw new a(null, e3, 2000);
                }
            }
            long startOffset = openRawResourceFd.getStartOffset();
            long skip = fileInputStream.skip(c1367l.f5000uc + startOffset) - startOffset;
            if (skip != c1367l.f5000uc) {
                throw new a(null, null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                if (channel.size() == 0) {
                    this.f5061Zj = -1L;
                } else {
                    long size = channel.size() - channel.position();
                    this.f5061Zj = size;
                    if (size < 0) {
                        throw new a(null, null, 2008);
                    }
                }
            } else {
                long j2 = length - skip;
                this.f5061Zj = j2;
                if (j2 < 0) {
                    throw new C1365j(2008);
                }
            }
            if (c1367l.f5001wC != -1) {
                long j3 = this.f5061Zj;
                this.f5061Zj = j3 == -1 ? c1367l.f5001wC : Math.min(j3, c1367l.f5001wC);
            }
            this.f5062Zk = true;
            m5691c(c1367l);
            return c1367l.f5001wC != -1 ? c1367l.f5001wC : this.f5061Zj;
        } catch (Resources.NotFoundException e4) {
            throw new a(null, e4, 2005);
        }
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1362g
    public int read(byte[] bArr, int i2, int i3) throws a {
        if (i3 == 0) {
            return 0;
        }
        long j2 = this.f5061Zj;
        if (j2 == 0) {
            return -1;
        }
        if (j2 != -1) {
            try {
                i3 = (int) Math.min(j2, i3);
            } catch (IOException e2) {
                throw new a(null, e2, 2000);
            }
        }
        int read = ((InputStream) C1392ai.m5848R(this.f5060Zi)).read(bArr, i2, i3);
        if (read == -1) {
            if (this.f5061Zj == -1) {
                return -1;
            }
            throw new a("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j3 = this.f5061Zj;
        if (j3 != -1) {
            this.f5061Zj = j3 - read;
        }
        m5692fe(read);
        return read;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    public Uri getUri() {
        return this.f5064ef;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    public void close() throws a {
        this.f5064ef = null;
        try {
            try {
                InputStream inputStream = this.f5060Zi;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f5060Zi = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f5063Zr;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } finally {
                        this.f5063Zr = null;
                        if (this.f5062Zk) {
                            this.f5062Zk = false;
                            m5693oe();
                        }
                    }
                } catch (IOException e2) {
                    throw new a(null, e2, 2000);
                }
            } catch (IOException e3) {
                throw new a(null, e3, 2000);
            }
        } catch (Throwable th) {
            this.f5060Zi = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f5063Zr;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f5063Zr = null;
                    if (this.f5062Zk) {
                        this.f5062Zk = false;
                        m5693oe();
                    }
                    throw th;
                } catch (IOException e4) {
                    throw new a(null, e4, 2000);
                }
            } finally {
                this.f5063Zr = null;
                if (this.f5062Zk) {
                    this.f5062Zk = false;
                    m5693oe();
                }
            }
        }
    }
}
