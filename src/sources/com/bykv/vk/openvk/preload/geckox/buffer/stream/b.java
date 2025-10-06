package com.bykv.vk.openvk.preload.geckox.buffer.stream;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: RandomOutputStream.java */
/* loaded from: classes.dex */
public abstract class b extends OutputStream {
    public abstract void write(long j2, int i2) throws IOException;

    public abstract void write(long j2, byte[] bArr) throws IOException;

    public abstract void write(long j2, byte[] bArr, int i2, int i3) throws IOException;
}
