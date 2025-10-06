package com.applovin.exoplayer2.k;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.applovin.exoplayer2.l.ai;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.RawResourceDataSource;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

/* loaded from: classes.dex */
public final class x extends e {
    private InputStream Zi;
    private long Zj;
    private boolean Zk;
    private AssetFileDescriptor Zr;
    private final Resources abl;
    private final String abm;
    private Uri ef;

    public static class a extends j {
        public a(String str, Throwable th, int i2) {
            super(str, th, i2);
        }
    }

    public x(Context context) {
        super(false);
        this.abl = context.getResources();
        this.abm = context.getPackageName();
    }

    @Override // com.applovin.exoplayer2.k.i
    public long a(l lVar) throws a {
        int parseInt;
        String str;
        Uri uri = lVar.ef;
        this.ef = uri;
        if (TextUtils.equals(RawResourceDataSource.RAW_RESOURCE_SCHEME, uri.getScheme()) || (TextUtils.equals("android.resource", uri.getScheme()) && uri.getPathSegments().size() == 1 && ((String) com.applovin.exoplayer2.l.a.checkNotNull(uri.getLastPathSegment())).matches("\\d+"))) {
            try {
                parseInt = Integer.parseInt((String) com.applovin.exoplayer2.l.a.checkNotNull(uri.getLastPathSegment()));
            } catch (NumberFormatException unused) {
                throw new a("Resource identifier must be an integer.", null, 1004);
            }
        } else if (TextUtils.equals("android.resource", uri.getScheme())) {
            String str2 = (String) com.applovin.exoplayer2.l.a.checkNotNull(uri.getPath());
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
        b(lVar);
        try {
            AssetFileDescriptor openRawResourceFd = this.abl.openRawResourceFd(parseInt);
            this.Zr = openRawResourceFd;
            if (openRawResourceFd == null) {
                throw new a("Resource is compressed: " + uri, null, 2000);
            }
            long length = openRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(openRawResourceFd.getFileDescriptor());
            this.Zi = fileInputStream;
            if (length != -1) {
                try {
                    if (lVar.uc > length) {
                        throw new a(null, null, 2008);
                    }
                } catch (a e2) {
                    throw e2;
                } catch (IOException e3) {
                    throw new a(null, e3, 2000);
                }
            }
            long startOffset = openRawResourceFd.getStartOffset();
            long skip = fileInputStream.skip(lVar.uc + startOffset) - startOffset;
            if (skip != lVar.uc) {
                throw new a(null, null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                if (channel.size() == 0) {
                    this.Zj = -1L;
                } else {
                    long size = channel.size() - channel.position();
                    this.Zj = size;
                    if (size < 0) {
                        throw new a(null, null, 2008);
                    }
                }
            } else {
                long j2 = length - skip;
                this.Zj = j2;
                if (j2 < 0) {
                    throw new j(2008);
                }
            }
            if (lVar.wC != -1) {
                long j3 = this.Zj;
                this.Zj = j3 == -1 ? lVar.wC : Math.min(j3, lVar.wC);
            }
            this.Zk = true;
            c(lVar);
            return lVar.wC != -1 ? lVar.wC : this.Zj;
        } catch (Resources.NotFoundException e4) {
            throw new a(null, e4, 2005);
        }
    }

    @Override // com.applovin.exoplayer2.k.g
    public int read(byte[] bArr, int i2, int i3) throws a {
        if (i3 == 0) {
            return 0;
        }
        long j2 = this.Zj;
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
        int read = ((InputStream) ai.R(this.Zi)).read(bArr, i2, i3);
        if (read == -1) {
            if (this.Zj == -1) {
                return -1;
            }
            throw new a("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j3 = this.Zj;
        if (j3 != -1) {
            this.Zj = j3 - read;
        }
        fe(read);
        return read;
    }

    @Override // com.applovin.exoplayer2.k.i
    public Uri getUri() {
        return this.ef;
    }

    @Override // com.applovin.exoplayer2.k.i
    public void close() throws a {
        this.ef = null;
        try {
            try {
                InputStream inputStream = this.Zi;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.Zi = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.Zr;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } finally {
                        this.Zr = null;
                        if (this.Zk) {
                            this.Zk = false;
                            oe();
                        }
                    }
                } catch (IOException e2) {
                    throw new a(null, e2, 2000);
                }
            } catch (IOException e3) {
                throw new a(null, e3, 2000);
            }
        } catch (Throwable th) {
            this.Zi = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.Zr;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.Zr = null;
                    if (this.Zk) {
                        this.Zk = false;
                        oe();
                    }
                    throw th;
                } catch (IOException e4) {
                    throw new a(null, e4, 2000);
                }
            } finally {
                this.Zr = null;
                if (this.Zk) {
                    this.Zk = false;
                    oe();
                }
            }
        }
    }
}
