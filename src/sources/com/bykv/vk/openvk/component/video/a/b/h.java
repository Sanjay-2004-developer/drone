package com.bykv.vk.openvk.component.video.a.b;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* compiled from: RandomAccessFileWrapper.java */
/* loaded from: classes.dex */
class h {

    /* renamed from: a, reason: collision with root package name */
    private final RandomAccessFile f1585a;

    h(File file, String str) throws a {
        try {
            this.f1585a = new RandomAccessFile(file, str);
        } catch (FileNotFoundException e2) {
            throw new a(e2);
        }
    }

    void a(long j2) throws a {
        try {
            this.f1585a.seek(j2);
        } catch (IOException e2) {
            throw new a(e2);
        }
    }

    void a(byte[] bArr, int i2, int i3) throws a {
        try {
            this.f1585a.write(bArr, i2, i3);
        } catch (IOException e2) {
            throw new a(e2);
        }
    }

    int a(byte[] bArr) throws a {
        try {
            return this.f1585a.read(bArr);
        } catch (IOException e2) {
            throw new a(e2);
        }
    }

    void a() {
        com.bykv.vk.openvk.component.video.a.c.a.a(this.f1585a);
    }

    /* compiled from: RandomAccessFileWrapper.java */
    static class a extends Exception {
        a(Throwable th) {
            super(th);
        }
    }
}
