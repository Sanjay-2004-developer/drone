package com.applovin.exoplayer2.e;

import java.io.IOException;

/* loaded from: classes.dex */
public interface i extends com.applovin.exoplayer2.k.g {
    void a(byte[] bArr, int i2, int i3) throws IOException;

    boolean a(byte[] bArr, int i2, int i3, boolean z) throws IOException;

    int b(byte[] bArr, int i2, int i3) throws IOException;

    boolean b(byte[] bArr, int i2, int i3, boolean z) throws IOException;

    int bG(int i2) throws IOException;

    void bH(int i2) throws IOException;

    void bI(int i2) throws IOException;

    void c(byte[] bArr, int i2, int i3) throws IOException;

    void ic();

    long id();

    long ie();

    /* renamed from: if */
    long mo123if();

    boolean j(int i2, boolean z) throws IOException;

    @Override // com.applovin.exoplayer2.k.g
    int read(byte[] bArr, int i2, int i3) throws IOException;
}
