package com.applovin.exoplayer2.p062k;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.ApplicationMediaCapabilities;
import android.net.Uri;
import android.os.Bundle;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.sdk.AppLovinEventTypes;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* renamed from: com.applovin.exoplayer2.k.f */
/* loaded from: classes.dex */
public final class C1361f extends AbstractC1360e {

    /* renamed from: Zj */
    private long f4974Zj;

    /* renamed from: Zk */
    private boolean f4975Zk;

    /* renamed from: Zq */
    private final ContentResolver f4976Zq;

    /* renamed from: Zr */
    private AssetFileDescriptor f4977Zr;

    /* renamed from: Zs */
    private FileInputStream f4978Zs;

    /* renamed from: ef */
    private Uri f4979ef;

    /* renamed from: com.applovin.exoplayer2.k.f$b */
    public static class b extends C1365j {
        public b(IOException iOException, int i2) {
            super(iOException, i2);
        }
    }

    public C1361f(Context context) {
        super(false);
        this.f4976Zq = context.getContentResolver();
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    /* renamed from: a */
    public long mo4974a(C1367l c1367l) throws b {
        AssetFileDescriptor openAssetFileDescriptor;
        try {
            Uri uri = c1367l.f4998ef;
            this.f4979ef = uri;
            m5690b(c1367l);
            if (AppLovinEventTypes.USER_VIEWED_CONTENT.equals(c1367l.f4998ef.getScheme())) {
                Bundle bundle = new Bundle();
                if (C1392ai.acV >= 31) {
                    a.m5694E(bundle);
                }
                openAssetFileDescriptor = this.f4976Zq.openTypedAssetFileDescriptor(uri, "*/*", bundle);
            } else {
                openAssetFileDescriptor = this.f4976Zq.openAssetFileDescriptor(uri, "r");
            }
            this.f4977Zr = openAssetFileDescriptor;
            if (openAssetFileDescriptor == null) {
                throw new b(new IOException("Could not open file descriptor for: " + uri), 2000);
            }
            long length = openAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(openAssetFileDescriptor.getFileDescriptor());
            this.f4978Zs = fileInputStream;
            if (length != -1 && c1367l.f5000uc > length) {
                throw new b(null, 2008);
            }
            long startOffset = openAssetFileDescriptor.getStartOffset();
            long skip = fileInputStream.skip(c1367l.f5000uc + startOffset) - startOffset;
            if (skip != c1367l.f5000uc) {
                throw new b(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f4974Zj = -1L;
                } else {
                    long position = size - channel.position();
                    this.f4974Zj = position;
                    if (position < 0) {
                        throw new b(null, 2008);
                    }
                }
            } else {
                long j2 = length - skip;
                this.f4974Zj = j2;
                if (j2 < 0) {
                    throw new b(null, 2008);
                }
            }
            if (c1367l.f5001wC != -1) {
                long j3 = this.f4974Zj;
                this.f4974Zj = j3 == -1 ? c1367l.f5001wC : Math.min(j3, c1367l.f5001wC);
            }
            this.f4975Zk = true;
            m5691c(c1367l);
            return c1367l.f5001wC != -1 ? c1367l.f5001wC : this.f4974Zj;
        } catch (b e2) {
            throw e2;
        } catch (IOException e3) {
            throw new b(e3, e3 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1362g
    public int read(byte[] bArr, int i2, int i3) throws b {
        if (i3 == 0) {
            return 0;
        }
        long j2 = this.f4974Zj;
        if (j2 == 0) {
            return -1;
        }
        if (j2 != -1) {
            try {
                i3 = (int) Math.min(j2, i3);
            } catch (IOException e2) {
                throw new b(e2, 2000);
            }
        }
        int read = ((FileInputStream) C1392ai.m5848R(this.f4978Zs)).read(bArr, i2, i3);
        if (read == -1) {
            return -1;
        }
        long j3 = this.f4974Zj;
        if (j3 != -1) {
            this.f4974Zj = j3 - read;
        }
        m5692fe(read);
        return read;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    public Uri getUri() {
        return this.f4979ef;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    public void close() throws b {
        this.f4979ef = null;
        try {
            try {
                FileInputStream fileInputStream = this.f4978Zs;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f4978Zs = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f4977Zr;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } finally {
                        this.f4977Zr = null;
                        if (this.f4975Zk) {
                            this.f4975Zk = false;
                            m5693oe();
                        }
                    }
                } catch (IOException e2) {
                    throw new b(e2, 2000);
                }
            } catch (IOException e3) {
                throw new b(e3, 2000);
            }
        } catch (Throwable th) {
            this.f4978Zs = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f4977Zr;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f4977Zr = null;
                    if (this.f4975Zk) {
                        this.f4975Zk = false;
                        m5693oe();
                    }
                    throw th;
                } catch (IOException e4) {
                    throw new b(e4, 2000);
                }
            } finally {
                this.f4977Zr = null;
                if (this.f4975Zk) {
                    this.f4975Zk = false;
                    m5693oe();
                }
            }
        }
    }

    /* renamed from: com.applovin.exoplayer2.k.f$a */
    private static final class a {
        /* renamed from: E */
        public static void m5694E(Bundle bundle) {
            bundle.putParcelable("android.provider.extra.MEDIA_CAPABILITIES", new ApplicationMediaCapabilities.Builder().addSupportedVideoMimeType(MimeTypes.VIDEO_H265).addSupportedHdrType("android.media.feature.hdr.dolby_vision").addSupportedHdrType("android.media.feature.hdr.hdr10").addSupportedHdrType("android.media.feature.hdr.hdr10_plus").addSupportedHdrType("android.media.feature.hdr.hlg").build());
        }
    }
}
